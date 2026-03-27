package collegweb.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/programs")
    public String programs() {
        return "programs";
    }
    @GetMapping("/faculty")
    public String faculty() {
        return "faculty";
    }

    @GetMapping("/admissions")
    public String admissions() {
        return "admissions";
    }
    @GetMapping("/campus")
    public String campus() {
        return "campus";
    }
    @GetMapping("/placements")
    public String placements() {
        return "placements";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/portal")
    public String portal() {
        return "portal";
    }
}