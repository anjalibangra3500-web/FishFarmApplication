package Com.FishFarm.Service;

import Com.FishFarm.Entity.Fish;

import java.util.List;

public interface FishService {
    Fish addFish(Fish fish);
    List<Fish> getAllFish();
    Fish getFishById(Long id);
    Fish updateFish(Long id,Fish fish);
    void deleteFish(Long id);

}
