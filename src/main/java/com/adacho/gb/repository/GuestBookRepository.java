package com.adacho.gb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.adacho.gb.entity.GuestBook;

public interface GuestBookRepository extends JpaRepository<GuestBook, Integer>{

}
