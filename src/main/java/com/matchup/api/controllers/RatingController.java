package com.matchup.api.controllers;

import com.matchup.api.entities.Rating;
import com.matchup.api.services.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ratings")
@CrossOrigin(origins = "*")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @PostMapping
    public Rating valorar(@RequestBody Rating rating) {
        return ratingService.guardarRating(rating);
    }
}