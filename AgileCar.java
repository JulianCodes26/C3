public class AgileCar extends Car {

    public AgileCar(char id) {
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

        for (int r = currentRow - rVel; r <= currentRow + rVel; r++) {
            for (int c = currentCol - cVel; c <= currentCol + cVel; c++) {
                if (r == currentRow && c == currentCol) continue;

                /** explains if a desired path is open for a car **/
                if (track.isValidMove(r, c) && this.isPathClear(track, r, c)) {
                    int w = track.getWeight(r, c);
                    if (w < lowestWeight) {
                        lowestWeight = w;
                        bestRow = r;
                        bestCol = c;
                    }
                }
            }
        }

        this.updateCarInfo(track, bestRow, bestCol);
    }
}