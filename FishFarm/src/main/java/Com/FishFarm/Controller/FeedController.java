package Com.FishFarm.Controller;

import Com.FishFarm.Entity.Feed;
import Com.FishFarm.Service.FeedService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feed")
public class FeedController {
    private final FeedService feedService;

    public FeedController(FeedService feedService){
        this.feedService = feedService;
    }

    @PostMapping
    public Feed addFeed(@RequestBody Feed feed){
        return feedService.addFeed(feed);
    }
    @GetMapping
    public List<Feed> getAllFeed(){
        return feedService.getAllFeed();
    }
    @PutMapping("/{id}")
    public Feed updateFeed(@PathVariable Long id,@RequestBody Feed feed){
        return feedService.updateFeed(id,feed);
    }
    @DeleteMapping
    public String deleteFeed(@PathVariable Long id){
        feedService.deleteFeed(id);
        return "Feed delete successfully";
    }

}
