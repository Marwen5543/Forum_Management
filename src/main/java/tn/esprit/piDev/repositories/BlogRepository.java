package tn.esprit.piDev.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.piDev.entities.Blog;
import tn.esprit.piDev.entities.User;

public interface BlogRepository extends JpaRepository<Blog,Long> {


}
