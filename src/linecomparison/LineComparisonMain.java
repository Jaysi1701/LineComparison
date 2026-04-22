package linecomparison;

public class LineComparisonMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Line Comparison Computation Program");

        int x1 = 1, y1 = 1;
        int x2 = 4, y2 = 5;

        double length = Math.sqrt(
                Math.pow(x2 - x1, 2) +
                        Math.pow(y2 - y1, 2)
        );

        System.out.println("Line Length: " + length);
    }
}