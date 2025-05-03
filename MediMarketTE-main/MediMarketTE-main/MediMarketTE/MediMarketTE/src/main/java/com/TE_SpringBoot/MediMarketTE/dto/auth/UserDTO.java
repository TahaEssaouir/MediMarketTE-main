package com.TE_SpringBoot.MediMarketTE.dto.auth;

import com.TE_SpringBoot.MediMarketTE.dto.ProduitDTO;
//import com.TE_SpringBoot.MediMarketTE.enums.Role;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter @Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserDTO {

    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private String role;
    private List<ProduitDTO> produits= new ArrayList<>();
}
