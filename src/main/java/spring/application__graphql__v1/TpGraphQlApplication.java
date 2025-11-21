package spring.application__graphql__v1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import spring.application__graphql__v1.enums.Genre;
import spring.application__graphql__v1.models.Etudiant;
import spring.application__graphql__v1.repository.EtudiantRepository;

@SpringBootApplication
public class TpGraphQlApplication implements CommandLineRunner {

    @Autowired
    private EtudiantRepository etudiantRepository;

    public static void main(String[] args) {
        SpringApplication.run(TpGraphQlApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Etudiant et1 = Etudiant.builder()
                .nom("Adnani")
                .prenom("Brahim")
                .genre(Genre.Homme)
                .build();

        etudiantRepository.save(et1);
    }
}
