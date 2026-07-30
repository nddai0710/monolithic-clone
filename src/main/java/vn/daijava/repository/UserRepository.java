package vn.daijava.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import vn.daijava.model.UserEntity;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByUsername(String username);

    Optional<UserEntity> findByEmail(String email);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    // native query tuân thủ định dạng lowercase
    @Query(value = "select * from tbl_users where status = 'active'", nativeQuery = true)
    java.util.List<UserEntity> findAllActiveUsers();
}