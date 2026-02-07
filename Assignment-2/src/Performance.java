import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
public class Performance
{
    public static void main(String[] args)
    {
        String fileName = "test.txt";
        try(PrintWriter printWriter = new PrintWriter(new FileWriter(fileName,false))) {
            int[] sizes = {100, 500, 1000, 2000, 5000, 10000, 20000, 75000, 150000};
            Tester t = new Tester(new bubbleSort());
            printWriter.println("Sorting algorithm - Bubble sort");
            for (int s : sizes)
                printWriter.println(t.test(20, s));

            t = new Tester(new insertionSort());
            printWriter.println("\nSorting algorithm - Insertion sort");
            for (int s : sizes)
                printWriter.println(t.test(20, s));

            t = new Tester(new selectionSort());
            printWriter.println("\nSorting algorithm - Selection sort");
            for (int s : sizes)
                printWriter.println(t.test(20, s));

            t = new Tester(new shellSort());
            printWriter.println("\nSorting algorithm - Shell sort");
            for (int s : sizes)
                printWriter.println(t.test(20, s));

            t = new Tester(new quickSort());
            printWriter.println("\nSorting algorithm - Quick sort");
            for (int s : sizes)
                printWriter.println(t.test(20, s));

            t = new Tester(new mergeSort());
            printWriter.println("\nSorting algorithm - Merge sort");
            for (int s : sizes)
                printWriter.println(t.test(20, s));
        }catch(IOException e)
        {
            System.out.println("Can't print test.txt");
        }
    }
}
