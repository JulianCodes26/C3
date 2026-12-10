import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;

public class GridRacers {

    public static void main(String[] args) {
        try {
            /** Finding the main structure for the track that will be used **/
            Racetrackl track = new Racetrackl("track1.txt");

            /** polymorphism for the 3 "Cars" **/
            ArrayList<Car> cars = new ArrayList<>();
            cars.add(new SportsCar('1'));
            cars.add(new AgileCar('2'));
            cars.add(new UserCar('3'));

            /** Allows each car to start at the very top/first array **/
            for (Car car : cars) {
                car.placeAtStart(track);
            }

            /** Show the starting locations of the car within the track **/
            System.out.println("Cars Start Race");
            track.displayTrack();
            displayStandings(cars);

            boolean raceOver = false;
            Car winningCar = null;

            /** race looping **/
            while (!raceOver) {
                cars.sort(Comparator.comparingInt(Car::getMoveOrder));

                for (Car car : cars) {
                    System.out.println("\n*****CAR " + car.getIdNumber() + "'s TURN!*****");
                    car.move(track);

                    if (car.getWinner()) {
                        System.out.println("CAR " + car.getIdNumber() + " WINS!");
                        winningCar = car;
                        raceOver = true;
                        break;
                    }
                }

                /** provide the ending position of race **/
                track.displayTrack();
                displayStandings(cars);
            }

            /** Provide the path of the car that wins with ADT once the race ends **/
            if (winningCar != null) {
                System.out.println("\nCAR " + winningCar.getIdNumber() + " WINS!");
                winningCar.displayWinningPath(track);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not find track file. Make sure track1.txt is in the project root folder.");
        }
    }

    /** Sorting the cars with their stats on how they move **/
    public static void displayStandings(ArrayList<Car> cars) {
        ArrayList<Car> standings = new ArrayList<>(cars);
        standings.sort(Comparator.comparingInt(Car::getWeightPosition));

        System.out.println("Cars Information");
        for (int i = 0; i < standings.size(); i++) {
            standings.get(i).displayCarInfo(i + 1);
        }
    }
}
