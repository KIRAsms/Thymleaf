package com.example.studentapp.service;

import com.example.studentapp.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Service métier en mémoire.
 * Les étudiants sont stockés dans une Map : ils sont perdus à chaque arrêt
 * de l'application et les deux étudiants fictifs sont recréés au démarrage.
 */
@Service
public class StudentService {

    // Clé = identifiant, valeur = étudiant. LinkedHashMap conserve l'ordre d'ajout.
    private final Map<Long, Student> students = new LinkedHashMap<>();

    // Prochain identifiant à attribuer (jamais réutilisé, même après une suppression).
    private long nextId = 1;

    public StudentService() {
        initSampleData();
    }

    /** Crée deux étudiants fictifs au démarrage de l'application. */
    private void initSampleData() {
        create(new Student(null, "Alaoui", "Sara", "sara.alaoui@example.com", "Informatique"));
        create(new Student(null, "Martin", "Lucas", "lucas.martin@example.com", "Génie civil"));
    }

    /** Retourne la liste de tous les étudiants (dans l'ordre d'ajout). */
    public synchronized List<Student> findAll() {
        return new ArrayList<>(students.values());
    }

    /** Retourne l'étudiant d'identifiant id ou lève StudentNotFoundException. */
    public synchronized Student getById(Long id) {
        Student student = students.get(id);
        if (student == null) {
            throw new StudentNotFoundException(id);
        }
        return student;
    }

    /** Ajoute un étudiant. Le service attribue lui-même un nouvel identifiant. */
    public synchronized Student create(Student student) {
        student.setId(nextId++);
        students.put(student.getId(), student);
        return student;
    }

    /** Modifie nom, prénom, e-mail et filière. L'identifiant ne change jamais. */
    public synchronized Student update(Long id, Student data) {
        Student existing = getById(id);
        existing.setNom(data.getNom());
        existing.setPrenom(data.getPrenom());
        existing.setEmail(data.getEmail());
        existing.setFiliere(data.getFiliere());
        return existing;
    }

    /** Supprime l'étudiant d'identifiant id ou lève StudentNotFoundException. */
    public synchronized void deleteById(Long id) {
        if (students.remove(id) == null) {
            throw new StudentNotFoundException(id);
        }
    }
}
