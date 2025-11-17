package progresa.ejerciciouser.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import progresa.ejerciciouser.dao.RolRepository;
import progresa.ejerciciouser.entity.Rol;

import java.util.Optional;

@Service
@Transactional
public class RolService {
    @Autowired
    private RolRepository rolRepository;

    public boolean rolExists(String nombre) {
        return rolRepository.existsByNombre(nombre);
    }

    public  void save(Rol rol){
        rolRepository.save(rol);
    }

    public Optional<Rol> getRol(String rol){
        return rolRepository.findByNombre(rol);
    }
}
