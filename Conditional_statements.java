public class Conditional_statements {

    public static void main(String[] args) {

        // if statement

        // age eligibility
        // int age = 18;

        // if (age >= 20) {

        // System.out.println("He/She is eligible to vote");
        // }

        // Check positive number

        // int number = 20;

        // if (number > 0) {

        // System.out.println("The above number is +Ve Number");
        // }

        // --- if-else statement

        // Pass or fail

        // int marks = 25;
        // if (marks >= 35) {

        // System.out.println("Student passed the examination ");

        // } else {

        // System.out.println("Student failed in the examination ");
        // }

        // if-else-if ladder

        // Student grade calculation

        // int marks = 82;

        // if (marks >= 90) {

        // System.out.println("Grade A");
        // } else if (marks >= 80) {

        // System.out.println("Grade B");
        // }

        // else if (marks >= 70) {

        // System.out.println("Grade C");
        // } else if (marks >= 60) {
        // System.out.println("Grade D");

        // }

        // Nested if

        // Login validation

        // String userName = "admin";
        // String pass = "1@437";

        // if (userName == "admin") {

        // if (pass == "1@437") {

        // System.out.println("Logged in Successfully");

        // } else {

        // System.out.println("Incorrect Password");
        // }
        // }

        // else {

        // System.out.println("Incorrect Username");

        // }

        // Switch statement

        // Day selection

        int day = 3;

        switch (day) {

            case 1:
                System.out.println("Day-1 : Monday");
                break;

            case 2:
                System.out.println("Day-2 : Tuesday");
                break;
            case 3:
                System.out.println("Day-3 : Wednesday");
                break;
            case 4:
                System.out.println("Day-4 : Thursday");
                break;
            case 5:
                System.out.println("Day-5 : Friday");
                break;
            case 6:
                System.out.println("Day-6 : Saturday");
                break;
            case 7:
                System.out.println("Day-7 : Sunday");

                break;

            default:
                System.out.println("Invalid day");
        }

    }
}
