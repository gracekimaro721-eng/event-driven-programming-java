public class CurrentConditionsDisplay implements Observer {

    @Override
    public void update(float temperature, float humidity, float pressure) {
        System.out.println("Current Conditions: Temperature: "
                + temperature + "°C, Humidity: " + humidity + "%");
    }
}