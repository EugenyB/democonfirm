package ua.edu.nuos.democonfirm.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ua.edu.nuos.democonfirm.entity.City;
import ua.edu.nuos.democonfirm.repository.CityRepository;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CityService {
    private final CityRepository cityRepository;

    public List<City> getCities(){
        return cityRepository.findAll();
    }

    public Optional<City> getCityById(Integer id){
        return cityRepository.findById(id);
    }

    public City saveCity(String name, Integer zipCode) {
        City city = new City();
        city.setName(name);
        city.setZipCode(zipCode);
        return cityRepository.save(city);
    }

    public void deleteCity(Integer id){
        cityRepository.deleteById(id);
    }
}
