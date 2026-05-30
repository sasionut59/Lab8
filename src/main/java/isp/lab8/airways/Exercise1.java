package isp.lab8.airways;

public class Exercise1 {
    public static void main(String[] args) throws Exception {
        RouteManager manager = new RouteManager();

        String routeName = "LRCL-LROP";

        manager.createRoute(routeName);

        manager.saveWaypoint(routeName,
                new Waypoint("LRCL", 46.7852, 23.6862, 415));

        manager.saveWaypoint(routeName,
                new Waypoint("TASOD", 47.0548, 23.9212, 10460));

        manager.saveWaypoint(routeName,
                new Waypoint("SOPAV", 46.9804, 24.7365, 10900));

        manager.saveWaypoint(routeName,
                new Waypoint("BIRGU", 45.9467, 26.0217, 10200));

        manager.saveWaypoint(routeName,
                new Waypoint("LROP", 44.5711, 26.0858, 106));

        Route route = manager.loadRoute(routeName);

        System.out.println(route);

        System.out.println("Available routes:");
        for (String name : manager.listRoutes()) {
            System.out.println(name);
        }
    }
}