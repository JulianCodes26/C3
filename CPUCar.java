/** A program that allows the racers to move hor or ver in a valid space within a predetermined path. **/

public class CPUCar extends Car {

    public CPUCar(char id) {
        super(id);
    }

    /** Puts the cars in the highest array **/
    public void placeAtStart(Racetrackl track) {
        int[] startSpot = track.getHighestWeightSpot();
        int r = startSpot[0];
        int c = startSpot[1];

        this.updateCoordinates(r, c);
        this.setWeightPosition(track.getWeight(r, c));
        this.setCarMove(track);
    }

    /** Makes the cars move hor or ver to the lowest array **/
    public void move(Racetrackl track) {
        int currentRow = this.getRow();
        int currentCol = this.getCol();
        int rVel = this.getRowVelocity();
        int cVel = this.getColVelocity();

        int bestRow = currentRow;
        int bestCol = currentCol;
        int lowestWeight = Integer.MAX_VALUE;

        /** Checks Up **/
        for (int step = 1; step <= rVel; step++) {
            int r = currentRow - step;
            if (r < 0 || track.getTrack(r, currentCol) == 'X') break; // Stop if hitting a wall
            if (track.isValidMove(r, currentCol)) {
                int w = track.getWeight(r, currentCol);
                if (w < lowestWeight) {
                    lowestWeight = w;
                    bestRow = r;
                    bestCol = currentCol;
                }
            }
        }

        /** Check Down **/
        for (int step = 1; step <= rVel; step++) {
            int r = currentRow + step;
            if (r >= track.height() || track.getTrack(r, currentCol) == 'X') break;
            if (track.isValidMove(r, currentCol)) {
                int w = track.getWeight(r, currentCol);
                if (w < lowestWeight) {
                    lowestWeight = w;
                    bestRow = r;
                    bestCol = currentCol;
                }
            }
        }

        /** Checks The Left **/
        for (int step = 1; step <= cVel; step++) {
            int c = currentCol - step;
            if (c < 0 || track.getTrack(currentRow, c) == 'X') break;
            if (track.isValidMove(currentRow, c)) {
                int w = track.getWeight(currentRow, c);
                if (w < lowestWeight) {
                    lowestWeight = w;
                    bestRow = currentRow;
                    bestCol = c;
                }
            }
        }

        /** Checks the Right **/
        for (int step = 1; step <= cVel; step++) {
            int c = currentCol + step;
            if (c >= track.width() || track.getTrack(currentRow, c) == 'X') break;
            if (track.isValidMove(currentRow, c)) {
                int w = track.getWeight(currentRow, c);
                if (w < lowestWeight) {
                    lowestWeight = w;
                    bestRow = currentRow;
                    bestCol = c;
                }
            }
        }

        /** Pauses the current position of cars **/
        this.updateCarInfo(track, bestRow, bestCol);

        /** Allows the program to detect if a racer got to the end of track (F)**/
        if (this.getWeightPosition() == 0) {
            this.setWinner(true);
        }
    }
}