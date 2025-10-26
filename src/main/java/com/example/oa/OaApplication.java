import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

/**
 * This is the main application class for the Spring Boot OA System.
 * It initializes the Spring Boot application with necessary dependencies and configurations.
 */
@SpringBootApplication
@EnableWebMvc
@EntityScan(basePackages = {"com.example.oa.model"})
@EnableJpaRepositories(basePackages = {"com.example.oa.repository"})
public class OaApplication {

    /**
     * The main method to start the application.
     * @param args Command line arguments.
     */
    public static void main(String[] args) {
        SpringApplication.run(OaApplication.class, args);
    }

    /**
     * Bean configuration for Thymeleaf template engine.
     * @return ViewResolver for Thymeleaf.
     */
    /*@Bean
    public ViewResolver thymeleafViewResolver() {
        ThymeleafViewResolver resolver = new ThymeleafViewResolver();
        resolver.setTemplateEngine(templateEngine());
        return resolver;
    }

    @Bean
    public TemplateEngine templateEngine() {
        SpringTemplateEngine engine = new SpringTemplateEngine();
        engine.setTemplateResolver(templateResolver());
        return engine;
    }

    @Bean
    public ITemplateResolver templateResolver() {
        ClassLoaderTemplateResolver resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("classpath:/templates/");
        resolver.setSuffix(".html");
        resolver.setTemplateMode(TemplateMode.HTML);
        return resolver;
    }*/

    // Uncomment the above code blocks if you are using Thymeleaf for server-side rendering.
}
```

This code initializes a Spring Boot application with the necessary annotations and configurations to integrate Spring MVC, Spring Data JPA, and Thymeleaf. The `@SpringBootApplication` annotation combines `@Configuration`, `@EnableAutoConfiguration`, and `@ComponentScan`. The `@EnableWebMvc` annotation is used to enable Spring MVC, `@EntityScan` to scan for JPA entities, and `@EnableJpaRepositories` to enable JPA repositories.

The commented code related to Thymeleaf can be uncommented if you are using Thymeleaf as your server-side template engine. This code sets up the necessary beans for Thymeleaf template resolution.

Remember to add the required dependencies in your `pom.xml` or `build.gradle` file, such as Spring Boot Starter Web, Spring Boot Starter Data JPA, Thymeleaf, Spring Boot Starter Security, MySQL driver, and Bootstrap for front-end styling.