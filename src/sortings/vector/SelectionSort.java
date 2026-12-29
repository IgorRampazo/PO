package sortings.vector;

import sortings.SortVectorDefault;

public class SelectionSort extends SortVectorDefault
{
    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public SelectionSort(int lenght)
    {
        super(lenght);
    }


    // _______________________________ //
    // ********** Operações ********** //

    public int getMin(int start, int end)
    {
        int min = start;
        int[] vector = getVector();

        for (int i = start; i < end; i++)
            if (vector[i] < vector[min])
                min = i;

        return min;
    }

    public void sort()
    {
        int lenght = getVector().length;

        show("Antes");

        for (int i = 0; i < lenght; i++)
        {
            int min = getMin(i, lenght);
            replace(i, min);
        }

        show("Depois");
    }
}
