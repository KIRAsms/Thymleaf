package com.example.studentapp.controller;

import com.example.studentapp.dto.StudentForm;
import com.example.studentapp.model.Student;
import com.example.studentapp.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/students")
    public String listStudents(Model model) {
        model.addAttribute("pageTitle", "Liste des étudiants");
        model.addAttribute("students", studentService.findAll());
        return "students/list";
    }

    @GetMapping("/students/new")
    public String showCreateForm(Model model) {
        model.addAttribute("pageTitle", "Ajouter un étudiant");
        model.addAttribute("formAction", "/students/new");
        model.addAttribute("studentForm", new StudentForm());
        return "students/form";
    }

    @PostMapping("/students/new")
    public String createStudent(@Valid @ModelAttribute("studentForm") StudentForm studentForm,
                                BindingResult bindingResult,
                                Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Ajouter un étudiant");
            model.addAttribute("formAction", "/students/new");
            return "students/form";
        }
        studentService.create(studentForm.toStudent());
        return "redirect:/students";
    }

    @GetMapping("/students/{id}/edit")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Student student = studentService.getById(id);
        model.addAttribute("pageTitle", "Modifier un étudiant");
        model.addAttribute("formAction", "/students/" + id + "/edit");
        model.addAttribute("studentForm", StudentForm.fromStudent(student));
        return "students/form";
    }

    @PostMapping("/students/{id}/edit")
    public String updateStudent(@PathVariable("id") Long id,
                                @Valid @ModelAttribute("studentForm") StudentForm studentForm,
                                BindingResult bindingResult,
                                Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Modifier un étudiant");
            model.addAttribute("formAction", "/students/" + id + "/edit");
            return "students/form";
        }
        studentService.update(id, studentForm.toStudent());
        return "redirect:/students";
    }

    @PostMapping("/students/{id}/delete")
    public String deleteStudent(@PathVariable("id") Long id) {
        studentService.deleteById(id);
        return "redirect:/students";
    }
}
