package com.example.studentapp.service;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exception levée lorsqu'aucun étudiant ne possède l'identifiant demandé.
 * Grâce à @ResponseStatus, Spring MVC répond alors avec le code HTTP 404.
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class StudentNotFoundException extends RuntimeException {

    public StudentNotFoundException(Long id) {
        super("Aucun étudiant avec l'identifiant " + id);
    }
}
