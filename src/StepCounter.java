class StepCounter {
    public static int total = 0;

    private int indSteps = 0;

    public void walk(int steps) {
        this.indSteps += steps;
        total += steps;
    }

    public static void resetGlobalSteps() {
        total = 0;
    }

    public int getIndividualSteps() {
        return indSteps;
    }
}
