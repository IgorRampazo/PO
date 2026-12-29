package sortings.vector;

import sortings.SortVectorDefault;

public class BubbleSort extends SortVectorDefault
{
    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public BubbleSort(int lenght)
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

        for (i = 0; i < lenght; i++)
            for (j = 0; j < lenght - 1; j++)
                if (vector[j + 1] < vector[j])
                    replace(j, j + 1);


        show("Depois");
    }
}