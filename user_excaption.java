class SensorReadingException extends Exception {
SensorReadingException(String message){
    super(message);
}
}

class WeatherSensor{
    void AccessSensor(double value) throws SensorReadingException{
        if(value < 50 || value > 100){
            throw new SensorReadingException("Invalid sensor value");
        }
        System.out.println("valid Reading" + value);
    }
}

public class user_excaption{
    public static void main(String[] args) {
        WeatherSensor s = new WeatherSensor();

        try{
            s.AccessSensor(150.00);
        }
        catch(SensorReadingException e){
            System.out.println(e.getMessage());
        }
    }
}