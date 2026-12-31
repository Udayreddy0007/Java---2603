public class Array {

    public static void main(String[] args) {

        // Create an array to store city names

        String[] cities = { "HYD", "RAJ", "AP", "UP", "DEL", "MI" }; //

        // indexes 0 1 2 3 4 5

        // System.out.println(cities[0]);
        // System.out.println(cities[1]);
        // System.out.println(cities[2]);
        // System.out.println(cities[3]);
        // System.out.println(cities[4]);
        // System.out.println(cities[5]);

        // Finding the length of an array

        // System.out.println(cities.length);

        // using for loop to access all array elements

        // for (int i = 0; i <= cities.length; i++) {

        // System.out.println(cities[i]);
        // }

        // using enhanced for loop

        for (String city : cities) {
            System.out.println(city);

        }

    }

}
