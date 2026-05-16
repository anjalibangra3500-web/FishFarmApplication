package Com.FishFarm.Reposistory;

import Com.FishFarm.Entity.Feed;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedRepository extends JpaRepository<Feed, Long> {
}
