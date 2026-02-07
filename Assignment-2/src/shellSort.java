public class shellSort implements sortingAlgorithm
{
    @Override
    public int[] sorty(int[] input) {
        int size = input.length;
        int[] gaps = {size/2, size/4, size/8, 1};
        ShellSort(input,gaps);
        return input;

    }
    public void InsertionSortIL(int[] input, int start, int gap)
    {
        for (int i = start + gap; i < input.length; i += gap)
        {
            int j = i;
            while (j - gap >= start && input[j] < input[j - gap])
            {
                int temp = input[j];
                input[j] = input[j - gap];
                input[j - gap] = temp;
                j -= gap;
            }
        }
    }
    public void ShellSort(int[] input, int[] gapVals)
    {
        for (int g = 0; g < gapVals.length; g++)
            for (int i = 0; i < gapVals[g]; i++)
                InsertionSortIL(input, i, gapVals[g]);
    }
}
