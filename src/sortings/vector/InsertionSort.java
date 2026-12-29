package sortings.vector;

import sortings.SortVectorDefault;

public class InsertionSort extends SortVectorDefault
{
    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public InsertionSort(int lenght)
    {
        super(lenght);
    }


    // _______________________________ //
    // ********** Operações ********** //

    public void sort()
    {
        int[] vector = getVector();
        int lenght = vector.length;
        int i, j;

        show("Antes");

        for (i = 1; i < lenght; i++)
        {
            j = i;

            while (j > 0 && vector[j - 1] > vector[j])
            {
                replace(j - 1, j);
                j--;
            }
        }

        show("Depois");
    }
}