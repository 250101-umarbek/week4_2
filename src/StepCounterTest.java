public class StepCounterTest {
    public static void main(String[] args) {
        StepCounter userA = new StepCounter();
        StepCounter userB = new StepCounter();

        userA.walk(500);
        userB.walk(1200);

        System.out.println("User A Individual Steps: " + userA.getIndividualSteps());
        System.out.println("Global Steps (via A): " + StepCounter.total);

        System.out.println("User B Individual Steps: " + userB.getIndividualSteps());
        System.out.println("Global Steps (via B): " + StepCounter.total);

        System.out.println("\nNotice how Global Steps is the same (" +
                StepCounter.total + ") for both users!");
    }
}