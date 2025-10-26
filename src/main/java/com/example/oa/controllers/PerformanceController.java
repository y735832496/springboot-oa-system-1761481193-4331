import com.example.oa.models.Performance;
import com.example.oa.services.PerformanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * The PerformanceController class handles requests related to employee performance scoring.
 */
@Controller
@RequestMapping("/performance")
public class PerformanceController {

    private final PerformanceService performanceService;

    @Autowired
    public PerformanceController(PerformanceService performanceService) {
        this.performanceService = performanceService;
    }

    /**
     * Displays the performance scoring form.
     *
     * @param model the model object to add attributes to the view
     * @return the view name for the performance scoring form
     */
    @GetMapping("/score")
    public String showScoreForm(Model model) {
        model.addAttribute("performance", new Performance());
        return "performance-score";
    }

    /**
     * Handles the submission of the performance scoring form.
     *
     * @param performance the performance object bound to the form data
     * @param model       the model object to add attributes to the view
     * @return the view name for the performance scoring result
     */
    @PostMapping("/score")
    public String submitScore(@Valid @ModelAttribute("performance") Performance performance, Model model) {
        performanceService.savePerformance(performance);
        model.addAttribute("message", "Performance score submitted successfully!");
        return "performance-score";
    }

    /**
     * Retrieves the performance score for an employee.
     *
     * @param employeeId the ID of the employee
     * @param model      the model object to add attributes to the view
     * @return the view name for displaying the performance score
     */
    @GetMapping("/score/{employeeId}")
    public String getScore(@PathVariable("employeeId") Long employeeId, Model model) {
        Performance performance = performanceService.getPerformanceByEmployeeId(employeeId);
        model.addAttribute("performance", performance);
        return "performance-view";
    }
}
```

在这个代码示例中，`PerformanceController` 是一个 Spring MVC 控制器，它处理与员工绩效考核打分相关的请求。控制器使用 `PerformanceService` 服务层来处理业务逻辑。代码包含了以下方法：

- `showScoreForm`：显示绩效打分表单的 GET 请求处理方法。
- `submitScore`：处理绩效打分表单提交的 POST 请求处理方法。
- `getScore`：根据员工 ID 获取绩效分数的 GET 请求处理方法。

注意，这段代码没有包含异常处理、日志记录和安全性控制，这些通常在实际应用中是必需的。此外，`performance-score` 和 `performance-view` 是假设的 Thymeleaf 模板文件名，它们应该与你的实际视图文件相匹配。同样，`PerformanceService` 和 `Performance` 类需要你根据你的项目结构进行相应的实现和配置。