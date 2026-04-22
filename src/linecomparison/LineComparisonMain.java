package linecomparison;

public class LineComparisonMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Line Comparison Computation Program");

        Double line1 = Math.sqrt(Math.pow(4 - 1, 2) + Math.pow(5 - 1, 2));
        Double line2 = Math.sqrt(Math.pow(7 - 3, 2) + Math.pow(6 - 3, 2));

        if (line1.equals(line2))
            System.out.println("Lines are Equal");
        else
            System.out.println("Lines are Not Equal");
    }
}