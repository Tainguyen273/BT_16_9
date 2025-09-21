package vn.iotstar.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import vn.iotstar.Entity.Video;
import vn.iotstar.Entity.Category;
import vn.iotstar.Entity.User;
import vn.iotstar.service.VideoService;
import vn.iotstar.service.CategoryService;
import vn.iotstar.service.UserService;

@Controller
@RequestMapping("/admin/videos")
public class VideoController {

    private final VideoService videoService;
    private final CategoryService categoryService;
    private final UserService userService;

    @Autowired
    public VideoController(VideoService videoService, CategoryService categoryService, UserService userService) {
        this.videoService = videoService;
        this.categoryService = categoryService;
        this.userService = userService;
    }

    // ===================== LIST + SEARCH + PAGINATION =====================

    @GetMapping("")
    public String list(@RequestParam(name = "keyword", required = false) String keyword,
                      @RequestParam(name = "categoryId", required = false) Integer categoryId,
                      @RequestParam(name = "userId", required = false) Integer userId,
                      @RequestParam(name = "page", defaultValue = "0") int page,
                      @RequestParam(name = "size", defaultValue = "10") int size, 
                      Model model) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "videoId"));
        Page<Video> videoPage;

        if (StringUtils.hasText(keyword) && categoryId != null && userId != null) {
            Optional<Category> category = categoryService.findById(categoryId);
            Optional<User> user = userService.findById(userId);
            if (category.isPresent() && user.isPresent()) {
                videoPage = videoService.findByCategoryAndUserAndKeyword(category.get(), user.get(), keyword.trim(), pageable);
            } else {
                videoPage = videoService.findByKeyword(keyword.trim(), pageable);
            }
        } else if (StringUtils.hasText(keyword) && categoryId != null) {
            Optional<Category> category = categoryService.findById(categoryId);
            if (category.isPresent()) {
                videoPage = videoService.findByCategoryAndKeyword(category.get(), keyword.trim(), pageable);
            } else {
                videoPage = videoService.findByKeyword(keyword.trim(), pageable);
            }
        } else if (StringUtils.hasText(keyword) && userId != null) {
            Optional<User> user = userService.findById(userId);
            if (user.isPresent()) {
                videoPage = videoService.findByUserAndKeyword(user.get(), keyword.trim(), pageable);
            } else {
                videoPage = videoService.findByKeyword(keyword.trim(), pageable);
            }
        } else if (StringUtils.hasText(keyword)) {
            videoPage = videoService.findByKeyword(keyword.trim(), pageable);
        } else if (categoryId != null) {
            videoPage = videoService.findByCategoryId(categoryId, pageable);
        } else if (userId != null) {
            videoPage = videoService.findByUserId(userId, pageable);
        } else {
            videoPage = videoService.findAll(pageable);
        }

        // Lấy danh sách categories và users cho dropdown
        Page<Category> categories = categoryService.findAll(PageRequest.of(0, 1000));
        Page<User> users = userService.findAll(PageRequest.of(0, 1000));

        model.addAttribute("page", videoPage);
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("userId", userId);
        model.addAttribute("categories", categories.getContent());
        model.addAttribute("users", users.getContent());
        model.addAttribute("pageTitle", "Danh sách Video");
        return "videos/list";
    }

    // ===================== CREATE =====================

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("video", new Video());
        model.addAttribute("pageTitle", "Tạo mới Video");
        
        // Lấy danh sách categories và users cho dropdown
        Page<Category> categories = categoryService.findAll(PageRequest.of(0, 1000));
        Page<User> users = userService.findAll(PageRequest.of(0, 1000));
        model.addAttribute("categories", categories.getContent());
        model.addAttribute("users", users.getContent());
        
        return "videos/form";
    }

    @PostMapping("/add")
    public String save(@ModelAttribute("video") Video video, RedirectAttributes ra) {
        videoService.save(video);
        ra.addFlashAttribute("successMessage", "Đã tạo Video thành công!");
        return "redirect:/admin/videos";
    }

    // ===================== EDIT =====================

    @GetMapping("/edit/{videoId}")
    public String edit(@PathVariable("videoId") Integer videoId, Model model, RedirectAttributes ra) {
        Optional<Video> opt = videoService.findById(videoId);
        if (opt.isEmpty()) {
            ra.addFlashAttribute("errorMessage", "Không tìm thấy Video ID: " + videoId);
            return "redirect:/admin/videos";
        }
        model.addAttribute("video", opt.get());
        model.addAttribute("pageTitle", "Cập nhật Video");
        
        // Lấy danh sách categories và users cho dropdown
        Page<Category> categories = categoryService.findAll(PageRequest.of(0, 1000));
        Page<User> users = userService.findAll(PageRequest.of(0, 1000));
        model.addAttribute("categories", categories.getContent());
        model.addAttribute("users", users.getContent());
        
        return "videos/form";
    }

    @PostMapping("/edit")
    public String update(@ModelAttribute("video") Video video, RedirectAttributes ra) {
        videoService.save(video);
        ra.addFlashAttribute("successMessage", "Đã cập nhật Video thành công!");
        return "redirect:/admin/videos";
    }

    // ===================== DELETE =====================

    @PostMapping("/delete/{videoId}")
    public String delete(@PathVariable("videoId") Integer videoId, RedirectAttributes ra) {
        videoService.deleteById(videoId);
        ra.addFlashAttribute("successMessage", "Đã xóa Video!");
        return "redirect:/admin/videos";
    }

    // ===================== TOGGLE ACTIVE STATUS =====================

    @PostMapping("/toggle-status/{videoId}")
    public String toggleStatus(@PathVariable("videoId") Integer videoId, RedirectAttributes ra) {
        Optional<Video> opt = videoService.findById(videoId);
        if (opt.isPresent()) {
            Video video = opt.get();
            video.setIsActive(!video.getIsActive());
            videoService.save(video);
            ra.addFlashAttribute("successMessage", "Đã cập nhật trạng thái Video!");
        } else {
            ra.addFlashAttribute("errorMessage", "Không tìm thấy Video!");
        }
        return "redirect:/admin/videos";
    }

    // ===================== VIEW DETAILS =====================

    @GetMapping("/view/{videoId}")
    public String view(@PathVariable("videoId") Integer videoId, Model model, RedirectAttributes ra) {
        Optional<Video> opt = videoService.findById(videoId);
        if (opt.isEmpty()) {
            ra.addFlashAttribute("errorMessage", "Không tìm thấy Video ID: " + videoId);
            return "redirect:/admin/videos";
        }
        model.addAttribute("video", opt.get());
        model.addAttribute("pageTitle", "Chi tiết Video");
        return "videos/view";
    }

    // ===================== SPECIAL QUERIES =====================

    @GetMapping("/top-views")
    public String topViews(@RequestParam(name = "page", defaultValue = "0") int page,
                          @RequestParam(name = "size", defaultValue = "10") int size, 
                          Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Video> videoPage = videoService.findTopVideosByViews(pageable);
        
        model.addAttribute("page", videoPage);
        model.addAttribute("pageTitle", "Video có lượt xem cao nhất");
        return "videos/list";
    }

    @GetMapping("/top-likes")
    public String topLikes(@RequestParam(name = "page", defaultValue = "0") int page,
                          @RequestParam(name = "size", defaultValue = "10") int size, 
                          Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Video> videoPage = videoService.findTopVideosByLikes(pageable);
        
        model.addAttribute("page", videoPage);
        model.addAttribute("pageTitle", "Video có lượt like cao nhất");
        return "videos/list";
    }

    @GetMapping("/latest")
    public String latest(@RequestParam(name = "page", defaultValue = "0") int page,
                        @RequestParam(name = "size", defaultValue = "10") int size, 
                        Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Video> videoPage = videoService.findLatestVideos(pageable);
        
        model.addAttribute("page", videoPage);
        model.addAttribute("pageTitle", "Video mới nhất");
        return "videos/list";
    }
}
