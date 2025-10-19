package tn.enis.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import lombok.RequiredArgsConstructor;
import tn.enis.dto.StudentDto;
import tn.enis.service.StudentService;

@Controller
@RequestMapping("/students") // url dacces au controller
@RequiredArgsConstructor
public class StudentController {

	private final StudentService studentservice;

	@GetMapping({ "/all", "/index" }) // url acces methode + methode http get
	// url accces final :http://localhost:8081/students/all
	public String findAll(Model model) {
		model.addAttribute("students", studentservice.findAll());
		return "student";
	}

	@ResponseBody
	@GetMapping("/all-json")
	public List<StudentDto> findAllJson(Model model) {
		return studentservice.findAll();
	}

	@PostMapping("/save") // url acces methode + methode http get
	// url accces final :http://localhost:8081/students/save
	public String save(@RequestParam Integer id, @RequestParam String nom) {
		StudentDto studentDto = new StudentDto(id, nom);
		studentservice.save(studentDto);
		return "redirect:/students/all";
	}

	@GetMapping("/delete/{id}") // url acces methode + methode http get
	// url accces final :http://localhost:8081/students/save
	public String delete(@PathVariable Integer id) {
		studentservice.deleteById(id);
		return "redirect:/students/all";
	}

	@PostMapping("/edit") // url acces methode + methode http get
	// url accces final :http://localhost:8081/students/save
	public String edit(@RequestParam Integer id, Model model) {
		StudentDto studentDto =studentservice.findById(id);
		model.addAttribute("students", studentDto);
		return "editStudent";
	}
	@PostMapping("/update") // url acces methode + methode http get
	// url accces final :http://localhost:8081/students/save
	public String update(@ModelAttribute StudentDto studentDto) {
		studentservice.update(studentDto);
		return "redirect:/students/all";
	}
}