package com.TE_SpringBoot.MediMarketTE.service.interfaces;

import com.TE_SpringBoot.MediMarketTE.dto.auth.Response;


public interface ICategorieService {

    Response addNewCategorie(String nonCategorie, String Description);

    Response getAllCategories();

    Response deleteCategorie(Long categorieId);

    Response updateCategorie(Long categorieId, String nonCategorie, String Description);

    Response getCategorieId(Long categorieId);

    Response getByNom(String nonCategorie);

}
