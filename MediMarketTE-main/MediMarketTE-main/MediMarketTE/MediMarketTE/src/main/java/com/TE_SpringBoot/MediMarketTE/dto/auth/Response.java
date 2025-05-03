package com.TE_SpringBoot.MediMarketTE.dto.auth;

import com.TE_SpringBoot.MediMarketTE.dto.CategorieDTO;
import com.TE_SpringBoot.MediMarketTE.dto.ProduitDTO;
//import com.TE_SpringBoot.MediMarketTE.enums.Role;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Response {

    private int statusCode;
    private String message;

    private String token;
    private String role;
    private String expirationTime;

    private UserDTO user;
    private CategorieDTO categorie;
    private ProduitDTO produit;
    private List<UserDTO> userList;
    private List<CategorieDTO> categorieList;
    private List<ProduitDTO> produitList;

}
