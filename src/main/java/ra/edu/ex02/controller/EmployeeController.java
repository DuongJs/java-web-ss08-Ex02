package ra.edu.ex02.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;
import ra.edu.ex02.model.EmployeeDto;

@Controller
public class EmployeeController {

    @PostMapping("/employee/add")
    public String addEmployee(
            @Valid @ModelAttribute("employee") EmployeeDto employeeDto,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            return "employee-form";
        }

        return "redirect:/employees";
    }
}
