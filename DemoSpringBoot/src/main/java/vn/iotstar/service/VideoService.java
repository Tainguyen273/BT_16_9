package vn.iotstar.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vn.iotstar.Entity.Video;
import vn.iotstar.Entity.Category;
import vn.iotstar.Entity.User;

import java.util.Optional;

public interface VideoService {
    
    // CRUD operations
    Video save(Video video);
    
    Optional<Video> findById(Integer videoId);
    
    void deleteById(Integer videoId);
    
    Page<Video> findAll(Pageable pageable);
    
    // Search operations
    Page<Video> findByKeyword(String keyword, Pageable pageable);
    
    Page<Video> findByTitleContaining(String title, Pageable pageable);
    
    Page<Video> findByDescriptionContaining(String description, Pageable pageable);
    
    Page<Video> findByCategory(Category category, Pageable pageable);
    
    Page<Video> findByUser(User user, Pageable pageable);
    
    Page<Video> findByCategoryAndKeyword(Category category, String keyword, Pageable pageable);
    
    Page<Video> findByUserAndKeyword(User user, String keyword, Pageable pageable);
    
    Page<Video> findByCategoryAndUserAndKeyword(Category category, User user, String keyword, Pageable pageable);
    
    Page<Video> findByIsActive(Boolean isActive, Pageable pageable);
    
    Page<Video> findByCategoryAndIsActive(Category category, Boolean isActive, Pageable pageable);
    
    Page<Video> findByUserAndIsActive(User user, Boolean isActive, Pageable pageable);
    
    // Special queries
    Page<Video> findTopVideosByViews(Pageable pageable);
    
    Page<Video> findTopVideosByLikes(Pageable pageable);
    
    Page<Video> findLatestVideos(Pageable pageable);
    
    // By ID queries
    Page<Video> findByCategoryId(Integer categoryId, Pageable pageable);
    
    Page<Video> findByUserId(Integer userId, Pageable pageable);
    
    // Count methods
    long countByCategory(Category category);
    
    long countByUser(User user);
    
    long countByIsActive(Boolean isActive);
    
    long countByCategoryId(Integer categoryId);
    
    long countByUserId(Integer userId);
}
