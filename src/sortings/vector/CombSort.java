package sortings.vector;

import sortings.SortVectorDefault;

public class CombSort extends SortVectorDefault
{
    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public CombSort(int lenght)
    {
        super(lenght);
    }

    // _______________________________ //
    // ********** Operações ********** //

    public void sort()
    {
        int[] vector = getVector();
        int lenght = vector.length;
        int gap = lenght;

        double factor = 1.3;

        boolean trocou = true;

        show("Antes:\t");

        while (gap > 1 && trocou == true)
        {
            gap = (int) (gap / factor);

            if (gap < 1)
                gap = 1;

            trocou = false;

            for (int i = 0; i + gap < lenght; i++)
                if (vector[i] > vector[i + gap])
                {
                    replace(i, i + gap);
                    trocou = true;
                }
        }

        show("Depois:\t");
    }
}
