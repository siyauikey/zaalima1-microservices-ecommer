package com.example.user.services;

import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


import com.example.user.entity.Hotel;
import com.example.user.entity.rating;
import com.example.user.entity.usser;
import com.example.user.repo.userrepository;

@Service
public class uservices {

    private final userrepository repo;
    private final RestTemplate restTemplate;

    public uservices(userrepository repo, RestTemplate restTemplate) {
        this.repo = repo;
        this.restTemplate = restTemplate;
    }

    public usser create(usser obj) {
        return repo.save(obj);
    }

    public usser getUser(int userId) {

        usser user = repo.findById(userId).get();

        // call rating service
        rating[] ratings = restTemplate.getForObject(
                "http://localhost:8084/getuser/" + userId,
                rating[].class
        );

        List<rating> ratingList = Arrays.asList(ratings);

        List<rating> ratingList1 = ratingList.stream().map(r -> {

            // call hotel service
            Hotel hotel = restTemplate.getForObject(
                    "http://localhost:8082/userid/" + r.getHotelId(),
                    Hotel.class
            );

            r.setHotel(hotel);

            return r;

        }).toList();

        user.setRatings(ratingList1);

        return user;
    }

    public List<usser> getall() {
        return repo.findAll();
    }
}