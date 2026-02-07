public class quickSort implements sortingAlgorithm
{
    @Override
    public int[] sorty(int[] input) {
        QuickSort(input, 0, input.length - 1);
        return input;
    }
    public int partition(int[] input, int low, int high)
    {
        int midpoint = low + (high - low)/2;
        int pivot = input[midpoint];

        boolean done = false;
        while (!done)
        {
            while(input[low] < pivot)
                low++;
            while(pivot < input[high])
                high--;
            if (low >= high)
                done = true;
            else
            {
                int temp = input[low];
                input[low] = input[high];
                input[high] = temp;

                low++;
                high--;
            }
        }
        return high;
    }
    public void QuickSort(int[] input, int low, int high)
    {
        if (high <= low)
            return;

        int lowEnd = partition(input, low, high);
        QuickSort(input, low, lowEnd);
        QuickSort(input, lowEnd + 1, high);
    }
}
