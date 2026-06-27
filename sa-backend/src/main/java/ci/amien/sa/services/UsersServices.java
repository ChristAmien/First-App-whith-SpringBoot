package ci.amien.sa.services;

import ci.amien.sa.dto.UsersDto;
import ci.amien.sa.entites.Users;
import ci.amien.sa.mapper.UsersDTOMapper;
import ci.amien.sa.repositorie.UsersRepositorie;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class UsersServices {

    private final UsersDTOMapper usersDTOMapper;

    private final UsersRepositorie userRepositorie;

    public UsersServices(UsersDTOMapper usersDTOMapper, UsersRepositorie userRepositorie) {
        this.usersDTOMapper = usersDTOMapper;
        this.userRepositorie = userRepositorie;
    }

    // Créer un utilisateur
    public Users create(Users user) {
        Users usersInDB = this.userRepositorie.findByEmail(user.getEmail());

        if (usersInDB == null) {
            return this.userRepositorie.save(user);
        }

        throw new IllegalArgumentException("Cet email existe déjà");
    }

    // Récupérer tous les utilisateurs
    public Stream<UsersDto> search() {
        return this.userRepositorie.findAll().stream().
                map( users -> new UsersDto(users.getId(),users.getNom(),users.getEmail(),users.getTelephone(),users.getAge()));
    }

    // Récupérer un utilisateur par son id
    public Users reads(int id) {
        Optional<Users> optionalUser = this.userRepositorie.findById(id);

        return optionalUser.orElseThrow(
                () -> new EntityNotFoundException("Aucun utilisateur n'existe avec cet id")
        );
    }

    // Retourner l'utilisateur s'il existe, sinon le créer
    public Users readsOrCreate(Users userToCreate) {
        Users usersInDB = this.userRepositorie.findByEmail(userToCreate.getEmail());

        if (usersInDB == null) {
            return this.userRepositorie.save(userToCreate);
        }

        return usersInDB;
    }

    // Mettre à jour un utilisateur
    public Users update(int id, Users user) {

        Users usersInDB = this.reads(id);

        usersInDB.setNom(user.getNom());
        usersInDB.setAge(user.getAge());
        usersInDB.setEmail(user.getEmail());
        usersInDB.setTelephone(user.getTelephone());

        return this.userRepositorie.save(usersInDB);
    }

    // Supprimer un utilisateur
    public void delete(int id) {

        Users usersInDB = this.reads(id);

        this.userRepositorie.delete(usersInDB);
    }
}