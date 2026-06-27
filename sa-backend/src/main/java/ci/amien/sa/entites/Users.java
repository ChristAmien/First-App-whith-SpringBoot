package ci.amien.sa.entites;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "users")
public class Users {
    @Id
    @Column(unique = true)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id ;
    private String nom;
    @Column(unique = true)
    private String email;
    private String telephone;
    private int age ;
    private Date creation;
    @Column(name = "mis_a_jour")
    private Date mis_a_Jour;

    public Users() {
    }

    public Users(int id, String nom, String email, String telephone, int age, Date creation, Date mis_a_Jour) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.telephone = telephone;
        this.age = age;
        this.creation = creation;
        this.mis_a_Jour = mis_a_Jour;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Date getCreation() {
        return creation;
    }

    public Date getMis_a_Jour() {
        return mis_a_Jour;
    }
}
