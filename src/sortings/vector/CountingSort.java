package sortings.vector;

import sortings.SortVectorDefault;

public class CountingSort extends SortVectorDefault
{
    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public CountingSort(int lenght)
    {
        super(lenght);
    }


    // _______________________________ //
    // ********** Operações ********** //

    public void sort()
    {
        int max = max();
        int len = getVector().length;
        int[] vector = getVector();

        show("Antes:\t");

        int[] frequency = new int[max + 1];

        for (int i = 0; i <  len; i++)
            frequency[vector[i]]++;

        for (int i = 1; i <  frequency.length; i++)
            frequency[i] += frequency[i - 1];

        int[] out = new int[len];

        for (int i = len - 1; i >= 0; i--)
        {
            int value = vector[i];
            int position = frequency[value] - 1;
            out[position] = value;
            frequency[value]--;
        }

        copy(vector, out);

        show("Depois:\t");
    }
}
