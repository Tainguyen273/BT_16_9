package vn.iotstar.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.iotstar.Entity.Video;
import vn.iotstar.Entity.Category;
import vn.iotstar.Entity.User;
import vn.iotstar.Repository.VideoRepository;
import vn.iotstar.service.VideoService;

import java.util.Optional;

@Service
public class VideoServiceImpl implements VideoService {

    @Autowired
    private VideoRepository videoRepository;

    @Override
    public Video save(Video video) {
        return videoRepository.save(video);
    }

    @Override
    public Optional<Video> findById(Integer videoId) {
        return videoRepository.findById(videoId);
    }

    @Override
    public void deleteById(Integer videoId) {
        videoRepository.deleteById(videoId);
    }

    @Override
    public Page<Video> findAll(Pageable pageable) {
        return videoRepository.findAll(pageable);
    }

    @Override
    public Page<Video> findByKeyword(String keyword, Pageable pageable) {
        return videoRepository.findByKeyword(keyword, pageable);
    }

    @Override
    public Page<Video> findByTitleContaining(String title, Pageable pageable) {
        return videoRepository.findByTitleContainingIgnoreCase(title, pageable);
    }

    @Override
    public Page<Video> findByDescriptionContaining(String description, Pageable pageable) {
        return videoRepository.findByDescriptionContainingIgnoreCase(description, pageable);
    }

    @Override
    public Page<Video> findByCategory(Category category, Pageable pageable) {
        return videoRepository.findByCategory(category, pageable);
    }

    @Override
    public Page<Video> findByUser(User user, Pageable pageable) {
        return videoRepository.findByUser(user, pageable);
    }

    @Override
    public Page<Video> findByCategoryAndKeyword(Category category, String keyword, Pageable pageable) {
        return videoRepository.findByCategoryAndKeyword(category, keyword, pageable);
    }

    @Override
    public Page<Video> findByUserAndKeyword(User user, String keyword, Pageable pageable) {
        return videoRepository.findByUserAndKeyword(user, keyword, pageable);
    }

    @Override
    public Page<Video> findByCategoryAndUserAndKeyword(Category category, User user, String keyword, Pageable pageable) {
        return videoRepository.findByCategoryAndUserAndKeyword(category, user, keyword, pageable);
    }

    @Override
    public Page<Video> findByIsActive(Boolean isActive, Pageable pageable) {
        return videoRepository.findByIsActive(isActive, pageable);
    }

    @Override
    public Page<Video> findByCategoryAndIsActive(Category category, Boolean isActive, Pageable pageable) {
        return videoRepository.findByCategoryAndIsActive(category, isActive, pageable);
    }

    @Override
    public Page<Video> findByUserAndIsActive(User user, Boolean isActive, Pageable pageable) {
        return videoRepository.findByUserAndIsActive(user, isActive, pageable);
    }

    @Override
    public Page<Video> findTopVideosByViews(Pageable pageable) {
        return videoRepository.findTopVideosByViews(pageable);
    }

    @Override
    public Page<Video> findTopVideosByLikes(Pageable pageable) {
        return videoRepository.findTopVideosByLikes(pageable);
    }

    @Override
    public Page<Video> findLatestVideos(Pageable pageable) {
        return videoRepository.findLatestVideos(pageable);
    }

    @Override
    public Page<Video> findByCategoryId(Integer categoryId, Pageable pageable) {
        return videoRepository.findByCategoryId(categoryId, pageable);
    }

    @Override
    public Page<Video> findByUserId(Integer userId, Pageable pageable) {
        return videoRepository.findByUserId(userId, pageable);
    }

    @Override
    public long countByCategory(Category category) {
        return videoRepository.countByCategory(category);
    }

    @Override
    public long countByUser(User user) {
        return videoRepository.countByUser(user);
    }

    @Override
    public long countByIsActive(Boolean isActive) {
        return videoRepository.countByIsActive(isActive);
    }

    @Override
    public long countByCategoryId(Integer categoryId) {
        return videoRepository.countByCategoryId(categoryId);
    }

    @Override
    public long countByUserId(Integer userId) {
        return videoRepository.countByUserId(userId);
    }
}
