package com.example.user.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.user.api.ApiResponse;




public class globalexception
{


	@ExceptionHandler(resourcenotfound.class)
    public ResponseEntity<ApiResponse>handlerResourceNotFoundException(resourcenotfound ex) {

        String message = ex.getMessage();
        ApiResponse response=new   ApiResponse();
 response.setMessage(message);
        response.setSuccess(false);
        response.setStatus(HttpStatus.NOT_FOUND);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }
}
