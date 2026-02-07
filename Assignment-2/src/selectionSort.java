public class selectionSort implements sortingAlgorithm
{
    @Override
    public int[] sorty(int[] input)
    {
        for (int i = 0; i < input.length; i++)
        {
            int smallest = i;
            for (int j = i + 1; j < input.length;j++)
            {
                if (input[j] < input[smallest])
                {
                    smallest = j;
                }
            }
            int temp = input[i];
            input[i] = input[smallest];
            input[smallest] = temp;
        }
        return input;
    }
}
