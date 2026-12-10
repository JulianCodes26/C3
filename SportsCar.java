public class SportsCar extends Car {

    public SportsCar(char id) {
        super(id);
    }

    public void move(Racetrackl track) {
        int currentRow = this.getRow();
        int currentCol = this.getCol();
        int rVel = this.getRowVelocity();
        int cVel = this.getColVelocity();

        int bestRow = currentRow;
        int bestCol = currentCol;
        int lowestWeight = Integer.MAX_VALUE;

        /** Sees all possible paths within an array **/
        for (int r = currentRow - rVel; r <= currentRow + rVel; r++) {
            for (int c = currentCol - cVel; c <= currentCol + cVel; c++) {
                if (r == currentRow && c == currentCol) continue;

                if (track.isValidMove(r, c)) {
                    int w = track.getWeight(r, c);
                    if (w < lowestWeight) {
                        lowestWeight = w;
                        bestRow = r;
                        bestCol = c;
                    }
                }
            }
        }

        /** Provides info if a car is in the way **/
        this.updateCarInfo(track, bestRow, bestCol);
    }
}