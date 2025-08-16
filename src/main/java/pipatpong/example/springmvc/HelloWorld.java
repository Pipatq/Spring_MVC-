package pipatpong.example.springmvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Arrays;


@Controller
public class HelloWorld {
    @GetMapping("/{name}")
    public String hello(@PathVariable String name,  Model model) {
        model.addAttribute("name", name);
        return "hello";
    }
    @GetMapping("/")
    public String helloDefault(Model model) {
        model.addAttribute("name", "World");
        return "hello";
    }
}
