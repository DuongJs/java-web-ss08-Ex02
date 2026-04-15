package ra.edu.ex02.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EmployeeDto {

    @NotNull(message = "Bạn cần nhập tuổi cho nhân viên")
    @Min(value = 18, message = "Nhân viên phải đủ 18 tuổi trở lên")
    @Max(value = 60, message = "Tuổi nhân viên tối đa là 60")
    private Integer age;

    @NotBlank(message = "Vui lòng nhập email")
    @Email(message = "Email chưa đúng định dạng (ví dụ: hr@company.com)")
    private String email;

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}