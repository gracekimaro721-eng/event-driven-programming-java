import java.util.Observable;

@SuppressWarnings("deprecation")
public class LegacyDisplay implements java.util.Observer {

    @Override
    public void update(Observable o, Object arg) {
        LegacyWeatherData data = (LegacyWeatherData) o;

        System.out.println("Legacy Display -> Temp: "
                + data.getTemperature() + "°C, Humidity: "
                + data.getHumidity() + "%");
    }
}