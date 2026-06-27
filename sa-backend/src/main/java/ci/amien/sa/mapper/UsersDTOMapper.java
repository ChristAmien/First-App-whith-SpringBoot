package ci.amien.sa.mapper;

import ci.amien.sa.dto.UsersDto;
import ci.amien.sa.entites.Users;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class UsersDTOMapper implements Function<Users, UsersDto> {

    @Override
    public UsersDto apply(Users users){
        return new UsersDto(users.getId(),users.getNom(),users.getEmail(),users.getTelephone(),users.getAge());
    }

}
