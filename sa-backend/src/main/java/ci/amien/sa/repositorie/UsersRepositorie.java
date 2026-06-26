package ci.amien.sa.repositorie;

import ci.amien.sa.entites.Users;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UsersRepositorie extends JpaRepository<Users, Integer> {

    Users findByEmail(String email);
}
