package linecomparison;

public class LineComparisonMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Line Comparison Computation Program");

        Double line1 = Math.sqrt(Math.pow(4 - 1, 2) + Math.pow(5 - 1, 2));
        Double line2 = Math.sqrt(Math.pow(7 - 3, 2) + Math.pow(6 - 3, 2));

        int result = line1.compareTo(line2);

        if (result == 0)
            System.out.println("Lines are Equal");
        else if (result > 0)
            System.out.println("Line1 is Greater");
        else
            System.out.println("Line2 is Greater");
    }
}