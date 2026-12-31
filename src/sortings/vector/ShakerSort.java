package sortings.vector;

import sortings.SortVectorDefault;

public class ShakerSort extends SortVectorDefault
{
    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public ShakerSort(int lenght)
    {
        super(lenght);
    }

    // _______________________________ //
    // ********** Operações ********** //

    public void sort()
    {
        int[] vector = getVector();

        int start = 0;
        int end = vector.length - 1;

        show("Antes:\t");

        while (start != end)
        {
            for (int i = start; i != end; i++)
                if (vector[i] > vector[i + 1])
                    replace(i, i + 1);

            end--;

            if (start != end)
            {
                for (int i = end; i != start; i--)
                    if (vector[i] < vector[i - 1])
                        replace(i, i - 1);

                start++;
            }
        }

        show("Depois:\t");
    }
}
