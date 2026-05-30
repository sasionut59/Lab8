package isp.lab8.airways;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class RouteManager {
    private static final String BASE_FOLDER = "routes";

    public void createRoute(String routeName) {
        File folder = new File(BASE_FOLDER + "/" + routeName);

        if (!folder.exists()) {
            folder.mkdirs();
        }
    }

    public void deleteRoute(String routeName) {
        File folder = new File(BASE_FOLDER + "/" + routeName);

        if (folder.exists()) {
            File[] files = folder.listFiles();

            if (files != null) {
                for (File file : files) {
                    file.delete();
                }
            }

            folder.delete();
        }
    }

    public void saveWaypoint(String routeName, Waypoint waypoint) throws IOException {
        createRoute(routeName);

        File file = new File(BASE_FOLDER + "/" + routeName + "/" + waypoint.getName() + ".ser");

        ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file));
        out.writeObject(waypoint);
        out.close();
    }

    public Route loadRoute(String routeName) throws IOException, ClassNotFoundException {
        Route route = new Route(routeName);

        File folder = new File(BASE_FOLDER + "/" + routeName);
        File[] files = folder.listFiles();

        if (files != null) {
            for (File file : files) {
                ObjectInputStream in = new ObjectInputStream(new FileInputStream(file));
                Waypoint waypoint = (Waypoint) in.readObject();
                route.addWaypoint(waypoint);
                in.close();
            }
        }

        return route;
    }

    public List<String> listRoutes() {
        List<String> routeNames = new ArrayList<>();

        File base = new File(BASE_FOLDER);

        if (!base.exists()) {
            base.mkdirs();
        }

        File[] folders = base.listFiles();

        if (folders != null) {
            for (File folder : folders) {
                if (folder.isDirectory()) {
                    routeNames.add(folder.getName());
                }
            }
        }

        return routeNames;
    }
}