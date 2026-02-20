public class PerformanceTest {
    public static void main(String[] args) {
        MathTool tool = new MathTool();
        StopWatch timer = new StopWatch();
        int n = 20;
        int iterations = 1000000;

        timer.start();
        for (int i = 0; i < iterations; i++) {
            tool.factorialRecursive(n);
        }
        timer.stop();
        System.out.println("Recursive time: " + timer.getElapsedTime() + " ms");

        timer.start();
        for (int i = 0; i < iterations; i++) {
            tool.factorialIterative(n);
        }
        timer.stop();
        System.out.println("Iterative time: " + timer.getElapsedTime() + " ms");
    }
}
