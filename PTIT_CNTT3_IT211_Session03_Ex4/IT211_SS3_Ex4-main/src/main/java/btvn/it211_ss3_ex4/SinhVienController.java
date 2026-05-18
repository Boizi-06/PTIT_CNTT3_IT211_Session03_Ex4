package btvn.it211_ss3_ex4;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Arrays;
import java.util.List;

@RestController
public class SinhVienController {

    // Khai báo endpoint /sinhvien, hỗ trợ trả về cả JSON và XML
    @GetMapping(value = "/sinhvien", produces = {"application/json", "application/xml"})
    public List<SinhVien> getDanhSachSinhVien() {
        // Tạo danh sách dữ liệu mẫu cứng (ít nhất 3 sinh viên theo yêu cầu)
        List<SinhVien> danhSach = Arrays.asList(
                new SinhVien("SV001", "Nguyen Van A", 8.5),
                new SinhVien("SV002", "Tran Thi B", 7.2),
                new SinhVien("SV003", "Le Van C", 9.0)
        );
        return danhSach;
    }
}