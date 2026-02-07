import java.util.Random;

public class Tester
{
    private sortingAlgorithm sa;
    private Random rng;
    public Tester(sortingAlgorithm sa)
    {
        this.sa = sa;
        this.rng = new Random();
    }

    public double singleTest(int size)
    {
        int[] array = new int[size];

        for (int i = 0; i < size; i++)
            array[i] = rng.nextInt(1000);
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

        return size + " elements sorted in " + averageTime + " ms (avg)";
    }
}
