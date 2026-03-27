package ma.fstg.security.spring_security_demo.web;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController { // pour que spring puisse détecter ce composant et l'injecter dans les autres composants

    @GetMapping("/login")
    public String loginPage(){
        return "/login"; // retourne le nom de la page de login (login.html)
    }

    @GetMapping("/")
    public String home(){
        return "Welcome to the home page!";
    }

    @GetMapping("/user/dashboard")
    public String userDashboard(){
        return "Espace utilisateur - accès réservé aux utilisateurs avec le rôle USER ou ADMIN";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(){
        return "Espace administrateur - accès réservé aux utilisateurs avec le rôle ADMIN";
    }

}
