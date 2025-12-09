/*public class a {
public static void main(String[]args){
int x[]={1,2,3,4,5};
int s=0;
for(int q=0;q<x.length;q++){s=s+x[q];}
double avg=s/x.length;
System.out.println("avg="+avg);
}}
Program to calculate the average of an array of numbers
Program to calculate the average of an array of numbers
*/
public class A {

    public static void main(String[] args) {

        int[] numbers = {1, 2, 3, 4, 5};

        // Call method to calculate and return average
        double average = calculateAverage(numbers);

        // Print the result
        System.out.println("Average = " + average);
    }
    private static double calculateAverage(int[] values) {
        int sum = 0;

        // Sum all elements in the array
        for (int value : values) {
            sum += value;
        }

        // Return the average
        return (double) sum / values.length;
    }
}
