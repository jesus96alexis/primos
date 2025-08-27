package com.primos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.primos.modelo.modeloprimos;
import com.primos.service.primosservices;


@RestController
@RequestMapping("/api/primos")
public class controladorprimos {
	  
	@Autowired
	    private primosservices primosService;

	    // Ejemplo: /api/primos?numeros=2,3,4,5,6,7,8
	    @GetMapping
	    public List<modeloprimos> insertarYObtenerPrimos(@RequestParam String numeros) {
	        return primosService.procesaryguardar(numeros);
	    }
}
