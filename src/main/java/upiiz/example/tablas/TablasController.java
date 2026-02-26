package upiiz.example.tablas;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TablasController {

    @GetMapping("/")
    public String inicio() {
        return "tablas";
    }
}