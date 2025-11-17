package progresa.ejerciciouser.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import progresa.ejerciciouser.entity.UserProfile;

public interface UserProfilerepository extends JpaRepository<UserProfile, Long> {
    boolean existsByNickname(String nickname);
}
