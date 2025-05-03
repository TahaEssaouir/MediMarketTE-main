package com.TE_SpringBoot.MediMarketTE.dto;

import com.TE_SpringBoot.MediMarketTE.dto.auth.UserDTO;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProduitDTO {

    private Long id;
    private String titre;
    private String description;
    private float prix;
    private String quantite;
    private String image;
    private UserDTO user;
    private CategorieDTO categorie;

}