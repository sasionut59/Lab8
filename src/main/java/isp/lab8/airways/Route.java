package isp.lab8.airways;

import java.util.ArrayList;
import java.util.List;

public class Route {
    private String name;
    private List<Waypoint> waypoints;

    public Route(String name) {
        this.name = name;
        this.waypoints = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Waypoint> getWaypoints() {
        return waypoints;
    }

    public void addWaypoint(Waypoint waypoint) {
        waypoints.add(waypoint);
    }

    public double calculateTotalDistance() {
        double total = 0;

        for (int i = 0; i < waypoints.size() - 1; i++) {
            total += distanceBetween(waypoints.get(i), waypoints.get(i + 1));
        }

        return total;
    }

    private double distanceBetween(Waypoint w1, Waypoint w2) {
        final int EARTH_RADIUS_KM = 6371;

        double lat1 = Math.toRadians(w1.getLatitude());
        double lat2 = Math.toRadians(w2.getLatitude());

        double deltaLat = Math.toRadians(w2.getLatitude() - w1.getLatitude());
        double deltaLon = Math.toRadians(w2.getLongitude() - w1.getLongitude());

        double a = Math.sin(deltaLat / 2) * Math.sin(deltaLat / 2)
                + Math.cos(lat1) * Math.cos(lat2)
                * Math.sin(deltaLon / 2) * Math.sin(deltaLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return EARTH_RADIUS_KM * c;
    }

    @Override
    public String toString() {
        return "Route: " + name +
                "\nWaypoints: " + waypoints +
                "\nTotal distance: " + calculateTotalDistance() + " km";
    }
}