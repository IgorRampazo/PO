package sortings.file;

import sortings.SortFileDefault;
import structures.file.File;

public class CombSort extends SortFileDefault
{
    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public CombSort(String filename, int lenght)
    {
        super(filename, lenght);
    }

    // _______________________________ //
    // ********** Operações ********** //

    public void sort()
    {
        File file = getFile();

        int lenght = file.size();
        int gap = lenght;

        double factor = 1.3;
        boolean trocou = true;

        file.show("Antes:\t");

        while (gap > 1 && trocou)
        {
            gap = (int) (gap / factor);

            if (gap < 1)
                gap = 1;

            trocou = false;

            for (int i = 0; i + gap < lenght; i++)
                if (file.read(i) > file.read(i + gap))
                {
                    file.replace(i, i + gap);
                    trocou = true;
                }
        }

        file.show("Depois:\t");
        file.clear();
    }
}