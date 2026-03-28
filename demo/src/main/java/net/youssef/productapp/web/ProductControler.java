package net.youssef.productapp.web;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import net.youssef.productapp.entities.Product;
import net.youssef.productapp.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ProductControler {
    @Autowired // Injection des depandances avec constructor est mieux
    private ProductRepository productRepository;
    @GetMapping("/index")
    public String index(Model model){
        List<Product> products = productRepository.findAll();
        model.addAttribute("productsList", products);
        return "products";
    }
    @PostMapping("/delete")
    public String delete(@RequestParam(name= "id") Long id){
        productRepository.deleteById(id);
        return "redirect:/index";
    }
    @GetMapping("/")
    public  String home(){
        return "redirect:/index";
    }
    @GetMapping("/newProduct")
    public  String newProduct(Model model){
        model.addAttribute("product" , new Product());
        return "newproduct";
    }
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("product") Product product , BindingResult result) {
        if (result.hasErrors()) return "newproduct";
        productRepository.save(product);
        return "redirect:/index";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable long id, Model model){
        model.addAttribute("product", productRepository.findById(id).orElseThrow());
        return "newproduct";
    }
    @PostMapping("/update")
    public String update(@Valid @ModelAttribute("product") Product product, BindingResult result) {
        if (result.hasErrors()) return "newproduct";
        productRepository.save(product);
        return "redirect:/index";
    }
    @GetMapping("/notAuthorized")
    public String notAuthorized(){
        return "notAuthorized";
    }
    @GetMapping("/login")
    public String login(){
        return "login";
    }
    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "login"; 
    }
}
