package com.example.demo.Service.ServiceImpl;

import com.example.demo.Entity.UtenteEntity;
import com.example.demo.Repository.UtenteRepository;
import com.example.demo.Service.UtenteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class UtenteServiceImpl implements UtenteService {

    final UtenteRepository utenrepo;

    public UtenteServiceImpl(UtenteRepository utenrepo) {
        this.utenrepo = utenrepo;
    }

    @Override
    public UtenteEntity findById(int id) {

        Optional<UtenteEntity> utente = utenrepo.findById(id);
        if (utente.isPresent()) {

            return utente.get();
        } else throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Utente non trovato");
    }

    @Override
    public UtenteEntity inserimento(UtenteEntity utente) {

        return  utenrepo.save(utente);
    }

    @Override
    public UtenteEntity modificaUtente(int id, String nome, String cognome) {
        UtenteEntity entity = findById(id);
        entity.setNome(nome);
        entity.setCognome(cognome);

        return utenrepo.save(entity);
    }

    @Override
    public void eliminaUtente(int id) {
        UtenteEntity entity = findById(id);
        utenrepo.delete(entity);
    }

    @Override
    public UtenteEntity modificaParziale(int id, UtenteEntity utente) {
        UtenteEntity entity = findById(id);

        if (utente.getNome() != null) {
        entity.setNome(utente.getNome());
    }

        if (utente.getCognome() != null) {
            entity.setCognome(utente.getCognome());
        }
        return utenrepo.save(entity);
    }

}
