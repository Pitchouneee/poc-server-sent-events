package fr.corentinbringer.poc_sse.repository;

import fr.corentinbringer.poc_sse.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}
