package Scheduled_Generator.sg_backend.Repo;

import Scheduled_Generator.sg_backend.Entity.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserDetailsRepo extends JpaRepository<UserDetails,Integer>
{
    public Optional<UserDetails> findByUserName(String userName);
}
