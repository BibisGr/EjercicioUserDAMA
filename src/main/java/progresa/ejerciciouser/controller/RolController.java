package progresa.ejerciciouser.controller;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import progresa.ejerciciouser.dto.Mensaje;
import progresa.ejerciciouser.dto.RolDTO;
import progresa.ejerciciouser.entity.Rol;
import progresa.ejerciciouser.service.RolService;
@RestController
@RequestMapping("/api/rol")
@CrossOrigin(origins = "*")
public class RolController {
    @Autowired
    private RolService rolService;

    @PostMapping("/create")
    public ResponseEntity<String> create(
            @RequestBody RolDTO rolDTO){
        if (StringUtils.isBlank(rolDTO.getNombre())){
            return new ResponseEntity<>(new
                     Mensaje("el nombre del rol no puede estar vacio"), HttpStatus.BAD_REQUEST);
        }
        if (rolService.rolExists(rolDTO.getNombre())){
            return  new ResponseEntity<>(new
                     Mensaje("el rol ya existe"),HttpStatus.BAD_REQUEST);
        }
        Rol rol = new Rol();
        rol.setNombre(rolDTO.getNombre());
        rolService.save(rol);
        return new ResponseEntity<>(new
                Mensaje("el rol ya existe"),HttpStatus.BAD_REQUEST);

    }
}
