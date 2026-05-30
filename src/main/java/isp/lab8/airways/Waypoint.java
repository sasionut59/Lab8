package isp.lab8.airways;

import java.io.Serializable;

public class Waypoint implements Serializable {
    private String name;
    private double latitude;
    private double longitude;
    private double altitude;

    public Waypoint(String name, double latitude, double longitude, double altitude) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.altitude = altitude;
    }

    public String getName() {
        return name;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public double getAltitude() {
        return altitude;
    }

    @Override
    public String toString() {
        return name + " (" + latitude + ", " + longitude + ", alt=" + altitude + "m)";
    }
}
}
