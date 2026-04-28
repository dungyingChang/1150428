import java.util.Scanner;

class Page1 {
    void show(Scanner sc) {
        System.out.println("Page 1: Definition of Probability");

        System.out.print("Enter favorable outcomes: ");
        double favorable = sc.nextDouble();

        System.out.print("Enter total outcomes: ");
        double total = sc.nextDouble();

        double result = favorable / total;

        System.out.println("Process: P(A) = favorable outcomes / total outcomes");
        System.out.println("Process: P(A) = " + favorable + " / " + total);
        System.out.println("Result: P(A) = " + result);
        System.out.println("----------------------");
    }
}

class Page2 {
    void show(Scanner sc) {
        System.out.println("Page 2: Sample Space");

        System.out.print("Enter number of possible outcomes in S: ");
        int s = sc.nextInt();

        System.out.println("Process: S means all possible outcomes.");
        System.out.println("Result: n(S) = " + s);
        System.out.println("----------------------");
    }
}

class Page3 {
    void show(Scanner sc) {
        System.out.println("Page 3: Event");

        System.out.print("Enter number of outcomes in event A: ");
        int a = sc.nextInt();

        System.out.println("Process: A means the event we are interested in.");
        System.out.println("Result: n(A) = " + a);
        System.out.println("----------------------");
    }
}

class Page4 {
    void show(Scanner sc) {
        System.out.println("Page 4: Basic Formula");

        System.out.print("Enter n(A): ");
        double a = sc.nextDouble();

        System.out.print("Enter n(S): ");
        double s = sc.nextDouble();

        double result = a / s;

        System.out.println("Process: P(A) = n(A) / n(S)");
        System.out.println("Process: P(A) = " + a + " / " + s);
        System.out.println("Result: P(A) = " + result);
        System.out.println("----------------------");
    }
}

class Page5 {
    void show(Scanner sc) {
        System.out.println("Page 5: Complement");

        System.out.print("Enter P(A): ");
        double pA = sc.nextDouble();

        double result = 1 - pA;

        System.out.println("Process: P(A^c) = 1 - P(A)");
        System.out.println("Process: P(A^c) = 1 - " + pA);
        System.out.println("Result: P(A^c) = " + result);
        System.out.println("----------------------");
    }
}

class Page6 {
    void show(Scanner sc) {
        System.out.println("Page 6: Union OR");

        System.out.print("Enter P(A): ");
        double pA = sc.nextDouble();

        System.out.print("Enter P(B): ");
        double pB = sc.nextDouble();

        System.out.print("Enter P(A intersection B): ");
        double pAB = sc.nextDouble();

        double result = pA + pB - pAB;

        System.out.println("Process: P(A union B) = P(A) + P(B) - P(A intersection B)");
        System.out.println("Process: P(A union B) = " + pA + " + " + pB + " - " + pAB);
        System.out.println("Result: P(A union B) = " + result);
        System.out.println("----------------------");
    }
}

class Page7 {
    void show(Scanner sc) {
        System.out.println("Page 7: Intersection AND");

        System.out.print("Enter P(A): ");
        double pA = sc.nextDouble();

        System.out.print("Enter P(B|A): ");
        double pBGivenA = sc.nextDouble();

        double result = pA * pBGivenA;

        System.out.println("Process: P(A intersection B) = P(A) * P(B|A)");
        System.out.println("Process: P(A intersection B) = " + pA + " * " + pBGivenA);
        System.out.println("Result: P(A intersection B) = " + result);
        System.out.println("----------------------");
    }
}

class Page8 {
    void show(Scanner sc) {
        System.out.println("Page 8: Conditional Probability");

        System.out.print("Enter P(A intersection B): ");
        double pAB = sc.nextDouble();

        System.out.print("Enter P(B): ");
        double pB = sc.nextDouble();

        double result = pAB / pB;

        System.out.println("Process: P(A|B) = P(A intersection B) / P(B)");
        System.out.println("Process: P(A|B) = " + pAB + " / " + pB);
        System.out.println("Result: P(A|B) = " + result);
        System.out.println("----------------------");
    }
}

class Page9 {
    void show(Scanner sc) {
        System.out.println("Page 9: Independent Events");

        System.out.print("Enter P(A): ");
        double pA = sc.nextDouble();

        System.out.print("Enter P(B): ");
        double pB = sc.nextDouble();

        double result = pA * pB;

        System.out.println("Process: P(A intersection B) = P(A) * P(B)");
        System.out.println("Process: P(A intersection B) = " + pA + " * " + pB);
        System.out.println("Result: P(A intersection B) = " + result);
        System.out.println("----------------------");
    }
}

class Page10 {
    void show(Scanner sc) {
        System.out.println("Page 10: Bayes Theorem");

        System.out.print("Enter P(B|A): ");
        double pBGivenA = sc.nextDouble();

        System.out.print("Enter P(A): ");
        double pA = sc.nextDouble();

        System.out.print("Enter P(B): ");
        double pB = sc.nextDouble();

        double result = (pBGivenA * pA) / pB;

        System.out.println("Process: P(A|B) = P(B|A) * P(A) / P(B)");
        System.out.println("Process: P(A|B) = " + pBGivenA + " * " + pA + " / " + pB);
        System.out.println("Result: P(A|B) = " + result);
        System.out.println("----------------------");
    }
}

class Page11 {
    void show(Scanner sc) {
        System.out.println("Page 11: Total Probability Theorem");

        System.out.print("Enter P(A|B1): ");
        double a1 = sc.nextDouble();

        System.out.print("Enter P(B1): ");
        double b1 = sc.nextDouble();

        System.out.print("Enter P(A|B2): ");
        double a2 = sc.nextDouble();

        System.out.print("Enter P(B2): ");
        double b2 = sc.nextDouble();

        double part1 = a1 * b1;
        double part2 = a2 * b2;
        double result = part1 + part2;

        System.out.println("Process: P(A) = P(A|B1)P(B1) + P(A|B2)P(B2)");
        System.out.println("Process: P(A) = (" + a1 + " * " + b1 + ") + (" + a2 + " * " + b2 + ")");
        System.out.println("Process: P(A) = " + part1 + " + " + part2);
        System.out.println("Result: P(A) = " + result);
        System.out.println("----------------------");
    }
}

class Page12 {
    void show(Scanner sc) {
        System.out.println("Page 12: School Example");

        System.out.print("Enter J: ");
        double j = sc.nextDouble();

        System.out.print("Enter B: ");
        double b = sc.nextDouble();

        System.out.print("Enter N: ");
        double n = sc.nextDouble();

        double pJ = j / n;
        double pB = b / n;

        System.out.println("Process: P(J) = J / N = " + j + " / " + n);
        System.out.println("Result: P(J) = " + pJ);
        System.out.println("Process: P(B) = B / N = " + b + " / " + n);
        System.out.println("Result: P(B) = " + pB);
        System.out.println("----------------------");
    }
}

class Page13 {
    void show(Scanner sc) {
        System.out.println("Page 13: J or B");

        System.out.print("Enter J: ");
        double j = sc.nextDouble();

        System.out.print("Enter B: ");
        double b = sc.nextDouble();

        System.out.print("Enter N: ");
        double n = sc.nextDouble();

        double result = (j + b) / n;

        System.out.println("Process: P(J union B) = (J + B) / N");
        System.out.println("Process: P(J union B) = (" + j + " + " + b + ") / " + n);
        System.out.println("Result: P(J union B) = " + result);
        System.out.println("----------------------");
    }
}

public class ProbabilityAssignment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        new Page1().show(sc);
        new Page2().show(sc);
        new Page3().show(sc);
        new Page4().show(sc);
        new Page5().show(sc);
        new Page6().show(sc);
        new Page7().show(sc);
        new Page8().show(sc);
        new Page9().show(sc);
        new Page10().show(sc);
        new Page11().show(sc);
        new Page12().show(sc);
        new Page13().show(sc);

        sc.close();
    }
}