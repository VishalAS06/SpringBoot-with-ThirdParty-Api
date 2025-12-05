package com.example.bootthirdpartyApi.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bootthirdpartyApi.model.Dummy;

public interface DummyRepositary extends JpaRepository<Dummy, Long> {

}
