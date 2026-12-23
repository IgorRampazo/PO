package sortings.file;

import sortings.SortFileDefault;
import structures.file.File;

import java.util.Scanner;

public class BubbleSort extends SortFileDefault
{
    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public BubbleSort(String filename, int lenght)
    {
        super(filename, lenght);
    }

    // _______________________________ //
    // ********** Operações ********** //

    public void sort()
    {
        File aux = getFile();
        int n = aux.size();
        boolean trocou = true;

        aux.show("Antes:\t");

        for (int i = 0; i < n - 1 && trocou; i++)
        {
            trocou = false;

            for (int j = 0; j < n - 1 - i; j++)
            {
                if (aux.read(j + 1) < aux.read(j))
                {
                    aux.replace(j, j + 1);
                    trocou = true;
                }
            }
        }

        aux.show("Depois:\t");
        aux.closeRequest();
    }
}