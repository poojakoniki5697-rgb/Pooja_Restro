package main.java.food.food.controller;

import com.example.foodapp.model.Food;
import com.example.foodapp.repository.FoodRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class FoodController {

    private final FoodRepository repo;

    public FoodController(FoodRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String menu(Model model) {
        model.addAttribute("foods", repo.findAll());
        return "menu";
    }

    @PostMapping("/add")
    public String addFood(@RequestParam String name,
            @RequestParam int price) {
        repo.save(new Food(name, price));
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteFood(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/";
    }
}