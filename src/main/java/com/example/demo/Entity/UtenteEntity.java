package com.example.demo.Entity;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name ="utenti")
public class UtenteEntity {
        @Id
        @GeneratedValue(strategy= GenerationType.IDENTITY)
        @Column(name = "id")
       private Integer id;

        @Column(name = "nome")
        private String nome;

        @Column(name = "cognome")
        private String cognome;
}
