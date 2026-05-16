package Com.FishFarm.Reposistory;

import Com.FishFarm.Entity.Sales;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface SalesRepository extends JpaRepository<Sales, Long> {

    @Query("SELECT COALESCE(SUM(s.totalAmount),0) FROM Sales s")
    double getTotalRevenue();
}