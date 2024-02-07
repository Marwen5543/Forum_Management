package tn.esprit.piDev.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
import java.util.Date;

@Entity(name="CHAT")
@Getter
@Setter
@AllArgsConstructor
@Builder
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)


public class Messaging implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ms_id")
    private long ms_id;

    @Column(name = "chat_id")
    private long chat_id;

    @Column(name = "sender")
    private String sender;

    @Column(name = "t_stamp")
    private String t_stamp;

    @Column(name = "content")
    private String content;

    public Messaging() {}

    public Messaging(String sender, String t_stamp, String content, Long chat_id) {
        this.sender = sender;
        this.t_stamp = t_stamp;
        this.content = content;
        this.chat_id = chat_id;
    }



    @ManyToOne
    User userMessaging ;
}
