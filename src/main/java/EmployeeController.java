import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @GetMapping
    public String getEmployees() {
        return "Employee List";
    }

    @PostMapping
    public String addEmployee() {
        return "Employee Added";
    }
}