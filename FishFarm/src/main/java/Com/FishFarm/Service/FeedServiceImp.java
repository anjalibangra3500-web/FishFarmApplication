package Com.FishFarm.Service;

import Com.FishFarm.Entity.Feed;
import Com.FishFarm.Reposistory.FeedRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedServiceImp implements  FeedService{
    private final FeedRepository feedRepository;

    public FeedServiceImp(FeedRepository feedRepository){
        this.feedRepository = feedRepository;
    }
    @Override
    public Feed addFeed(Feed feed){
        return feedRepository.save(feed);
    }

    @Override
    public List<Feed> getAllFeed(){
        return feedRepository.findAll();

    }

    @Override
    public Feed getFeedById(Long id) {
        return feedRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("feed not foud with id "+ id));
    }
//sensitive zone i have to re check it
    @Override
    public Feed getFeedById(long id) {
        return null;
    }


    @Override
    public Feed updateFeed(Long id, Feed feed){
        Feed existingFeed = getFeedById(id);

        existingFeed.setFeedName(feed.getFeedName());
        existingFeed.setFeedType(feed.getFeedType());
        existingFeed.setQuantity(feed.getQuantity());
        existingFeed.setSupplierName(feed.getSupplierName());

        return feedRepository.save(existingFeed);

    }
    @Override
    public void deleteFeed(Long id){
        feedRepository.deleteById(id);
    }






}
