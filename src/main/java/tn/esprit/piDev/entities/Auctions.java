package tn.esprit.piDev.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Auctions implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    long idAuction ;

    @Temporal(TemporalType.DATE)
    Date startDate ;

    @Temporal(TemporalType.DATE)
    Date endDate ;

    String status ;
    String winner ;
    String materialName ;
    String description ;
    float price ;
    String image ;
    long quantity ;

    @ManyToOne
    User userAuction ;

    @OneToMany(cascade = CascadeType.ALL, mappedBy="auction")
    private Set<SupplierOffers> supplierOffers;
}
