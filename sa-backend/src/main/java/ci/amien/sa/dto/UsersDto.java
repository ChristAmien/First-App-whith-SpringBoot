package ci.amien.sa.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public record UsersDto (
        int id ,
    String nom,
    String email,
    String telephone,
    int age
){
}
