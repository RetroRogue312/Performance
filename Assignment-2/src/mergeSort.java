public class mergeSort implements sortingAlgorithm
{
    @Override
    public int[] sorty(int[] input) {
        MergeSort(input, 0, input.length - 1);
        return input;
    }

    private void merge(int[] input, int lFirst, int lLast, int rLast)
    {
        int size = rLast - lFirst + 1;
        int[] nums = new int[size];
        int pos = 0;
        int left = lFirst;
        int right = lLast + 1;
        while (left <= lLast && right <= rLast)
        {
            if (input[left] <= input[right])
                nums[pos++] = input[left++];
            else
                nums[pos++] = input[right++];

        }
        while (left <= lLast)
        {
            nums[pos++] = input[left++];
        }
        while (right <= rLast)
        {
            nums[pos++] = input[right++];
        }
        for (pos = 0; pos < size; pos++)
        {
            input[lFirst + pos] = nums[pos];
        }
    }
    private void MergeSort(int[] input, int start, int end)
    {
        if (start < end)
        {
            int mid = (start + end)/2;
            MergeSort(input, start, mid);
            MergeSort(input, mid + 1, end);
            merge(input, start, mid, end);
        }
    }

}
