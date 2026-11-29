package com.example.demo.Service;

import com.example.demo.Entity.UtenteEntity;
import org.springframework.stereotype.Service;


public interface UtenteService {


    public UtenteEntity findById (int id);
    public UtenteEntity inserimento (UtenteEntity utente);
    public UtenteEntity modificaUtente (int id, String nome, String cognome);
    public void eliminaUtente (int id);
    public UtenteEntity modificaParziale(int id, UtenteEntity utente);
}
