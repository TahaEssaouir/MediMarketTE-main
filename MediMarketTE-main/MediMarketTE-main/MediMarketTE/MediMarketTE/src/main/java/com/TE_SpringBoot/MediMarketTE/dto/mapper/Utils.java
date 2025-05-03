package com.TE_SpringBoot.MediMarketTE.dto.mapper;

import com.TE_SpringBoot.MediMarketTE.dao.entities.Categorie;
import com.TE_SpringBoot.MediMarketTE.dao.entities.Produit;
import com.TE_SpringBoot.MediMarketTE.dao.entities.User;
import com.TE_SpringBoot.MediMarketTE.dto.CategorieDTO;
import com.TE_SpringBoot.MediMarketTE.dto.ProduitDTO;
import com.TE_SpringBoot.MediMarketTE.dto.auth.UserDTO;

import java.util.List;
import java.util.stream.Collectors;

public class Utils {

    public static UserDTO mapUserToUserDTO(User user) {
        UserDTO userDTO = new UserDTO();

        userDTO.setId(user.getId());
        userDTO.setFullName(user.getFullName());
        userDTO.setEmail(user.getEmail());
        userDTO.setPhone(user.getPhone());
        userDTO.setRole(user.getRole());
        return userDTO;
    }

    public static CategorieDTO mapCategorieToCategorieDTO(Categorie categorie) {
        CategorieDTO categorieDTO = new CategorieDTO();

        categorieDTO.setId(categorie.getId());
        categorieDTO.setNonCategorie(categorie.getNonCategorie());
        categorieDTO.setDescription(categorie.getDescription());
        return categorieDTO;
    }

    public static ProduitDTO mapProduitToProduitDTO(Produit produit) {
        ProduitDTO produitDTO = new ProduitDTO();

        produitDTO.setId(produit.getId());
        produitDTO.setTitre(produit.getTitre());
        produitDTO.setDescription(produit.getDescription());
        produitDTO.setPrix(produit.getPrix());
        produitDTO.setQuantite(produit.getQuantite());
        produitDTO.setImage(produit.getImage());
        return produitDTO;
    }


    public static CategorieDTO mapCategorieToCategorieDTOPlusProduits(Categorie categorie) {
        CategorieDTO categorieDTO = new CategorieDTO();

        categorieDTO.setId(categorie.getId());
        categorieDTO.setNonCategorie(categorie.getNonCategorie());
        categorieDTO.setDescription(categorie.getDescription());

        if (categorie.getProduits() != null) {
            categorieDTO.setProduits(categorie.getProduits().stream().map(Utils::mapProduitToProduitDTO).collect(Collectors.toList()));
        }
        return categorieDTO;
    }


    public static UserDTO mapUserToUserDTOPlusUserProduitsAndCategorie(User user) {
        UserDTO userDTO = new UserDTO();

        userDTO.setId(user.getId());
        userDTO.setFullName(user.getUsername());
        userDTO.setEmail(user.getEmail());
        userDTO.setPhone(user.getPhone());
        userDTO.setRole(user.getRole());

        if (!user.getProduits().isEmpty()){
            userDTO.setProduits(user.getProduits().stream().map(produit -> mapProduitToProduitDTOPlusCategories(produit,false)).collect(Collectors.toList()));
        }
        return userDTO;
    }

    public static ProduitDTO mapProduitToProduitDTOPlusCategories(Produit produit, boolean mapUser){
        ProduitDTO produitDTO = new ProduitDTO();

        produitDTO.setId(produit.getId());
        produitDTO.setTitre(produit.getTitre());
        produitDTO.setDescription(produit.getDescription());
        produitDTO.setPrix(produit.getPrix());
        produitDTO.setQuantite(produit.getQuantite());
        produitDTO.setImage(produit.getImage());

        if (mapUser){
            produitDTO.setUser(Utils.mapUserToUserDTO(produit.getUser()));
        }
        if (produit.getCategorie() != null){
            CategorieDTO categorieDTO = new CategorieDTO();

            categorieDTO.setId(produit.getCategorie().getId());
            categorieDTO.setNonCategorie(produit.getCategorie().getNonCategorie());
            categorieDTO.setDescription(produit.getCategorie().getDescription());
            produitDTO.setCategorie(categorieDTO);
        }
        return produitDTO;
    }

    public static List<UserDTO> mapUserListToUserListDTO(List<User> userList) {
        return userList.stream().map(Utils::mapUserToUserDTO).collect(Collectors.toList());
    }

    public static List<CategorieDTO> mapCategorieListToCategorieListDTO(List<Categorie> categorieList) {
        return categorieList.stream().map(Utils::mapCategorieToCategorieDTO).collect(Collectors.toList());
    }

    public static List<ProduitDTO> mapProduitListToProduitListDTO(List<Produit> produitList) {
        return produitList.stream().map(Utils::mapProduitToProduitDTO).collect(Collectors.toList());
    }
}
