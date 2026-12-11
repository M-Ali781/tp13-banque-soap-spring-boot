package com.example.demo.ws;

import com.example.demo.entities.Compte;
import com.example.demo.entities.TypeCompte;
import com.example.demo.repositories.CompteRepository;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Component
@WebService(
        serviceName = "BanqueWS",
        portName = "BanqueWSPort",
        targetNamespace = CompteSoapService.NAMESPACE
)
public class CompteSoapService {
    public static final String NAMESPACE = "http://ws.demo.example.com/";

    private final CompteRepository compteRepository;

    public CompteSoapService(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    @WebMethod(operationName = "getComptes")
    @WebResult(name = "compte")
    @Transactional(readOnly = true)
    public List<Compte> getComptes() {
        return compteRepository.findAll();
    }

    @WebMethod(operationName = "getCompteById")
    @WebResult(name = "compte")
    @Transactional(readOnly = true)
    public Compte getCompteById(@WebParam(name = "id") Long id) {
        if (id == null) {
            return null;
        }
        return compteRepository.findById(id).orElse(null);
    }

    @WebMethod(operationName = "createCompte")
    @WebResult(name = "compte")
    @Transactional
    public Compte createCompte(
            @WebParam(name = "solde") double solde,
            @WebParam(name = "type") TypeCompte type) {
        if (!Double.isFinite(solde) || solde < 0) {
            throw new IllegalArgumentException("Le solde doit être un nombre positif ou nul.");
        }
        if (type == null) {
            throw new IllegalArgumentException("Le type du compte est obligatoire.");
        }
        return compteRepository.save(new Compte(null, solde, new Date(), type));
    }

    @WebMethod(operationName = "deleteCompte")
    @WebResult(name = "deleted")
    @Transactional
    public boolean deleteCompte(@WebParam(name = "id") Long id) {
        if (id == null || !compteRepository.existsById(id)) {
            return false;
        }
        compteRepository.deleteById(id);
        return true;
    }
}
