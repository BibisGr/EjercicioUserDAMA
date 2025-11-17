package progresa.ejerciciouser.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import progresa.ejerciciouser.entity.Post;

import java.util.List;

public interface PostRepository
        extends JpaRepository<Post, Long> {
    List<Post> findByUserId(Long userId);
}
