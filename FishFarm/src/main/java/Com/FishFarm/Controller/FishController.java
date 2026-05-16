package Com.FishFarm.Controller;

import Com.FishFarm.Entity.Fish;
import Com.FishFarm.Service.FishService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fish")
public class FishController {
    private FishService fishService;

    public FishController(FishService fishService){
        this.fishService= fishService;
    }
    @PostMapping
    public Fish addFish(@RequestBody Fish fish){
        return fishService.addFish(fish);
    }

    @GetMapping
    public List<Fish> getAllFish(){
        return fishService.getAllFish();
    }

    @GetMapping("/{id}")
    public Fish getFishById(@PathVariable Long id){
        return fishService.getFishById(id);
    }

    @PutMapping("/{id}")
    public Fish updateFish(@PathVariable Long id, @RequestBody Fish fish){
        return fishService.updateFish(id,fish);
    }
    @DeleteMapping("/{id}")
     public String deleteFish(@PathVariable Long id){
        fishService.deleteFish(id);
        return "fish deleted Successfully";
    }

}
