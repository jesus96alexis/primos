package com.primos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.primos.modelo.modeloprimos;

public interface primorepository extends JpaRepository<modeloprimos,Long> {

}
