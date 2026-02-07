import java.util.Random;

public class KSortingTester
{
    private Random rng;
    private sortingAlgorithm sa;

    public KSortingTester(sortingAlgorithm sa)
    {
        this.sa = sa;
        this.rng = new Random();
    }


    public void generateKSorted(int[] array)
    {
        rng = new Random();
        for (int i = 0; i < array.length; i++)
            array[i] = rng.nextInt(1000);
        int gap = 10;
        for (int i = gap; i < array.length;i++)
        {
            int temp = array[i];
            int j = i;

            while (j >= gap && array[j - gap] > temp)
            {
                array[j] = array[j - gap];
                j -= gap;
            }
            array[j]=temp;
        }
    }
    public double singleTest(int size)
    {
        int[] array = new int[size];

        generateKSorted(array);
        long start = System.nanoTime();
        sa.sorty(array);
        long end = System.nanoTime();

        return (end - start) / 1000000.0;
    }

    public String test(int iterations, int size)
    {
        double averageTime = 0;
        for (int i = 0; i < iterations; i++)
        {
            averageTime += singleTest(size);
        }
        averageTime /= iterations;

        return size + "k-sorted elements sorted in " + averageTime + " ms (avg)";
    }
}
