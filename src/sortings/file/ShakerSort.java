package sortings.file;

import sortings.SortFileDefault;
import structures.file.File;

public class ShakerSort extends SortFileDefault
{
    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public ShakerSort(String filename, int lenght)
    {
        super(filename, lenght);
    }

    // _______________________________ //
    // ********** Operações ********** //

    public void sort()
    {
        File file = getFile();

        int start = 0;
        int end = file.size() - 1;

        file.show("Antes:\t");

        while (start != end)
        {
            for (int i = start; i != end; i++)
                if (file.read(i) > file.read(i + 1))
                    file.replace(i, i + 1);

            end--;

            if (start != end)
            {
                for (int i = end; i != start; i--)
                    if (file.read(i) < file.read(i - 1))
                        file.replace(i, i - 1);

                start++;
            }
        }

        file.show("Depois:\t");
        file.clear();
    }
}