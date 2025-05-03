package com.TE_SpringBoot.MediMarketTE.dao.entities;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name ="produits")
@AllArgsConstructor @NoArgsConstructor @ToString @Getter @Setter @Builder
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String description;
    private float prix;
    private String quantite;
    private String image;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "userId")  // Référence l'id de l'user
    private User user;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name ="categorieId")
    private Categorie categorie;



//    @OneToMany(mappedBy = "produit")
//    private List<Avis> avis;
}
