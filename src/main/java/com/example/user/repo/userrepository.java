package com.example.user.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.user.entity.usser;

public interface userrepository extends JpaRepository<usser ,Integer>
{

}
