package com.example.demo.Controller;
import com.example.demo.Entity.UtenteEntity;
import com.example.demo.Service.UtenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/")
@RestController
@CrossOrigin
public class UtenteController {



    private final UtenteService service;

    public UtenteController(UtenteService service) {
        this.service = service;
    }

    @GetMapping("utente/{id}")
    public UtenteEntity trovaUtente(@PathVariable int id){

        return service.findById(id);

   }
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("utente")
    public UtenteEntity inserimento(@RequestBody UtenteEntity utente) {
        return service.inserimento(utente);
    }

    @ResponseStatus(HttpStatus.OK)
    @PutMapping ("utente/{id}")
    public UtenteEntity modificaUtente(@PathVariable int id, @RequestBody UtenteEntity utente) {
        return service.modificaUtente(id, utente.getNome(), utente.getCognome());
    }

    @ResponseStatus(HttpStatus.OK)
    @DeleteMapping("utente/{id}")
    public String Cancella(@PathVariable int id) {
        service.eliminaUtente(id);
    return "Sakujo";
    }

    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("utente/{id}")
    public UtenteEntity modificaparziale(@PathVariable int id, @RequestBody UtenteEntity utente) {
        return service.modificaParziale(id, utente);
    }

}
