package sortings.file;

import sortings.SortFileDefault;
import structures.file.File;

public class SelectionSort extends SortFileDefault
{
    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public SelectionSort(String filename, int lenght)
    {
        super(filename, lenght);
    }

    // _______________________________ //
    // ********** Operações ********** //

    public void sort()
    {
        File aux = getFile();
        int n = aux.size(), menor;

        aux.show("Antes:\t");

        for (int i = 0; i < n; i++)
        {
            menor = i;

            for (int j = i; j < n; j++)
                if (aux.read(j) < aux.read(menor))
                    menor = j;

            aux.replace(menor, i);
        }

        aux.show("Depois:\t");
        aux.closeRequest();
    }
}