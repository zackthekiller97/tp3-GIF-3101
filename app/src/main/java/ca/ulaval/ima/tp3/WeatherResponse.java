package ca.ulaval.ima.tp3;

public class WeatherResponse {
    public Main main;
    public Weather[] weather;
    public Wind wind;

    public class Main {
        public float temp;
        public float temp_min;
        public float temp_max;
        public int humidity;
    }

    public class Weather {
        public String description;
        public String icon;
    }

    public class Wind {
        public float speed;
    }
}
