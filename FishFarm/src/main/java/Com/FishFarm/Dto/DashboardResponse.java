package Com.FishFarm.Dto;

public class DashboardResponse {

    private long totalEmployees;
    private long totalFishes;
    private long totalFeeds;
    private long totalSales;
    private double totalRevenue;

    public DashboardResponse() {
    }

    public DashboardResponse(long totalEmployees,
                             long totalFishes,
                             long totalFeeds,
                             long totalSales,
                             double totalRevenue) {
        this.totalEmployees = totalEmployees;
        this.totalFishes = totalFishes;
        this.totalFeeds = totalFeeds;
        this.totalSales = totalSales;
        this.totalRevenue = totalRevenue;
    }

    // Getters & Setters

    public long getTotalEmployees() {
        return totalEmployees;
    }

    public void setTotalEmployees(long totalEmployees) {
        this.totalEmployees = totalEmployees;
    }

    public long getTotalFishes() {
        return totalFishes;
    }

    public void setTotalFishes(long totalFishes) {
        this.totalFishes = totalFishes;
    }

    public long getTotalFeeds() {
        return totalFeeds;
    }

    public void setTotalFeeds(long totalFeeds) {
        this.totalFeeds = totalFeeds;
    }

    public long getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(long totalSales) {
        this.totalSales = totalSales;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
}