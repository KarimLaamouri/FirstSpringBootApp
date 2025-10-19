package tn.enis.controllers;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/hello")//url dacces au controller 
public class HelloController {
	@GetMapping("/say")//url acces methode + methode http get
	//url accces final :http://localhost:8081/hello/say
	public String sayHello(Model model) {
		model.addAttribute("date",LocalTime.now());
		return "hello";// va a la page hello.html dans repertoire template se fait comme ca dans spring  je fait metode qui appelle sting meme nom que page html qui se trouve dans tamplate
		
		
	}
	@GetMapping("/say2")//url acces mrthode + methode http get
	//url accces final :http://localhost:8081/hello/say
	public ModelAndView sayHello2() {
		ModelAndView modelAndView=new ModelAndView();
		modelAndView.addObject("date", LocalDate.now());
		modelAndView.setViewName("hello") ;// va a la page hello.html dans repertoire template se fait comme ca dans spring  je fait metode qui appelle sting meme nom que page html qui se trouve dans tamplate
		return modelAndView;
		
	}
	@PostMapping("/send")
	public ModelAndView send(@RequestParam String nom) {
		ModelAndView modelAndView=new ModelAndView();
		modelAndView.addObject("date", LocalDate.now());
		modelAndView.addObject("nom", nom);
		modelAndView.setViewName("hello") ;// va a la page hello.html dans repertoire template se fait comme ca dans spring  je fait metode qui appelle sting meme nom que page html qui se trouve dans tamplate
		return modelAndView;
		
	}
}
