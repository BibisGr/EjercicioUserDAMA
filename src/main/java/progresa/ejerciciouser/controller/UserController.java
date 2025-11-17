package progresa.ejerciciouser.controller;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import progresa.ejerciciouser.dto.Mensaje;
import progresa.ejerciciouser.dto.PostDTO;
import progresa.ejerciciouser.dto.UserDto;
import progresa.ejerciciouser.entity.Post;
import progresa.ejerciciouser.entity.Rol;
import progresa.ejerciciouser.entity.User;
import progresa.ejerciciouser.entity.UserProfile;
import progresa.ejerciciouser.service.PostService;
import progresa.ejerciciouser.service.RolService;
import progresa.ejerciciouser.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private PostService postService;
    @Autowired
    private RolService rolService;

    @GetMapping("/lista")
//    listar todos los usuarios
    public ResponseEntity<List<User>> List(){
        List<User> list = userService.list();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
//crear el usuario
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
        if(!rolService.rolExists(userDto.getRol())){
            return new ResponseEntity<>(new
                    Mensaje("el rol no existe"),
                    HttpStatus.BAD_REQUEST);
        }
        Rol rol = rolService.getRol(userDto.getRol()).get();
        User user = new User();
        user.setNombre(userDto.getNombre());
        user.setRol(rol);
        UserProfile userProfile = new UserProfile();
        userProfile.setNickname(userDto.getNickname());
        user.setUserProfile(userProfile);

        userService.create(user);
        return new ResponseEntity<>(new Mensaje("usuario agregado correctamente"),
                HttpStatus.OK);
    }
// crear los posts por usuario
    @PostMapping("{id}/post/create")
    public ResponseEntity<?> createPost(
            @PathVariable  Long id,
            @RequestBody PostDTO  postDTO
            ){
        if (!userService.existsById(id)){
            return new ResponseEntity<>(new
                    Mensaje("el id usuario no existe"),
                    HttpStatus.BAD_REQUEST);
        }
        if(StringUtils.isBlank(postDTO.getTitulo())){
            return  new ResponseEntity<>(new
                    Mensaje("el titulo no puede ser vacio"),
                    HttpStatus.BAD_REQUEST);
        }
        if(StringUtils.isBlank(postDTO.getContenido())){
            return  new ResponseEntity<>(new
                    Mensaje("el contenido no puede ser vacio"),
                    HttpStatus.BAD_REQUEST);
        }

        Post post = new Post();
        post.setUser(userService.findById(id).get());
        post.setTitulo(postDTO.getTitulo());
        post.setContenido(postDTO.getContenido());

        postService.save(post);
        return new ResponseEntity<>(new
                Mensaje("post creado correctamente"),
                HttpStatus.OK);
    }
    @GetMapping("/{id}/post")
    public ResponseEntity<?> getPost(
            @PathVariable Long id
    ){
        if (!userService.existsById(id)){
            return new ResponseEntity<>(new
                    Mensaje("el usuario no existe"),
                    HttpStatus.BAD_REQUEST);
        }
        List<Post> posts = postService.findAllByUserId(id);
        return  new ResponseEntity<>(posts, HttpStatus.OK);
    }

    @DeleteMapping("{idUser}/post/delete/{idPost}")
    public ResponseEntity<?> deletePost(
            @PathVariable Long idUser,
            @PathVariable Long idPost
    ){
        if (!userService.existsById(idUser)){
            return new ResponseEntity<>(new
                    Mensaje("el usuario no existe"),
                    HttpStatus.BAD_REQUEST);
        }
        if(!postService.findById(idPost)){
            return new ResponseEntity<>(new
                    Mensaje("el post no existe"),
                    HttpStatus.BAD_REQUEST);
        }
        postService.deleteById(idPost);
        return new ResponseEntity<>(new
                Mensaje("el post ha sido borrado correctamente"),
                HttpStatus.OK);

    }

}
