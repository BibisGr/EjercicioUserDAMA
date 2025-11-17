package progresa.ejerciciouser.controller;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import progresa.ejerciciouser.dto.Mensaje;
import progresa.ejerciciouser.dto.UserDto;
import progresa.ejerciciouser.entity.User;
import progresa.ejerciciouser.entity.UserProfile;
import progresa.ejerciciouser.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/lista")
    public ResponseEntity<List<User>> List(){
        List<User> list = userService.list();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody UserDto userDto){
        if (StringUtils.isBlank(userDto.getNombre())){
            return  new ResponseEntity<>(new Mensaje("el nombre no puede ser vacio"),
                    HttpStatus.BAD_REQUEST);
        }
        if (StringUtils.isBlank(userDto.getNickname())){
            return  new ResponseEntity<>(new Mensaje("el nickname no puede ser vacio"),
                    HttpStatus.BAD_REQUEST);
        }
        if (userService.existsByNickname(userDto.getNickname())){
            return new ResponseEntity<>(new Mensaje("el nickname ya existe, seleccione otro"),
                    HttpStatus.BAD_REQUEST);
        }
        if (!StringUtils.isAllLowerCase(userDto.getNickname())){
            return new ResponseEntity<>(new Mensaje("el nickname debe ser todo en minuscula"),
                    HttpStatus.BAD_REQUEST);
        }
        User user = new User();
        user.setNombre(userDto.getNombre());

        UserProfile userProfile = new UserProfile();
        userProfile.setNickname(userDto.getNickname());

        user.setUserProfile(userProfile);
        userService.create(user);
        return new ResponseEntity<>(new Mensaje("usuario agregado correctamente"),
                HttpStatus.OK);
    }
}
