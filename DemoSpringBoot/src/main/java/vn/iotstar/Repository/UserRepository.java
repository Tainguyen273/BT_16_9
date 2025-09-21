package vn.iotstar.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.iotstar.Entity.User;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    // Tìm kiếm theo username
    Optional<User> findByUsername(String username);

    // Tìm kiếm theo email
    Optional<User> findByEmail(String email);

    // Tìm kiếm theo username hoặc email
    Optional<User> findByUsernameOrEmail(String username, String email);

    // Tìm kiếm theo role
    Page<User> findByRole(String role, Pageable pageable);

    // Tìm kiếm theo trạng thái active
    Page<User> findByIsActive(Boolean isActive, Pageable pageable);

    // Tìm kiếm theo fullname chứa từ khóa
    Page<User> findByFullnameContainingIgnoreCase(String fullname, Pageable pageable);

    // Tìm kiếm theo username chứa từ khóa
    Page<User> findByUsernameContainingIgnoreCase(String username, Pageable pageable);

    // Tìm kiếm theo email chứa từ khóa
    Page<User> findByEmailContainingIgnoreCase(String email, Pageable pageable);

    // Tìm kiếm tổng hợp: fullname, username, email
    @Query("SELECT u FROM User u WHERE " +
           "LOWER(u.fullname) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(u.username) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(u.email) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<User> findByKeyword(@Param("keyword") String keyword, Pageable pageable);

    // Tìm kiếm theo role và keyword
    @Query("SELECT u FROM User u WHERE u.role = :role AND " +
           "(LOWER(u.fullname) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(u.username) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(u.email) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<User> findByRoleAndKeyword(@Param("role") String role, @Param("keyword") String keyword, Pageable pageable);

    // Đếm số user theo role
    long countByRole(String role);

    // Đếm số user active
    long countByIsActive(Boolean isActive);

    // Kiểm tra tồn tại theo username
    boolean existsByUsername(String username);

    // Kiểm tra tồn tại theo email
    boolean existsByEmail(String email);
}
