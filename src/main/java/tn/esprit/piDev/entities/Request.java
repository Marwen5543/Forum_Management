package tn.esprit.piDev.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
import java.util.Date;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Request implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    long idRequest ;
    String requestContent;
    String requestTitle ;

    @Temporal(TemporalType.DATE)
    Date postingDate ;
    String cv ;

    public void setPostingDate(Date postingDate) {
        this.postingDate = postingDate;
    }

    @ManyToOne
    User userRequest ;
}
