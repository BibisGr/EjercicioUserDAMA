package progresa.ejerciciouser.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import progresa.ejerciciouser.entity.User;

public interface UserRepository extends JpaRepository<User,Long> {
}
