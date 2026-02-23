package petcc.primeiroprojeto.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import petcc.primeiroprojeto.model.Petiano;

@Repository
public interface PetianoRepository extends JpaRepository<Petiano,Long>{
    
}