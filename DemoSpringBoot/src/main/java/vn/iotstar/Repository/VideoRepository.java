package vn.iotstar.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.iotstar.Entity.Video;
import vn.iotstar.Entity.Category;
import vn.iotstar.Entity.User;

import java.util.List;

@Repository
public interface VideoRepository extends JpaRepository<Video, Integer> {

    // Tìm kiếm theo title chứa từ khóa
    Page<Video> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    // Tìm kiếm theo description chứa từ khóa
    Page<Video> findByDescriptionContainingIgnoreCase(String description, Pageable pageable);

    // Tìm kiếm theo category
    Page<Video> findByCategory(Category category, Pageable pageable);

    // Tìm kiếm theo user
    Page<Video> findByUser(User user, Pageable pageable);

    // Tìm kiếm theo trạng thái active
    Page<Video> findByIsActive(Boolean isActive, Pageable pageable);

    // Tìm kiếm theo category và active
    Page<Video> findByCategoryAndIsActive(Category category, Boolean isActive, Pageable pageable);

    // Tìm kiếm theo user và active
    Page<Video> findByUserAndIsActive(User user, Boolean isActive, Pageable pageable);

    // Tìm kiếm tổng hợp: title, description
    @Query("SELECT v FROM Video v WHERE " +
           "LOWER(v.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(v.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Video> findByKeyword(@Param("keyword") String keyword, Pageable pageable);

    // Tìm kiếm theo category và keyword
    @Query("SELECT v FROM Video v WHERE v.category = :category AND " +
           "(LOWER(v.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(v.description) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Video> findByCategoryAndKeyword(@Param("category") Category category, @Param("keyword") String keyword, Pageable pageable);

    // Tìm kiếm theo user và keyword
    @Query("SELECT v FROM Video v WHERE v.user = :user AND " +
           "(LOWER(v.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(v.description) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Video> findByUserAndKeyword(@Param("user") User user, @Param("keyword") String keyword, Pageable pageable);

    // Tìm kiếm theo category, user và keyword
    @Query("SELECT v FROM Video v WHERE v.category = :category AND v.user = :user AND " +
           "(LOWER(v.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(v.description) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Video> findByCategoryAndUserAndKeyword(@Param("category") Category category, @Param("user") User user, @Param("keyword") String keyword, Pageable pageable);

    // Tìm video có lượt xem cao nhất
    @Query("SELECT v FROM Video v WHERE v.isActive = true ORDER BY v.views DESC")
    Page<Video> findTopVideosByViews(Pageable pageable);

    // Tìm video có lượt like cao nhất
    @Query("SELECT v FROM Video v WHERE v.isActive = true ORDER BY v.likes DESC")
    Page<Video> findTopVideosByLikes(Pageable pageable);

    // Tìm video mới nhất
    @Query("SELECT v FROM Video v WHERE v.isActive = true ORDER BY v.createdAt DESC")
    Page<Video> findLatestVideos(Pageable pageable);

    // Đếm số video theo category
    long countByCategory(Category category);

    // Đếm số video theo user
    long countByUser(User user);

    // Đếm số video active
    long countByIsActive(Boolean isActive);

    // Tìm video theo category ID
    @Query("SELECT v FROM Video v WHERE v.category.cateId = :categoryId")
    Page<Video> findByCategoryId(@Param("categoryId") Integer categoryId, Pageable pageable);

    // Tìm video theo user ID
    @Query("SELECT v FROM Video v WHERE v.user.userId = :userId")
    Page<Video> findByUserId(@Param("userId") Integer userId, Pageable pageable);

    // Đếm số video theo category ID
    @Query("SELECT COUNT(v) FROM Video v WHERE v.category.cateId = :categoryId")
    long countByCategoryId(@Param("categoryId") Integer categoryId);

    // Đếm số video theo user ID
    @Query("SELECT COUNT(v) FROM Video v WHERE v.user.userId = :userId")
    long countByUserId(@Param("userId") Integer userId);
}
