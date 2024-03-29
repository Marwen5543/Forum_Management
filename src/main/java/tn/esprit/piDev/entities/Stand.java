package tn.esprit.piDev.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.piDev.entities.enumerations.Pack;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Stand implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    long idStand ;

    @Temporal(TemporalType.DATE)
    Date reservationDate ;

    @Enumerated(EnumType.STRING)
    Pack pack ;

    float price ;
    @ElementCollection
    @CollectionTable(name = "stand_gallery", joinColumns = @JoinColumn(name = "idStand"))
    @Column(name = "photo_url")
    List<String> gallery;
    boolean isReserved ;
    boolean isFinished ;
    boolean isPartner ;
    String immatriculationStand ;

    @ManyToOne
    User userStand;



}
