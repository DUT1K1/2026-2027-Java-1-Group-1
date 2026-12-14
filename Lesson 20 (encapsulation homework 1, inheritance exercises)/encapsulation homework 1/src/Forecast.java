public class Forecast {
    private String cityName;
    private double windSpeed;
    private double rainPercent;
    private boolean isRainy;
    private boolean isCloudy;
    private boolean isSunny;

    public Forecast(
            String cityName,
            double windSpeed,
            double rainPercent,
            boolean isRainy,
            boolean isCloudy,
            boolean isSunny
    ) {
        this.cityName = cityName;
        this.windSpeed = windSpeed;
        this.rainPercent = rainPercent;
        this.isRainy = isRainy;
        this.isCloudy = isCloudy;
        this.isSunny = isSunny;
    }

    public Forecast() {
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public void setWindSpeed(double windSpeed) {
        this.windSpeed = windSpeed;
    }

    public double getRainPercent() {
        return rainPercent;
    }

    public void setRainPercent(double rainPercent) {
        this.rainPercent = rainPercent;
    }

    public boolean isRainy() {
        return isRainy;
    }

    public void setRainy(boolean rainy) {
        isRainy = rainy;
    }

    public boolean isCloudy() {
        return isCloudy;
    }

    public void setCloudy(boolean cloudy) {
        isCloudy = cloudy;
    }

    public boolean isSunny() {
        return isSunny;
    }

    public void setSunny(boolean sunny) {
        isSunny = sunny;
    }

    public void print() {
        System.out.println(this);
    }

    public boolean shouldIGoForAWalk() {
        return !isRainy && !isCloudy && windSpeed < 5;
    }

    @Override
    public String toString() {
        return "Forecast{" +
                "cityName='" + cityName + '\'' +
                ", windSpeed=" + windSpeed +
                ", rainPercent=" + rainPercent +
                ", isRainy=" + isRainy +
                ", isCloudy=" + isCloudy +
                ", isSunny=" + isSunny +
                '}';
    }
}
