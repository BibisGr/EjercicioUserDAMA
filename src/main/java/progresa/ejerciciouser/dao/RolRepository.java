package progresa.ejerciciouser.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import progresa.ejerciciouser.entity.Rol;

import java.util.Optional;

public interface RolRepository extends JpaRepository<Rol, Long> {
    boolean existsByNombre(String nombre);

    Optional<Rol> findByNombre(String nombre);
}
