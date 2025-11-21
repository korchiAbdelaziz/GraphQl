package spring.application__graphql__v1.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import spring.application__graphql__v1.models.Etudiant;

public interface EtudiantRepository extends JpaRepository<Etudiant,Long>
{
}