import com.example.oa.models.Leave;
import com.example.oa.models.User;
import com.example.oa.services.LeaveService;
import com.example.oa.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.validation.Valid;
import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/leave")
public class LeaveController {

    private final LeaveService leaveService;
    private final UserService userService;

    @Autowired
    public LeaveController(LeaveService leaveService, UserService userService) {
        this.leaveService = leaveService;
        this.userService = userService;
    }

    // 申请请假页面
    @GetMapping("/apply")
    public String applyLeave(Model model) {
        model.addAttribute("leave", new Leave());
        return "leave/apply";
    }

    // 提交请假申请
    @PostMapping("/apply")
    public String submitLeaveApplication(@Valid @ModelAttribute("leave") Leave leave, BindingResult result, Principal principal) {
        if (result.hasErrors()) {
            return "leave/apply";
        }

        User user = userService.findByUsername(principal.getName());
        leave.setUser(user);
        leaveService.save(leave);

        return "redirect:/leave/success";
    }

    // 申请成功页面
    @GetMapping("/success")
    public String leaveApplySuccess() {
        return "leave/success";
    }

    // 审批请假页面
    @GetMapping("/approve")
    public String approveLeave(Model model) {
        List<Leave> pendingLeaves = leaveService.findAllByStatus("PENDING");
        model.addAttribute("pendingLeaves", pendingLeaves);
        return "leave/approve";
    }

    // 审批请假请求
    @PostMapping("/approve")
    public String processLeave(@ModelAttribute("leaveId") Long leaveId, @ModelAttribute("status") String status) {
        leaveService.updateLeaveStatus(leaveId, status);
        return "redirect:/leave/approve";
    }

    // 请假历史记录页面
    @GetMapping("/history")
    public String leaveHistory(Principal principal, Model model) {
        User user = userService.findByUsername(principal.getName());
        List<Leave> leaves = leaveService.findAllByUser(user);
        model.addAttribute("leaves", leaves);
        return "leave/history";
    }
}
```

这段代码是一个Spring Boot应用中的`LeaveController`类，它包含了请假申请和审批的接口。这个控制器依赖于`LeaveService`和`UserService`来处理业务逻辑。代码中使用了Spring MVC的`@Controller`和`@RequestMapping`注解来定义控制器和路由。使用了`@GetMapping`和`@PostMapping`来处理GET和POST请求。`@Valid`注解用于校验`Leave`对象，并通过`BindingResult`来处理校验结果。

在`applyLeave`方法中，创建了一个新的`Leave`对象并添加到模型中，用于渲染到请假申请页面。`submitLeaveApplication`方法处理请假申请的提交，并将申请保存到数据库中。`approveLeave`和`processLeave`方法分别用于显示待审批的请假请求和处理审批操作。最后，`leaveHistory`方法用于显示当前用户的请假历史记录。

注意，这段代码只是一个控制器示例，实际应用中还需要相应的服务层（`LeaveService`和`UserService`）、数据模型（`Leave`和`User`）、数据访问层（如JPA仓库）以及视图模板（Thymeleaf）和静态资源（Bootstrap）的支持。此外，Spring Security用于处理身份验证和授权。