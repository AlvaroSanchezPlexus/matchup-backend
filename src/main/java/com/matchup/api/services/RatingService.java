package com.matchup.api.services;

import com.matchup.api.entities.Rating;
import com.matchup.api.repositories.RatingRepository;
import com.matchup.api.entities.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RatingService {

    @Autowired
    private RatingRepository ratingRepository;

    public Rating guardarRating(Rating rating) {
        return ratingRepository.save(rating);
    }

    public List<Rating> obtenerRatingsDeUsuario(Usuario usuario) {
        return ratingRepository.findByValorado(usuario);
    }
}