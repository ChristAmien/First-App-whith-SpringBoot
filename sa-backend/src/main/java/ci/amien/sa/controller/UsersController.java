package ci.amien.sa.controller;

import ci.amien.sa.dto.ErrorEntity;
import ci.amien.sa.dto.UsersDto;
import ci.amien.sa.entites.Users;
import ci.amien.sa.services.UsersServices;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Stream;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NO_CONTENT;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(path = "users")
public class UsersController {

    private UsersServices userService;

    public UsersController(UsersServices userService) {
        this.userService = userService;
    }

    @ResponseStatus(value = HttpStatus.CREATED)
    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    public void create(@RequestBody Users user){
        this.userService.create(user);
     }

     @GetMapping
     public Stream<UsersDto> search(){
        return this.userService.search();
     }

    @GetMapping(path = "{id}", produces = APPLICATION_JSON_VALUE)
    public Users reads(@PathVariable int id) {
        return this.userService.reads(id);
//        try {
//            Users client = this.userService.reads(id);
//            return ResponseEntity.ok(client);
//        } catch (EntityNotFoundException exception) {
//            return ResponseEntity.status(BAD_REQUEST)
//                    .body(new ErrorEntity(null, exception.getMessage()));
//        }
    }

     @ResponseStatus(NO_CONTENT)
     @PutMapping(path = "{id}", consumes = APPLICATION_JSON_VALUE)
     public void update(@PathVariable int id,@RequestBody Users user){
        this.userService.update(id,user);
     }

}
