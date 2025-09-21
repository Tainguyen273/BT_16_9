package vn.iotstar.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import vn.iotstar.Entity.User;
import vn.iotstar.service.UserService;

@Controller
@RequestMapping("/admin/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ===================== LIST + SEARCH + PAGINATION =====================

    @GetMapping("")
    public String list(@RequestParam(name = "keyword", required = false) String keyword,
                      @RequestParam(name = "role", required = false) String role,
                      @RequestParam(name = "page", defaultValue = "0") int page,
                      @RequestParam(name = "size", defaultValue = "10") int size, 
                      Model model) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "userId"));
        Page<User> userPage;

        if (StringUtils.hasText(keyword) && StringUtils.hasText(role)) {
            userPage = userService.findByRoleAndKeyword(role.trim(), keyword.trim(), pageable);
        } else if (StringUtils.hasText(keyword)) {
            userPage = userService.findByKeyword(keyword.trim(), pageable);
        } else if (StringUtils.hasText(role)) {
            userPage = userService.findByRole(role.trim(), pageable);
        } else {
            userPage = userService.findAll(pageable);
        }

        model.addAttribute("page", userPage);
        model.addAttribute("keyword", keyword);
        model.addAttribute("role", role);
        model.addAttribute("pageTitle", "Danh sách User");
        return "users/list";
    }

    // ===================== CREATE =====================

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("pageTitle", "Tạo mới User");
        return "users/form";
    }

    @PostMapping("/add")
    public String save(@ModelAttribute("user") User user, RedirectAttributes ra) {
        // Kiểm tra username đã tồn tại
        if (userService.existsByUsername(user.getUsername())) {
            ra.addFlashAttribute("errorMessage", "Username đã tồn tại!");
            return "redirect:/admin/users/add";
        }
        
        // Kiểm tra email đã tồn tại
        if (userService.existsByEmail(user.getEmail())) {
            ra.addFlashAttribute("errorMessage", "Email đã tồn tại!");
            return "redirect:/admin/users/add";
        }
        
        userService.save(user);
        ra.addFlashAttribute("successMessage", "Đã tạo User thành công!");
        return "redirect:/admin/users";
    }

    // ===================== EDIT =====================

    @GetMapping("/edit/{userId}")
    public String edit(@PathVariable("userId") Integer userId, Model model, RedirectAttributes ra) {
        Optional<User> opt = userService.findById(userId);
        if (opt.isEmpty()) {
            ra.addFlashAttribute("errorMessage", "Không tìm thấy User ID: " + userId);
            return "redirect:/admin/users";
        }
        model.addAttribute("user", opt.get());
        model.addAttribute("pageTitle", "Cập nhật User");
        return "users/form";
    }

    @PostMapping("/edit")
    public String update(@ModelAttribute("user") User user, RedirectAttributes ra) {
        // Kiểm tra username đã tồn tại (trừ user hiện tại)
        Optional<User> existingUser = userService.findByUsername(user.getUsername());
        if (existingUser.isPresent() && existingUser.get().getUserId() != user.getUserId()) {
            ra.addFlashAttribute("errorMessage", "Username đã tồn tại!");
            return "redirect:/admin/users/edit/" + user.getUserId();
        }
        
        // Kiểm tra email đã tồn tại (trừ user hiện tại)
        Optional<User> existingEmail = userService.findByEmail(user.getEmail());
        if (existingEmail.isPresent() && existingEmail.get().getUserId() != user.getUserId()) {
            ra.addFlashAttribute("errorMessage", "Email đã tồn tại!");
            return "redirect:/admin/users/edit/" + user.getUserId();
        }
        
        userService.save(user);
        ra.addFlashAttribute("successMessage", "Đã cập nhật User thành công!");
        return "redirect:/admin/users";
    }

    // ===================== DELETE =====================

    @PostMapping("/delete/{userId}")
    public String delete(@PathVariable("userId") Integer userId, RedirectAttributes ra) {
        userService.deleteById(userId);
        ra.addFlashAttribute("successMessage", "Đã xóa User!");
        return "redirect:/admin/users";
    }

    // ===================== TOGGLE ACTIVE STATUS =====================

    @PostMapping("/toggle-status/{userId}")
    public String toggleStatus(@PathVariable("userId") Integer userId, RedirectAttributes ra) {
        Optional<User> opt = userService.findById(userId);
        if (opt.isPresent()) {
            User user = opt.get();
            user.setIsActive(!user.getIsActive());
            userService.save(user);
            ra.addFlashAttribute("successMessage", "Đã cập nhật trạng thái User!");
        } else {
            ra.addFlashAttribute("errorMessage", "Không tìm thấy User!");
        }
        return "redirect:/admin/users";
    }

    // ===================== VIEW DETAILS =====================

    @GetMapping("/view/{userId}")
    public String view(@PathVariable("userId") Integer userId, Model model, RedirectAttributes ra) {
        Optional<User> opt = userService.findById(userId);
        if (opt.isEmpty()) {
            ra.addFlashAttribute("errorMessage", "Không tìm thấy User ID: " + userId);
            return "redirect:/admin/users";
        }
        model.addAttribute("user", opt.get());
        model.addAttribute("pageTitle", "Chi tiết User");
        return "users/view";
    }
}
