package Com.FishFarm.Service;

import Com.FishFarm.Entity.Feed;

import java.util.List;

public interface FeedService {
    Feed addFeed(Feed feed);

    List<Feed>getAllFeed();

    Feed getFeedById(Long id);

    Feed getFeedById(long id);

    Feed updateFeed(Long id, Feed feed);

    void deleteFeed(Long id);
}
