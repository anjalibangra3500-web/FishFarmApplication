package Com.FishFarm.Service;

import Com.FishFarm.Entity.Fish;
import Com.FishFarm.Reposistory.FishRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class FishServiceImp implements FishService {
    private final FishRepository fishRepository;

    public FishServiceImp(FishRepository fishRepository){
        this.fishRepository = fishRepository;
    }

    @Override
    public Fish addFish(Fish fish) {
        return fishRepository.save(fish);
    }

    @Override
    public List<Fish> getAllFish() {
        return fishRepository.findAll();
    }

    @Override
    public Fish getFishById(Long id) {
        List<Fish> fishes = (List<Fish>) fishRepository.findAllById(List.of(id));

        if (fishes.isEmpty()) {
            throw new RuntimeException("Fish not found with id: " + id);
        }

        return fishes.get(0);
    }

    @Override
    public Fish updateFish(Long id, Fish fish) {
        Fish existingFish = getFishById(id);

        existingFish.setName(fish.getName());
        existingFish.setAgeInDays(fish.getAgeInDays());
        existingFish.setQuantity(fish.getQuantity());
        existingFish.setReadyForSale(fish.getReadyForSale());
        existingFish.setPrice(fish.getPrice());
        existingFish.setSizeCategory(fish.getSizeCategory());
        return fishRepository.save(existingFish);
    }

    @Override
    public void deleteFish(Long id) {
        fishRepository.deleteById(id);

    }
}
