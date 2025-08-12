public class Main {
    public static void main(String[] args) {



        // Define the months
        String[] months = {"JAN", "FEB", "MAR", "APRIL", "MAY", "JUNE"};
        String[] areas = {"Bathroom", "Kitchen", "Garden"};
        int[][] data = {
                {8, 2, 5},
                {5, 5, 3},
                {7, 7, 2},
                {8, 9, 10},
                {7, 4, 3},
                {7, 8, 9}};

        // Print table header
        System.out.println("|       | Bathroom | Kitchen | Garden |");
        System.out.println("|-------|----------|---------|--------|");


        // Print the data rows
        for (int i = 0; i < months.length; i++) {
            System.out.printf("| %-6s| %-9d| %-8d| %-7d|%n",
                    months[i],
                    data[i][0],
                    data[i][1],
                    data[i][2]);
        }
    }
}

