package com.VietChill.controller;

import com.VietChill.entity.TourImage;
import com.VietChill.repository.TourImageRepository;
import com.VietChill.repository.TourRepository;
import com.VietChill.entity.Tour;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private TourRepository tourRepository;

    @Autowired
    private com.VietChill.repository.BookingOrderRepository bookingOrderRepository;

    @Autowired
    private com.VietChill.repository.BookingDetailRepository bookingDetailRepository;

    @Autowired
    private com.VietChill.repository.UserCredRepository userCredRepository;

    @Autowired
    private com.VietChill.repository.UserQueryRepository userQueryRepository;

    @Autowired
    private com.VietChill.repository.TourImageRepository tourImageRepository;

    // CÁC TRANG CƠ BẢN
    // ==========================================

    @GetMapping("/")
    public String index(Model model) {
        // 1. Lấy toàn bộ danh sách tour đang hoạt động
        List<Tour> allTours = tourRepository.findByStatusAndRemovedOrderByIdDesc(1, 0);

        // 2. TẠO DANH SÁCH MỚI VÀ CHỈ CẮT LẤY TỐI ĐA 3 TOUR
        List<Tour> top3Tours = new java.util.ArrayList<>();
        for (int i = 0; i < Math.min(3, allTours.size()); i++) {
            top3Tours.add(allTours.get(i));
        }

        // 3. Duyệt qua 3 tour này để lấy ảnh Thumbnail
        for (Tour tour : top3Tours) {
            List<TourImage> images = tourImageRepository.findByTourId(tour.getId());

            if (images != null && !images.isEmpty()) {
                tour.setThumbnail(images.get(0).getImage());
            } else {
                tour.setThumbnail("default.png");
            }
        }

        // 4. Gửi danh sách 3 tour ra ngoài giao diện (Biến "tours" khớp với file index.html)
        model.addAttribute("tours", top3Tours);

        return "index";
    }

    @GetMapping("/about")
    public String about() { return "about"; }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }
    // Xử lý gửi tin nhắn liên hệ (Hứng dữ liệu POST)
    @PostMapping("/contact")
    public String submitContact(@RequestParam("name") String name,
                                @RequestParam("email") String email,
                                @RequestParam("subject") String subject,
                                @RequestParam("message") String message) {

        com.VietChill.entity.UserQuery query = new com.VietChill.entity.UserQuery();
        query.setName(name);
        query.setEmail(email);
        query.setSubject(subject);
        query.setMessage(message);
        query.setDatentime(java.time.LocalDate.now().toString()); // Lấy ngày hiện tại

        userQueryRepository.save(query);
        return "redirect:/contact?success=true";
    }

    @GetMapping("/kham-pha")
    public String khampha() { return "KhamPha"; }

// ==========================================
    // KHU VỰC KHÁM PHÁ (Giả lập dữ liệu bài viết)
    // ==========================================

    // Tạo một cái khuôn nhỏ để chứa thông tin bài viết
    public static class KhamPhaArticle {
        public String title;
        public String banner;
        public String content1;
        public String image1;
        public String heading2;
        public String content2;
        public String image2;

        public KhamPhaArticle(String title, String banner, String content1, String image1, String heading2, String content2, String image2) {
            this.title = title; this.banner = banner; this.content1 = content1; this.image1 = image1;
            this.heading2 = heading2; this.content2 = content2; this.image2 = image2;
        }
    }

    @GetMapping("/khampha_details")
    public String khamphaDetails(@RequestParam(name = "id", defaultValue = "1") Integer id, Model model) {
        java.util.Map<Integer, KhamPhaArticle> dbGiaLap = new java.util.HashMap<>();

        dbGiaLap.put(1, new KhamPhaArticle("Cao Lầu - Mỹ vị phố cổ Hội An", "/images/khampha/caolaubanner.jpg", "Cao lầu là tên gọi của một món mì phổ biến và được xem là đặc sản của thành phố Hội An...", "/images/khampha/caolau.jpg", "2. Nguồn gốc của cao lầu", "Theo ghi chép lịch sử, cao lầu đã xuất hiện từ thế kỷ XVII...", "/images/khampha/caolau1.jpg"));
        dbGiaLap.put(2, new KhamPhaArticle("Phố Cổ Hội An - Vẻ Đẹp Trầm Mặc", "/images/khampha/phoco.webp", "Phố cổ Hội An là một đô thị cổ nằm ở hạ lưu sông Thu Bồn...", "/images/khampha/hoian.jpg", "Kiến trúc độc đáo", "Phố cổ Hội An vẫn gìn giữ được gần như nguyên vẹn hơn một nghìn di tích...", "/images/khampha/hoian1.jpg"));
        dbGiaLap.put(3, new KhamPhaArticle("Mì Quảng - Hương vị đặc trưng xứ Quảng", "/images/khampha/miquang1.png", "Mì Quảng không giống phở, cũng chẳng giống bún. Sợi mì dẹt, to và dày...", "/images/khampha/miquang2.webp", "Cách thưởng thức", "Ăn Mì Quảng phải có rau sống, bánh tráng nướng giòn rụm và ớt xanh...", "/images/khampha/miquang1.png"));
        dbGiaLap.put(4, new KhamPhaArticle("Lễ hội đèn lồng Hội An lung linh", "/images/khampha/denlong.png", "Vào ngày 14 âm lịch hàng tháng, phố cổ Hội An lại tắt điện và thắp sáng đèn lồng...", "/images/khampha/denlong.png", "Hoạt động thú vị", "Du khách có thể thả đèn hoa đăng trên sông Hoài và cầu nguyện bình an...", "/images/khampha/phoco.webp"));

        // 👉 ĐÃ TÁCH RIÊNG 3 BÀI LÀNG NGHỀ Ở ĐÂY:
        dbGiaLap.put(5, new KhamPhaArticle("Làng rau Trà Quế", "/images/khampha/langtra.webp", "Làng rau Trà Quế nổi tiếng với các loại rau thơm được trồng bằng phương pháp hữu cơ truyền thống...", "/images/khampha/langtra.webp", "Khám phá Làng rau", "Du khách sẽ được hóa thân thành nông dân thực thụ, tự tay trồng và thu hoạch rau...", "/images/khampha/langtra.webp"));
        dbGiaLap.put(6, new KhamPhaArticle("Làng gốm Thanh Hà", "/images/khampha/langgom.jpg", "Nằm bên dòng sông Thu Bồn, làng gốm Thanh Hà có tuổi đời hơn 500 năm...", "/images/khampha/langgom.jpg", "Trải nghiệm làm gốm", "Bạn có thể tự tay chuốt những món đồ gốm xinh xắn để làm kỷ niệm...", "/images/khampha/langgom.jpg"));
        dbGiaLap.put(7, new KhamPhaArticle("Làng mộc Kim Bồng", "/images/khampha/langmoc.jpg", "Làng mộc Kim Bồng nức tiếng với nghệ thuật điêu khắc gỗ tinh xảo...", "/images/khampha/langmoc.jpg", "Nghệ thuật chạm khắc", "Từng nét chạm trổ đều thể hiện cái hồn của người nghệ nhân xứ Quảng...", "/images/khampha/langmoc.jpg"));

        KhamPhaArticle article = dbGiaLap.getOrDefault(id, dbGiaLap.get(1));

        model.addAttribute("article", article);
        model.addAttribute("id", id);
        return "khampha_details";
    }

    // ==========================================
    // QUẢN LÝ TOUR
    // ==========================================

    // Mở trang Danh sách Tour của Khách hàng
    @GetMapping("/tours")
    public String showToursPage(@RequestParam(value = "keyword", required = false) String keyword,
                                org.springframework.ui.Model model) {

        java.util.List<com.VietChill.entity.Tour> tourList;

        // 1. Kiểm tra xem khách có gõ từ khóa tìm kiếm không?
        if (keyword != null && !keyword.trim().isEmpty()) {
            tourList = tourRepository.searchActiveTours(keyword); // Có gõ thì Lọc
        } else {
            tourList = tourRepository.findByStatusAndRemovedOrderByIdDesc(1, 0); // Không gõ thì Lấy tất cả
        }

        // 2. Vòng lặp: Chui vào kho Ảnh để lấy Ảnh Bìa cho từng Tour
        for (com.VietChill.entity.Tour tour : tourList) {
            com.VietChill.entity.TourImage coverImage = tourImageRepository.findByTourIdAndThumb(tour.getId(), 1);

            if (coverImage != null) {
                tour.setThumbnail(coverImage.getImage()); // Gắn tên ảnh bìa vào Tour
            } else {
                tour.setThumbnail("default.png"); // Tour chưa có ảnh thì để mặc định
            }
        }

        // 3. Đẩy dữ liệu ra cho file HTML (tours.html) vẽ lên màn hình
        model.addAttribute("tourList", tourList);

        return "tours";
    }

    @GetMapping("/tour_details")
    public String tourDetails(@RequestParam("id") int id, Model model) {
        Tour tour = tourRepository.findById(id).orElse(null);

        if (tour != null) {
            List<TourImage> images = tourImageRepository.findByTourId(tour.getId());
            if (images != null && !images.isEmpty()) {
                tour.setThumbnail(images.get(0).getImage());
            } else {
                tour.setThumbnail("default.png");
            }
            model.addAttribute("tour", tour);
        }

        return "tour_details";
    }

    // ==========================================
    // QUẢN LÝ ĐẶT TOUR & LỊCH SỬ
    // ==========================================

    @GetMapping("/confirm_booking")
    public String confirmBooking(@RequestParam("id") int id, Model model, HttpSession session) {

        // ... (Các đoạn code kiểm tra đăng nhập của bạn có thể nằm ở đây) ...

        Tour tour = tourRepository.findById(id).orElse(null);

        if (tour != null) {
            // ======== THÊM ĐOẠN CODE NÀY ĐỂ LẤY ẢNH ========
            List<TourImage> images = tourImageRepository.findByTourId(tour.getId());
            if (images != null && !images.isEmpty()) {
                tour.setThumbnail(images.get(0).getImage());
            } else {
                tour.setThumbnail("default.png");
            }
            // ===============================================

            model.addAttribute("tour", tour);
        }

        return "confirm_booking";
    }

    @PostMapping("/pay_now")
    public String payNow(@RequestParam("tour_id") Integer tourId,
                         @RequestParam("user_name") String userName,
                         @RequestParam("phonenum") String phonenum,
                         @RequestParam("address") String address,
                         @RequestParam("start_date") String startDate,
                         @RequestParam("num_people") Integer numPeople,
                         HttpSession session) {

        Integer userId = (Integer) session.getAttribute("uId");
        if (userId == null) return "redirect:/";

        Tour tour = tourRepository.findById(tourId).orElse(null);
        if (tour == null) return "redirect:/tours";

        // TẠO HÓA ĐƠN CHÍNH
        com.VietChill.entity.BookingOrder order = new com.VietChill.entity.BookingOrder();
        order.setUserId(userId); // Dùng ID thật của khách
        order.setTourId(tourId);
        order.setStartDate(startDate);
        order.setOrderId("ORD_" + userId + "_" + (int)(Math.random() * 1000000));
        order.setBookingStatus("pending");

        order.setTransStatus("pending");

        bookingOrderRepository.save(order);

        // TẠO CHI TIẾT HÓA ĐƠN
        com.VietChill.entity.BookingDetail detail = new com.VietChill.entity.BookingDetail();
        detail.setBookingId(order.getBookingId());
        detail.setTourName(tour.getName());
        detail.setPrice(tour.getPrice());
        detail.setNumPeople(numPeople);
        detail.setTotalPay(tour.getPrice() * numPeople);
        detail.setUserName(userName);
        detail.setPhonenum(phonenum);
        detail.setAddress(address);

        bookingDetailRepository.save(detail);

        return "redirect:/payment?booking_id=" + order.getBookingId();
    }

    @GetMapping("/payment")
    public String payment(@RequestParam("booking_id") Integer bookingId, Model model) {
        com.VietChill.entity.BookingOrder order = bookingOrderRepository.findById(bookingId).orElse(null);

        if(order != null) {
            com.VietChill.entity.BookingDetail detail = bookingDetailRepository.findByBookingId(bookingId);
            order.setBookingStatus("booked");
            order.setTransId("TXN_" + (int)(Math.random() * 100000000));
            order.setTransAmt(detail.getTotalPay());
            order.setTransStatus("success");
            bookingOrderRepository.save(order);
            model.addAttribute("order", order);
        }
        return "payment";
    }

    public static class BookingItem {
        public com.VietChill.entity.BookingOrder order;
        public com.VietChill.entity.BookingDetail detail;
        public BookingItem(com.VietChill.entity.BookingOrder order, com.VietChill.entity.BookingDetail detail) {
            this.order = order;
            this.detail = detail;
        }
    }

    @GetMapping("/bookings")
    public String bookings(HttpSession session, Model model) {
        Integer userId = (Integer) session.getAttribute("uId");
        if (userId == null) return "redirect:/"; // Yêu cầu đăng nhập

        List<com.VietChill.entity.BookingOrder> orders = bookingOrderRepository.findByUserIdOrderByBookingIdDesc(userId);
        List<BookingItem> bookingList = new java.util.ArrayList<>();

        for (com.VietChill.entity.BookingOrder order : orders) {
            com.VietChill.entity.BookingDetail detail = bookingDetailRepository.findByBookingId(order.getBookingId());
            if (detail != null) {
                bookingList.add(new BookingItem(order, detail));
            }
        }

        model.addAttribute("bookingList", bookingList);
        return "bookings";
    }

    // ==========================================
    // TÀI KHOẢN (ĐĂNG NHẬP / ĐĂNG KÝ / PROFILE)
    // ==========================================

    @PostMapping("/login")
    public String login(@RequestParam("email_mob") String emailMob,
                        @RequestParam("pass") String pass,
                        HttpSession session) {
        com.VietChill.entity.UserCred user = userCredRepository.findByEmailOrPhonenum(emailMob, emailMob);
        if (user != null && user.getPass().equals(pass)) {
            session.setAttribute("login", true);
            session.setAttribute("uId", user.getId());
            session.setAttribute("uName", user.getName());
            session.setAttribute("uPic", user.getProfile());
            return "redirect:/";
        }
        return "redirect:/?error=login_failed";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    @PostMapping("/register")
    public String register(@RequestParam("name") String name,
                           @RequestParam("email") String email,
                           @RequestParam("phonenum") String phonenum,
                           @RequestParam("address") String address,
                           @RequestParam("pincode") String pincode,
                           @RequestParam("dob") String dob,
                           @RequestParam("pass") String pass,
                           @RequestParam("cpass") String cpass) {

        // 1. Lỗi sai mật khẩu -> Đá về trang chủ kèm biến url
        if (!pass.equals(cpass)) {
            return "redirect:/?error=pass_mismatch";
        }

        // 2. Lỗi trùng email -> Đá về trang chủ kèm biến url
        if (userCredRepository.existsByEmail(email)) {
            return "redirect:/?error=email_exists";
        }

        // 3. Đăng ký thành công
        com.VietChill.entity.UserCred newUser = new com.VietChill.entity.UserCred();
        newUser.setName(name);
        newUser.setEmail(email);
        newUser.setPhonenum(phonenum);
        newUser.setAddress(address);
        newUser.setPincode(pincode);
        newUser.setDob(dob);
        newUser.setPass(pass);

        java.time.format.DateTimeFormatter dtf = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        newUser.setDatentime(dtf.format(java.time.LocalDateTime.now()));

        userCredRepository.save(newUser);

        return "redirect:/?success=register_ok";
    }

    // Hiển thị Hồ sơ cá nhân
    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        Integer userId = (Integer) session.getAttribute("uId");
        if (userId == null) return "redirect:/";

        com.VietChill.entity.UserCred user = userCredRepository.findById(userId).orElse(null);
        model.addAttribute("user", user);
        return "profile";
    }

    // Cập nhật thôngত্তি Hồ sơ
    @PostMapping("/profile/update")
    public String profileUpdate(@RequestParam("name") String name,
                                @RequestParam("phonenum") String phonenum,
                                @RequestParam("dob") String dob,
                                @RequestParam("pincode") String pincode,
                                @RequestParam("address") String address,
                                HttpSession session) {
        Integer userId = (Integer) session.getAttribute("uId");
        if (userId == null) return "redirect:/";

        com.VietChill.entity.UserCred user = userCredRepository.findById(userId).orElse(null);
        if(user != null) {
            user.setName(name);
            user.setPhonenum(phonenum);
            user.setDob(dob);
            user.setPincode(pincode);
            user.setAddress(address);
            userCredRepository.save(user); // Lưu vào CSDL
            session.setAttribute("uName", name); // Cập nhật lại tên trên góc phải màn hình
        }
        return "redirect:/profile?success=update_ok";
    }

    // Cập nhật mật khẩu mới
    @PostMapping("/profile/password")
    public String profilePassword(@RequestParam("new_pass") String newPass,
                                  @RequestParam("confirm_pass") String confirmPass,
                                  HttpSession session) {
        Integer userId = (Integer) session.getAttribute("uId");
        if (userId == null) return "redirect:/";

        if(!newPass.equals(confirmPass)) return "redirect:/profile?error=pass_mismatch";

        com.VietChill.entity.UserCred user = userCredRepository.findById(userId).orElse(null);
        if(user != null) {
            user.setPass(newPass);
            userCredRepository.save(user); // Đổi pass
        }
        return "redirect:/profile?success=pass_ok";
    }

    @PostMapping("/cancel_booking")
    public String cancelBooking(@RequestParam("booking_id") Integer bookingId, HttpSession session) {
        Integer userId = (Integer) session.getAttribute("uId");
        if (userId == null) return "redirect:/";

        com.VietChill.entity.BookingOrder order = bookingOrderRepository.findById(bookingId).orElse(null);

        // Đảm bảo đơn này đúng là của người đang đăng nhập
        if (order != null && order.getUserId().equals(userId)) {
            order.setBookingStatus("cancelled");
            bookingOrderRepository.save(order);
        }
        return "redirect:/bookings?cancel_success=true";
    }

    // Cập nhật Ảnh đại diện
    @PostMapping("/profile/avatar")
    public String profileAvatar(@RequestParam("profile_img") MultipartFile file, HttpSession session) {
        Integer userId = (Integer) session.getAttribute("uId");
        if (userId == null) return "redirect:/";

        if (!file.isEmpty()) {
            try {
                // Tạo tên file mới để tránh trùng lặp
                String fileName = file.getOriginalFilename();
                String ext = fileName.substring(fileName.lastIndexOf("."));
                String newFileName = "USER_" + userId + "_" + System.currentTimeMillis() + ext;

                // 1. Lưu vào thư mục đang chạy (TARGET) để hiển thị LÊN WEB NGAY LẬP TỨC
                String targetDir = "target/classes/static/images/users/";
                Path targetPath = Paths.get(targetDir);
                if (!Files.exists(targetPath)) {
                    Files.createDirectories(targetPath);
                }
                Files.copy(file.getInputStream(), targetPath.resolve(newFileName), StandardCopyOption.REPLACE_EXISTING);

                // 2. Lưu dự phòng vào thư mục gốc (SRC) để không bị mất ảnh khi tắt ứng dụng
                String srcDir = "src/main/resources/static/images/users/";
                Path srcPath = Paths.get(srcDir);
                if (!Files.exists(srcPath)) {
                    Files.createDirectories(srcPath);
                }
                Files.copy(file.getInputStream(), srcPath.resolve(newFileName), StandardCopyOption.REPLACE_EXISTING);

                // Cập nhật tên ảnh mới vào Database
                com.VietChill.entity.UserCred user = userCredRepository.findById(userId).orElse(null);
                if (user != null) {
                    user.setProfile(newFileName);
                    userCredRepository.save(user);
                    // Cập nhật lại ảnh trên góc phải Header
                    session.setAttribute("uPic", newFileName);
                }
            } catch (Exception e) {
                e.printStackTrace();
                return "redirect:/profile?error=upload_failed";
            }
        }
        return "redirect:/profile?success=avatar_ok";
    }

}