public enum Level {
    BEGINNER(0),
    INTERMEDIATE(100),
    EXPERT(500);

    private int minPoint;

    Level(int minPoint) {
        this.minPoint = minPoint;
    }

    public int getMinPoint() {
        return minPoint;
    }
}
