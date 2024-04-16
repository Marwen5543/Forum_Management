package tn.esprit.piDev.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.piDev.entities.Stand;

import java.util.List;

@Repository
public interface StandRepository extends JpaRepository<Stand, Long> {
    @Query("SELECT s, g FROM Stand s JOIN s.gallery g WHERE s.idStand = :standId")
    List<Object[]> findStandWithPhotosById(@Param("standId") Long standId);


}
