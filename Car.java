import java.util.ArrayList;
import java.util.List;

abstract public class Car {

    /** Car ID **/
    private final char idNumber;
    /** row position **/
    private int row;
    /** column position **/
    private int col;
    /** Max distance a car can travel vertically **/
    private int rowVelocity;
    /** Max distance a car can travel horizontally **/
    private int colVelocity;
    /** Max distance a car can travel any direction **/
    private int maxSpeed;
    /** Determines if car reached finish line **/
    private boolean isWinner;
    /** Track weight of cars current position **/
    private int weightPosition;
    /** Number determining when it is a cars turn to move **/
    private int moveOrder;
    /** Static member used for order initialization **/
    public static int order;
    /** ADT storing every position the car passes through **/
    private List<int[]> pathHistory = new ArrayList<>();

    /** Constructor **/
    Car(char id) {
        idNumber = id;
        maxSpeed = 5;
        rowVelocity = 1;
        colVelocity = 1;
        isWinner = false;
        row = 0;
        col = 0;
        weightPosition = 0;
        order++;
        moveOrder = order;
        pathHistory = new ArrayList<>();
    }

    /** Move car on Racetrack **/
    abstract public void move(Racetrackl track);

    /** Display stats for car **/
    public void displayCarInfo(int place) {
        System.out.print("Place: " + place + " Car ID: " + idNumber + " Coordinates: " + row + "," + col);
        System.out.println(" Max Speed: " + maxSpeed + " Velocity: " + rowVelocity + "," + colVelocity);
    }

    /** Set or move car to position on the track **/
    public void setCarMove(Racetrackl track) {
        track.setTrack(this.getRow(), this.getCol(), this.getIdNumber());
    }

    /** Update cars current position **/
    public void updateCoordinates(int row, int col) {
        this.setRow(row);
        this.setCol(col);
    }

    /** Update cars current velocities **/
    public void updateVelocity(int row, int col) {
        this.setRowVelocity(Math.min(row, maxSpeed));
        this.setColVelocity(Math.min(col, maxSpeed));
    }

    /** Record a coordinate into the car's path ADT **/
    public void recordPosition(int r, int c) {
        pathHistory.add(new int[]{r, c});
    }



    public void placeAtStart(Racetrackl track) {
        int[] startSpot = track.getHighestWeightSpot();
        int r = startSpot[0];
        int c = startSpot[1];

        this.updateCoordinates(r, c);
        this.setWeightPosition(track.getWeight(r, c));
        this.recordPosition(r, c);
        this.setCarMove(track);
    }

    /** Helper for AgileCar to test if a path is free of collisions **/
    public boolean isPathClear(Racetrackl track, int targetRow, int targetCol) {
        int currRow = this.getRow();
        int currCol = this.getCol();
        int dRow = Math.abs(targetRow - currRow);
        int dCol = Math.abs(targetCol - currCol);
        int sRow = currRow < targetRow ? 1 : -1;
        int sCol = currCol < targetCol ? 1 : -1;
        int err = dRow - dCol;

        while (true) {
            if (!(currRow == this.getRow() && currCol == this.getCol())) {
                if (!track.isValidMove(currRow, currCol)) {
                    return false;
                }
            }
            if (currRow == targetRow && currCol == targetCol) {
                break;
            }
            int e2 = 2 * err;
            if (e2 > -dCol) {
                err -= dCol;
                currRow += sRow;
            }
            if (e2 < dRow) {
                err += dRow;
                currCol += sCol;
            }
        }
        return true;
    }

    /** Wrapper Method updating cars current stats and position using Bresenham's Line Algorithm **/
    public void updateCarInfo(Racetrackl track, int newRow, int newCol) {
        int startRow = this.getRow();
        int startCol = this.getCol();

        /** Makes sure that the path of a racer is saved once the winner is decided **/
        if (pathHistory.isEmpty()) {
            this.recordPosition(startRow, startCol);
        }

        track.setTrack(startRow, startCol, 'T');

        int currRow = startRow;
        int currCol = startCol;
        int dRow = Math.abs(newRow - currRow);
        int dCol = Math.abs(newCol - currCol);
        int sRow = currRow < newRow ? 1 : -1;
        int sCol = currCol < newCol ? 1 : -1;
        int err = dRow - dCol;

        int prevRow = currRow;
        int prevCol = currCol;
        boolean crashed = false;

        while (true) {
            if (!(currRow == startRow && currCol == startCol)) {
                if (!track.isValidMove(currRow, currCol)) {
                    crashed = true;
                    break;
                }

                this.recordPosition(currRow, currCol);
                prevRow = currRow;
                prevCol = currCol;

                if (track.getTrack(currRow, currCol) == 'F') {
                    this.setWinner(true);
                    break;
                }
            }

            if (currRow == newRow && currCol == newCol) {
                break;
            }

            int e2 = 2 * err;
            if (e2 > -dCol) {
                err -= dCol;
                currRow += sRow;
            }
            if (e2 < dRow) {
                err += dRow;
                currCol += sCol;
            }
        }

        this.updateCoordinates(prevRow, prevCol);
        this.setWeightPosition(track.getWeight(prevRow, prevCol));

        if (crashed) {
            this.setRowVelocity(1);
            this.setColVelocity(1);
            this.setMaxSpeed(Math.max(1, this.getMaxSpeed() - 1));
        } else {
            int rowDist = Math.abs(startRow - prevRow);
            int colDist = Math.abs(startCol - prevCol);
            this.updateVelocity(this.getRowVelocity() + rowDist, this.getColVelocity() + colDist);
        }

        this.setCarMove(track);
    }

    public void displayWinningPath(Racetrackl track) {
        // Clear all cars off the track (leave only walls 'X', finish 'F', and open track 'T')
        for (int r = 0; r < track.getNumRows(); r++) {
            for (int c = 0; c < track.getNumCols(); c++) {
                char cell = track.getTrack(r, c);
                if (cell != 'X' && cell != 'F') {
                    track.setTrack(r, c, 'T');
                }
            }
        }

        /** Places a copy of the winning cars id in its previous locations except for F **/
        for (int[] coord : pathHistory) {
            int r = coord[0];
            int c = coord[1];
            if (track.getTrack(r, c) != 'F') {
                track.setTrack(r, c, this.getIdNumber());
            }
        }

        /** Prints the tracked with the marked path of the winner **/
        track.displayTrack();
    }




    /** Get / Set Methods **/
    public List<int[]> getPathHistory() {
        return pathHistory;
    }
    public int getMaxSpeed() { return maxSpeed; }
    public void setMaxSpeed(int maxSpeed) { this.maxSpeed = maxSpeed; }
    public int getRowVelocity() { return rowVelocity; }
    public void setRowVelocity(int rowVelocity) { this.rowVelocity = rowVelocity; }
    public int getColVelocity() { return colVelocity; }
    public void setColVelocity(int colVelocity) { this.colVelocity = colVelocity; }
    public int getRow() { return row; }
    public void setRow(int row) { this.row = row; }
    public int getCol() { return col; }
    public void setCol(int col) { this.col = col; }
    public char getIdNumber() { return idNumber; }
    public boolean getWinner() { return isWinner; }
    public void setWinner(boolean winner) { isWinner = winner; }
    public int getWeightPosition() { return weightPosition; }
    public void setWeightPosition(int weightPosition) { this.weightPosition = weightPosition; }
    public int getMoveOrder() { return moveOrder; }
    public void setMoveOrder(int moveOrder) { this.moveOrder = moveOrder; }


}