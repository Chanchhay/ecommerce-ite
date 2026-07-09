package co.istad.ecommerce.features.user;


import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProfileRepository
        extends JpaRepository<UserProfile, String> {
}