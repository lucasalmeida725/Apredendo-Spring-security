package com.example.Seguranca.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TesteController {

	@GetMapping("/publico")
	public String publico() {
		return "Acesso livre";
	}
	@GetMapping("/restriro")
	public String privado() {
		return "Voce esta logado";
	}
}
