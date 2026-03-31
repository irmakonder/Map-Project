import java.io.FileWriter;
import java.util.Scanner;
import java.nio.file.Paths;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("welcome to SE115 Maps System");


        System.out.print("enter the input file's path: ");
        String filePath = sc.nextLine();

        try (Scanner fileScanner = new Scanner(Paths.get(filePath))) {
            int lineNumber = 1;

            int cityCount;
            try {
                cityCount = Integer.parseInt(fileScanner.nextLine().trim());
                lineNumber++;
            } catch (NumberFormatException e) {
                System.out.println("error on line " + lineNumber + ". invalid number format for the number of cities.");
                return;
            }

            String[] cities = new String[cityCount];


            String cityLine = fileScanner.nextLine().trim();
            lineNumber++;
            String[] cityNames = cityLine.split(" ");
            if (cityNames.length != cityCount) {
                System.out.println("error on line " + lineNumber + ". number of city names does not match the number in the text.");
                return;
            }
            System.arraycopy(cityNames, 0, cities, 0, cityCount);

            WayFinder wayFinder = new WayFinder(cityCount, cities);


            int routeCount;
            try {
                routeCount = Integer.parseInt(fileScanner.nextLine().trim());
                lineNumber++;
            } catch (NumberFormatException e) {
                System.out.println("error on line " + lineNumber + ". invalid number format for routes.");
                return;
            }

            for (int i = 0; i < routeCount; i++) {
                String[] routeData = fileScanner.nextLine().trim().split(" ");
                lineNumber++;
                if (routeData.length != 3) {
                    System.out.println("error on line " + lineNumber + ". route data should have 3 values.");
                    return;
                }
                try {
                    String city1 = routeData[0];
                    String city2 = routeData[1];
                    int time = Integer.parseInt(routeData[2]);
                    wayFinder.addRoute(city1, city2, time);
                } catch (NumberFormatException e) {
                    System.out.println("error on line " + lineNumber + ". Time should be an integer.");
                    return;
                }
            }


            String[] startEndCities = fileScanner.nextLine().trim().split(" ");
            lineNumber++;
            if (startEndCities.length != 2) {
                System.out.println("error on line " + lineNumber + ". you should write start and end cities in the text.");
                return;
            }
            String startCity = startEndCities[0];
            String endCity = startEndCities[1];


            String fastestRoute = wayFinder.findFastestRoute(startCity, endCity);
            int totalTime = wayFinder.getRouteTime(startCity, endCity);


            if (fastestRoute.equals("no route found.") || fastestRoute.equals("invalid city names.")) {
                writeToFile(fastestRoute);
            } else {
                writeToFile("fastest Way: " + fastestRoute + "\nTotal Time: " + totalTime + " min");
            }

        } catch (IOException e) {
            writeErrorToFile("error: Unable to read the file, please check the file name and permissions.");
        } catch (Exception e) {
            writeErrorToFile("an unexpected error occurred.");
        }
    }

    public static void writeToFile(String content) {
        try (FileWriter writer = new FileWriter("irmak_output.txt")) {
            writer.write(content + "\n");
            System.out.println("results written to irmak_output.txt");
        } catch (IOException e) {
            System.out.println("failed to write results to output file.");
        }
    }

    public static void writeErrorToFile(String errorMessage) {
        try (FileWriter writer = new FileWriter("irmak_outputerror.txt")) {
            writer.write(errorMessage + "\n");
            System.out.println("error written to irmak_outputerror.txt");
        } catch (IOException e) {
            System.out.println("failed to write error to output file.");
        }
    }



}
