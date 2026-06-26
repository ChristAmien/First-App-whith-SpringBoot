package ci.amien.sa.entites;

import ci.amien.sa.Enum.TypeSentiment;
import jakarta.persistence.*;

import static jakarta.persistence.CascadeType.MERGE;
import static jakarta.persistence.CascadeType.PERSIST;

@Entity
@Table(name = "SENTIMENT")
public class Sentiment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String texte;
    @Enumerated(EnumType.STRING)
    private TypeSentiment type;

    @ManyToOne(cascade = {PERSIST, MERGE})
    @JoinColumn(name = "user_id")
    private Users user;

    public Sentiment(){
    }

    public Sentiment(int id, String texte, TypeSentiment type, Users user) {
        this.id = id;
        this.texte = texte;
        this.type = type;
        this.user = user;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTexte() {
        return texte;
    }

    public void setTexte(String texte) {
        this.texte = texte;
    }

    public TypeSentiment getType() {
        return type;
    }

    public void setType(TypeSentiment type) {
        this.type = type;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }
}
