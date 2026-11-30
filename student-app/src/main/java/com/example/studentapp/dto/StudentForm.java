package com.example.studentapp.dto;

import com.example.studentapp.model.Student;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO de formulaire : contient uniquement les champs saisis par l'utilisateur.
 * Il n'y a volontairement pas de champ id.
 */
public class StudentForm {

    @NotBlank(message = "Le nom est obligatoire.")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire.")
    private String prenom;

    @NotBlank(message = "L'e-mail est obligatoire.")
    @Email(message = "L'e-mail n'est pas valide.")
    private String email;

    @NotBlank(message = "La filière est obligatoire.")
    private String filiere;

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFiliere() {
        return filiere;
    }

    public void setFiliere(String filiere) {
        this.filiere = filiere;
    }

    /** Crée un formulaire prérempli à partir d'un étudiant existant. */
    public static StudentForm fromStudent(Student student) {
        StudentForm form = new StudentForm();
        form.setNom(student.getNom());
        form.setPrenom(student.getPrenom());
        form.setEmail(student.getEmail());
        form.setFiliere(student.getFiliere());
        return form;
    }

    /** Convertit le formulaire en objet métier (l'identifiant reste null). */
    public Student toStudent() {
        return new Student(null, nom, prenom, email, filiere);
    }
}
