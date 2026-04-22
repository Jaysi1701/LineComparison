package linecomparison;

public class LineComparisonMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Line Comparison Computation Program");

        Line line1 = new Line(
                new Point(1, 1),
                new Point(4, 5)
        );

        Line line2 = new Line(
                new Point(3, 3),
                new Point(7, 6)
        );

        Double length1 = line1.getLength();
        Double length2 = line2.getLength();

        if (length1.equals(length2))
            System.out.println("Lines are Equal");
        else if (length1.compareTo(length2) > 0)
            System.out.println("Line1 is Greater");
        else
            System.out.println("Line2 is Greater");
    }
}