package progresa.ejerciciouser.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private String nombre;
    private String nickname;
}

// estructura del JSON
//    {
//        "nombre":"Jose Luis Glez Perez";
//        "userProfileDTO":{
//                            "nickname":"Joselu39"
//                            };
//    }
//estructura del JSON
//    {
//        "nombre":"Jose Luis Glez Perez";
//        "nickname":"Joselu39"
//    }
