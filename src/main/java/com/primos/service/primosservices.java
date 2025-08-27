package com.primos.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import com.primos.modelo.modeloprimos;
import com.primos.repository.primorepository;

@Service
public class primosservices {

	 @Autowired
	  private primorepository primoRepository;
	 
	 public List<modeloprimos> procesaryguardar (String numeros){
		      String[] partes = numeros.split(",");
	        List<modeloprimos> primosInsertados = new ArrayList<>();
	        
	        for (String parte : partes) {
	            try {
	                int numero = Integer.parseInt(parte.trim());
	                if (esprimo(numero)) {
	                    modeloprimos primo = new modeloprimos(numero);
	                    primosInsertados.add(primoRepository.save(primo));
	                }
	            } catch (NumberFormatException ignored) {
	            }
	        }
	        return primosInsertados;
	 }
	 
	 private boolean esprimo(int n) {
		 if (n <= 1) return false;
	        if (n == 2) return true;
	        if (n % 2 == 0) return false;
	        
	        for (int i = 3; i <= Math.sqrt(n); i += 2) {
	            if (n % i == 0) return false;
	        }

	        return true;
	 }
	 
}
