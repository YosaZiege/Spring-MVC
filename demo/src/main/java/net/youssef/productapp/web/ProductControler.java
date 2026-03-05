package net.youssef.productapp.web;

import net.youssef.productapp.entities.Product;
import net.youssef.productapp.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
    @GetMapping("/delete")
    public String delete(@RequestParam(name= "id") Long id){
        productRepository.deleteById(id);
        return "redirect:/index";
    }
}
