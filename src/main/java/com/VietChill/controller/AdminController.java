package com.VietChill.controller;

import com.VietChill.repository.*;
import com.VietChill.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import java.util.ArrayList;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.*;
import java.util.UUID;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired private AdminRepository adminRepository;
    @Autowired private TourRepository tourRepository;
    @Autowired private UserCredRepository userCredRepository;
    @Autowired private UserQueryRepository userQueryRepository;
    @Autowired private BookingOrderRepository bookingOrderRepository;
    @Autowired private BookingDetailRepository bookingDetailRepository;
    @Autowired private TourImageRepository tourImageRepository;

    // ================= 1. ĐĂNG NHẬP & ĐĂNG XUẤT =================
    @GetMapping("")
    public String adminLogin() { return "admin/index"; }

    @PostMapping("/login")
    public String login(@RequestParam("admin_name") String adminName,
                        @RequestParam("admin_pass") String adminPass, HttpSession session) {
        Admin admin = adminRepository.findByAdminNameAndAdminPass(adminName, adminPass);
        if (admin != null) {
            session.setAttribute("adminLogin", true);
            return "redirect:/admin/dashboard";
        }
        return "redirect:/admin?error=login_failed";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute("adminLogin");
        return "redirect:/admin";
    }

    // ================= 2. DASHBOARD =================
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (session.getAttribute("adminLogin") == null) return "redirect:/admin";

        long totalUsers = userCredRepository.count();
        long totalQueries = userQueryRepository.count();
        long totalPending = 0;
        long totalRevenue = 0;

        List<BookingOrder> allOrders = bookingOrderRepository.findAll();
        for(BookingOrder order : allOrders) {
            if ("pending".equals(order.getBookingStatus())) totalPending++;
            if ("booked".equals(order.getBookingStatus()) && order.getTransAmt() != null) totalRevenue += order.getTransAmt();
        }

        model.addAttribute("totalUsers", totalUsers);
        model.addAttribute("totalQueries", totalQueries);
        model.addAttribute("totalPending", totalPending);
        model.addAttribute("totalRevenue", totalRevenue);
        return "admin/dashboard";
    }

    // ================= 3. QUẢN LÝ TOUR & ẢNH =================
    @GetMapping("/tours")
    public String adminTours(HttpSession session, Model model) {
        if (session.getAttribute("adminLogin") == null) return "redirect:/admin";
        List<Tour> tours = tourRepository.findByRemovedOrderByIdDesc(0);
        model.addAttribute("tours", tours);
        return "admin/tours";
    }

    @PostMapping("/tours/add")
    public String addTour(@RequestParam("name") String name, @RequestParam("location") String location,
                          @RequestParam("price") Integer price, @RequestParam("duration") String duration,
                          @RequestParam("desc") String desc, HttpSession session) {
        if (session.getAttribute("adminLogin") == null) return "redirect:/admin";
        Tour newTour = new Tour();
        newTour.setName(name); newTour.setLocation(location); newTour.setPrice(price);
        newTour.setDuration(duration); newTour.setDescription(desc);
        newTour.setStatus(1); newTour.setRemoved(0);
        tourRepository.save(newTour);
        return "redirect:/admin/tours";
    }

    @PostMapping("/tours/toggle")
    public String toggleTourStatus(@RequestParam("tour_id") Integer id, @RequestParam("status") Integer status, HttpSession session) {
        if (session.getAttribute("adminLogin") == null) return "redirect:/admin";
        Tour tour = tourRepository.findById(id).orElse(null);
        if(tour != null) { tour.setStatus(status); tourRepository.save(tour); }
        return "redirect:/admin/tours";
    }

    @PostMapping("/tours/delete")
    public String deleteTour(@RequestParam("tour_id") Integer id, HttpSession session) {
        if (session.getAttribute("adminLogin") == null) return "redirect:/admin";
        Tour tour = tourRepository.findById(id).orElse(null);
        if(tour != null) { tour.setRemoved(1); tourRepository.save(tour); }
        return "redirect:/admin/tours";
    }

    @GetMapping("/tours/images")
    public String tourImages(@RequestParam("id") Integer tourId, Model model, HttpSession session) {
        if (session.getAttribute("adminLogin") == null) return "redirect:/admin";
        Tour tour = tourRepository.findById(tourId).orElse(null);
        List<TourImage> images = tourImageRepository.findByTourId(tourId);
        model.addAttribute("tour", tour);
        model.addAttribute("images", images);
        return "admin/tour_images";
    }

    @PostMapping("/tours/images/add")
    public String addTourImage(@RequestParam("tour_id") Integer tourId, @RequestParam("image") MultipartFile multipartFile, HttpSession session) {
        if (session.getAttribute("adminLogin") == null) return "redirect:/admin";
        if (!multipartFile.isEmpty()) {
            try {
                String originalFilename = multipartFile.getOriginalFilename();
                String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
                String fileName = "IMG_" + UUID.randomUUID().toString().substring(0, 8) + ext;
                String uploadDir = "src/main/resources/static/images/tours/";
                Path uploadPath = Paths.get(uploadDir);
                if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);
                try (java.io.InputStream inputStream = multipartFile.getInputStream()) {
                    Path filePath = uploadPath.resolve(fileName);
                    Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
                }
                TourImage tourImage = new TourImage();
                tourImage.setTourId(tourId); tourImage.setImage(fileName); tourImage.setThumb(0);
                tourImageRepository.save(tourImage);
            } catch (Exception e) { e.printStackTrace(); }
        }
        return "redirect:/admin/tours/images?id=" + tourId;
    }

    @PostMapping("/tours/images/delete")
    public String deleteTourImage(@RequestParam("image_id") Integer imageId, @RequestParam("tour_id") Integer tourId, HttpSession session) {
        if (session.getAttribute("adminLogin") == null) return "redirect:/admin";
        tourImageRepository.deleteById(imageId);
        return "redirect:/admin/tours/images?id=" + tourId;
    }

    @PostMapping("/tours/images/thumb")
    public String setThumbnail(@RequestParam("image_id") Integer imageId, @RequestParam("tour_id") Integer tourId, HttpSession session) {
        if (session.getAttribute("adminLogin") == null) return "redirect:/admin";
        List<TourImage> allImages = tourImageRepository.findByTourId(tourId);
        for (TourImage img : allImages) { img.setThumb(0); tourImageRepository.save(img); }
        TourImage thumbImage = tourImageRepository.findById(imageId).orElse(null);
        if (thumbImage != null) { thumbImage.setThumb(1); tourImageRepository.save(thumbImage); }
        return "redirect:/admin/tours/images?id=" + tourId;
    }

    // ================= 4. ĐƠN ĐẶT TOUR (CÓ TÌM KIẾM & HỦY) =================
    public static class AdminBookingItem {
        public BookingOrder order;
        public BookingDetail detail;
        public AdminBookingItem(BookingOrder order, BookingDetail detail) {
            this.order = order; this.detail = detail;
        }
    }

    @GetMapping("/new_bookings")
    public String adminNewBookings(@RequestParam(value = "search", required = false) String search, HttpSession session, Model model) {
        if (session.getAttribute("adminLogin") == null) return "redirect:/admin";
        List<BookingOrder> orders = bookingOrderRepository.findAll();
        List<AdminBookingItem> bookingList = new ArrayList<>();
        for (BookingOrder order : orders) {
            BookingDetail detail = bookingDetailRepository.findByBookingId(order.getBookingId());
            if (detail != null) {
                // Lọc theo từ khóa tìm kiếm
                if (search != null && !search.trim().isEmpty()) {
                    String s = search.toLowerCase();
                    boolean matchOrder = order.getOrderId() != null && order.getOrderId().toLowerCase().contains(s);
                    boolean matchName = detail.getUserName() != null && detail.getUserName().toLowerCase().contains(s);
                    boolean matchPhone = detail.getPhonenum() != null && detail.getPhonenum().toLowerCase().contains(s);
                    if (!matchOrder && !matchName && !matchPhone) continue;
                }
                bookingList.add(new AdminBookingItem(order, detail));
            }
        }
        model.addAttribute("bookingList", bookingList);
        model.addAttribute("search", search);
        return "admin/new_bookings";
    }

    @PostMapping("/bookings/cancel")
    public String cancelBooking(@RequestParam("booking_id") Integer id, HttpSession session) {
        if (session.getAttribute("adminLogin") == null) return "redirect:/admin";
        BookingOrder order = bookingOrderRepository.findById(id).orElse(null);
        if(order != null) {
            order.setBookingStatus("cancelled");
            order.setRefund(0);
            bookingOrderRepository.save(order);
        }
        return "redirect:/admin/new_bookings";
    }

    // ================= 5. NGƯỜI DÙNG (CÓ TÌM KIẾM, KHÓA, XÓA) =================
    @GetMapping("/users")
    public String adminUsers(@RequestParam(value = "search", required = false) String search, HttpSession session, Model model) {
        if (session.getAttribute("adminLogin") == null) return "redirect:/admin";
        List<UserCred> users = userCredRepository.findAll();
        // Lọc theo từ khóa tìm kiếm
        if (search != null && !search.trim().isEmpty()) {
            String s = search.toLowerCase();
            users.removeIf(u ->
                    (u.getName() == null || !u.getName().toLowerCase().contains(s)) &&
                            (u.getEmail() == null || !u.getEmail().toLowerCase().contains(s)) &&
                            (u.getPhonenum() == null || !u.getPhonenum().toLowerCase().contains(s))
            );
        }
        model.addAttribute("users", users);
        model.addAttribute("search", search);
        return "admin/users";
    }

    @PostMapping("/users/toggle")
    public String toggleUserStatus(@RequestParam("user_id") Integer id, @RequestParam("status") Integer status, HttpSession session) {
        if (session.getAttribute("adminLogin") == null) return "redirect:/admin";
        UserCred user = userCredRepository.findById(id).orElse(null);
        if(user != null) { user.setStatus(status); userCredRepository.save(user); }
        return "redirect:/admin/users";
    }

    @PostMapping("/users/delete")
    public String deleteUser(@RequestParam("user_id") Integer id, HttpSession session) {
        if (session.getAttribute("adminLogin") == null) return "redirect:/admin";
        userCredRepository.deleteById(id);
        return "redirect:/admin/users";
    }

    // ================= 6. TIN NHẮN (ĐỌC & XÓA) =================
    @GetMapping("/queries")
    public String adminQueries(HttpSession session, Model model) {
        if (session.getAttribute("adminLogin") == null) return "redirect:/admin";
        List<UserQuery> queries = userQueryRepository.findAll();
        model.addAttribute("queries", queries);
        return "admin/user_queries";
    }

    @PostMapping("/queries/mark")
    public String markQuery(@RequestParam("query_id") Integer id, HttpSession session) {
        if (session.getAttribute("adminLogin") == null) return "redirect:/admin";
        UserQuery q = userQueryRepository.findById(id).orElse(null);
        if(q != null) { q.setSeen(1); userQueryRepository.save(q); }
        return "redirect:/admin/queries";
    }

    @PostMapping("/queries/delete")
    public String deleteQuery(@RequestParam("query_id") Integer id, HttpSession session) {
        if (session.getAttribute("adminLogin") == null) return "redirect:/admin";
        userQueryRepository.deleteById(id);
        return "redirect:/admin/queries";
    }

    // ================= 7. CÀI ĐẶT =================
    @GetMapping("/settings")
    public String adminSettings(HttpSession session) {
        if (session.getAttribute("adminLogin") == null) return "redirect:/admin";
        return "admin/settings";
    }
}