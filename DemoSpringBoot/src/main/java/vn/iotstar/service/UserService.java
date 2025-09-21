package vn.iotstar.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vn.iotstar.Entity.User;

import java.util.Optional;

public interface UserService {
    
    // CRUD operations
    User save(User user);
    
    Optional<User> findById(Integer userId);
    
    void deleteById(Integer userId);
    
    Page<User> findAll(Pageable pageable);
    
    // Search operations
    Page<User> findByKeyword(String keyword, Pageable pageable);
    
    Page<User> findByRole(String role, Pageable pageable);
    
    Page<User> findByRoleAndKeyword(String role, String keyword, Pageable pageable);
    
    Page<User> findByIsActive(Boolean isActive, Pageable pageable);
    
    Page<User> findByFullnameContaining(String fullname, Pageable pageable);
    
    Page<User> findByUsernameContaining(String username, Pageable pageable);
    
    Page<User> findByEmailContaining(String email, Pageable pageable);
    
    // Utility methods
    Optional<User> findByUsername(String username);
    
    Optional<User> findByEmail(String email);
    
    Optional<User> findByUsernameOrEmail(String username, String email);
    
    long countByRole(String role);
    
    long countByIsActive(Boolean isActive);
    
    boolean existsByUsername(String username);
    
    boolean existsByEmail(String email);
}
