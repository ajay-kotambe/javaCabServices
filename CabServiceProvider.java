public class CabServiceProvider {
    private String cabServiceName;
    private int totalCabs;

    CabServiceProvider(String cabServiceName, int totalCabs) {
        this.cabServiceName = cabServiceName;
        this.totalCabs = totalCabs;

    }

    public double calculateRewardPrice(Driver driver) {
        double bonus = 0;

        if (this.cabServiceName.equals("Halo")) {
            if (driver.getAverageRating() <= 5 && driver.getAverageRating() >= 4.5) {
                bonus = 10 * driver.getAverageRating();
            } else if (driver.getAverageRating() < 4.5 && driver.getAverageRating() >= 4) {
                bonus = 5 * driver.getAverageRating();
            } else if (driver.getAverageRating() < 4) {
                bonus = 0;
            }
        }
        if (this.cabServiceName.equals("Aber")) {
            if (driver.getAverageRating() <= 5 && driver.getAverageRating() >= 4.5) {
                bonus = 8 * driver.getAverageRating();
            } else if (driver.getAverageRating() < 4.5 && driver.getAverageRating() >= 4) {
                bonus = 3 * driver.getAverageRating();
            } else if (driver.getAverageRating() < 4) {
                bonus = 0;
            }
        }
        return Math.round(bonus * 100.0) / 100.0;
    }

    public String getCabServiceName() {
        return this.cabServiceName;
    }

    public int getTotalCabs() {
        return this.totalCabs;
    }

    public void setCabServiceName(String cabServiceName) {
        this.cabServiceName = cabServiceName;
    }

    public void setTotalCabs(int totalCabs) {
        this.totalCabs = totalCabs;
    }

}
