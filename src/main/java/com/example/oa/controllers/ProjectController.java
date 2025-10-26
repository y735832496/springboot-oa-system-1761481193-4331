import com.example.oa.models.Project;
import com.example.oa.services.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * The ProjectController class is responsible for handling requests related to project management.
 * It provides CRUD operations for projects and interacts with the ProjectService class.
 */
@Controller
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService projectService;

    @Autowired
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    /**
     * Display a list of all projects.
     *
     * @param model The model object to add attributes to the view.
     * @return The name of the view to render.
     */
    @GetMapping
    public String listProjects(Model model) {
        List<Project> projects = projectService.findAll();
        model.addAttribute("projects", projects);
        return "project/list";
    }

    /**
     * Display the form for creating a new project.
     *
     * @param model The model object to add attributes to the view.
     * @return The name of the view to render.
     */
    @GetMapping("/new")
    public String createProjectForm(Model model) {
        Project project = new Project();
        model.addAttribute("project", project);
        return "project/create";
    }

    /**
     * Save a new project or update an existing one.
     *
     * @param project The project object to be saved or updated.
     * @return The redirect URL to the project list page.
     */
    @PostMapping("/save")
    public String saveProject(Project project) {
        projectService.save(project);
        return "redirect:/projects";
    }

    /**
     * Display the form for editing an existing project.
     *
     * @param id The ID of the project to be edited.
     * @param model The model object to add attributes to the view.
     * @return The name of the view to render.
     */
    @GetMapping("/edit/{id}")
    public String editProjectForm(@PathVariable Long id, Model model) {
        Project project = projectService.findById(id);
        model.addAttribute("project", project);
        return "project/edit";
    }

    /**
     * Delete a project by its ID.
     *
     * @param id The ID of the project to be deleted.
     * @return The redirect URL to the project list page.
     */
    @GetMapping("/delete/{id}")
    public String deleteProject(@PathVariable Long id) {
        projectService.deleteById(id);
        return "redirect:/projects";
    }
}
```

这个代码是一个Spring Boot的Controller，用于处理项目管理相关的请求。它使用Spring MVC来处理HTTP请求，并通过Spring Data JPA与数据库进行交互。它还包含了基本的CRUD操作，并且使用了Thymeleaf模板引擎来渲染视图。注意，这段代码只是Controller部分，实际的项目管理系统的实现还需要Service层、Repository层以及视图模板（HTML）和静态资源的支持。此外，Spring Security用于处理安全性，但在这个例子中没有直接体现。