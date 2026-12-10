import java.util.Scanner;

public class UserCar extends Car {

    public UserCar(char id) {
        super(id);
    }

    public void move(Racetrackl track) {
        Scanner input = new Scanner(System.in);
        int rVel = this.getRowVelocity();
        int cVel = this.getColVelocity();
        int max = this.getMaxSpeed();

        int maxVerti = Math.min(rVel, max);
        int maxHori = Math.min(cVel, max);

        int rowDelta = 0;
        int colDelta = 0;

        /** Confirms a vertical input **/
        while (true) {
            System.out.print("Car " + this.getIdNumber() + " - Enter vertical spaces (-" + maxVerti + " up to +" + maxVerti + " down): ");
            if (input.hasNextInt()) {
                rowDelta = input.nextInt();
                if (Math.abs(rowDelta) <= maxVerti) {
                    break;
                }
            } else {
                input.next();
            }
            System.out.println("Invalid move! Must be between -" + maxVerti + " and " + maxVerti + ".");
        }

        /** Converts A Horizontal input**/
        while (true) {
            System.out.print("Car " + this.getIdNumber() + " - Enter horizontal spaces (-" + maxHori + " left to +" + maxHori + " right): ");
            if (input.hasNextInt()) {
                colDelta = input.nextInt();
                if (Math.abs(colDelta) <= maxHori) {
                    break;
                }
            } else {
                input.next();
            }
            System.out.println("Invalid move! Must be between -" + maxHori + " and " + maxHori + ".");
        }





        int targetCol = this.getCol() + colDelta;
        int targetRow = this.getRow() + rowDelta;
        this.updateCarInfo(track, targetRow, targetCol);
    }
}