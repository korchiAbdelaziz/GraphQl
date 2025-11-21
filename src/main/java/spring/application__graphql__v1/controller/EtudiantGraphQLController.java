package spring.application__graphql__v1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import spring.application__graphql__v1.dto.EtudiantDTO;
import spring.application__graphql__v1.models.Etudiant;
import spring.application__graphql__v1.repository.EtudiantRepository;

import java.util.List;

@Controller
public class EtudiantGraphQLController {
    @Autowired
    private EtudiantRepository etudiantRepository;


    @QueryMapping
    public List<Etudiant> listEtudiants() {
        return etudiantRepository.findAll();
    }

    @QueryMapping
    public Etudiant getEtudiantById(@Argument Long id) {
        return etudiantRepository.findById(id).orElseThrow(
                () -> new RuntimeException(String.format("etudiant %d non trouvé ", id))
        );
    }

    @MutationMapping
    public Etudiant addEtudiant(@Argument EtudiantDTO etudiant) {

        Etudiant et = new Etudiant();
        et.setNom(etudiant.nom());
        et.setPrenom(etudiant.prenom());
        et.setGenre(etudiant.genre());
        return etudiantRepository.save(et);
    }
}