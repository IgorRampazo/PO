package sortings.file;

import sortings.SortFileDefault;
import structures.file.File;

public class CountingSort extends SortFileDefault
{
    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public CountingSort(String filename, int lenght)
    {
        super(filename, lenght);
    }

    // _______________________________ //
    // ********** Operações ********** //

    public void sort()
    {
        File file = getFile();

        int max = file.max();
        int len = file.size();

        file.show("Depois:\t");

        int[] frequency = new int[max + 1];

        for (int i = 0; i < len; i++)
            frequency[file.read(i)]++;

        for (int i = 1; i < frequency.length; i++)
            frequency[i] += frequency[i - 1];

        int[] out = new int[len];

        for (int i = len - 1; i >= 0; i--)
        {
            int value = file.read(i);
            int position = frequency[value] - 1;
            out[position] = value;
            frequency[value]--;
        }

        for (int i = 0; i < len; i++)
            file.write(i, out[i]);

        file.show("Depois:\t");
        file.clear();
    }
}