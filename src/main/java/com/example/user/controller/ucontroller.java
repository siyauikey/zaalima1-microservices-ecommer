package com.example.user.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.user.entity.usser;
import com.example.user.services.uservices;

@RestController
@RequestMapping("/users")
public class ucontroller
{
	private   final uservices  ser;
	public ucontroller(uservices  ser) {
        this.ser = ser;
    }
	
	
	@PostMapping("/add")
	public ResponseEntity<usser > createUser(@RequestBody usser user) {
		usser savedUser = ser.create(user);
	    return ResponseEntity.ok(savedUser);
	}
	@GetMapping("/getone/{id}")
	public usser fun2(@PathVariable int id)
	{
		return ser.getUser(id);
	}
	@GetMapping("/getall")
	public List<usser> fun3()
	{
		return ser.getall();
	}
}
