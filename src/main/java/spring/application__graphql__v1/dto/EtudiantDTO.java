package spring.application__graphql__v1.dto;


import spring.application__graphql__v1.enums.Genre;

public record EtudiantDTO (
        String nom,
        String prenom,
        Genre genre,
        Long centreId
){ }