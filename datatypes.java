public class datatypes {

    public static void main(String[] args) {

        // dataTypes

        byte Age = 25;

        short Year = 2026;

        int budget = 50000;

        long population = 80000000L;

        float price = 88.8f;

        double percentage = 98.5;

        char grade = 'A';

        boolean isPassed = true;

        // non-premitive datatype array example

        int[] Marks = { 50, 60, 70, 80 };
        // 0 1 2 3 --- total length is 4

        System.out.println(Marks[0]);

        System.out.println("The Age of the person is " + Age);
        System.out.println("The current year is" + Year);
        System.out.println("The annual budget is -" + budget);
        System.out.println("Current population of the City --" + population);
        System.out.println("The price of chesse " + price);
        System.out.println("The person scored -" + percentage + "percentage");
        System.out.println("He has achieved " + grade + "grade");
        System.out.println("is that person passed the exam ?" + isPassed);

    }
}