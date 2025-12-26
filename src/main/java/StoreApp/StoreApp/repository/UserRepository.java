package StoreApp.StoreApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import StoreApp.StoreApp.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
	User findByEmail(String email);
	User findByIdAndRole(String id, String role);
}
