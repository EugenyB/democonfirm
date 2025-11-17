package ua.edu.nuos.democonfirm.controller;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import ua.edu.nuos.democonfirm.service.CityService;

@Controller
@RequestMapping("/")
@AllArgsConstructor
public class MainController {

    private CityService cityService;

    @GetMapping("/cities")
    public String cities(Model model){
        model.addAttribute("cities", cityService.getCities());
        return "cities";
    }

    @GetMapping("/cities/delete/{id}")
    public String deleteCity(@PathVariable Integer id){
        cityService.deleteCity(id);
        return "redirect:/cities";
    }
}
