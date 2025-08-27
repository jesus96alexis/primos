package com.primos.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="primos")
public class modeloprimos {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
	private Long id;
    
    private Integer numero;

    public modeloprimos() {}
 
    public  modeloprimos(Integer numero) {
        this.numero = numero;
    }

    public Long getId() {
        return id;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }
}
