package sortings.list;

import sortings.SortListDefault;
import structures.list.List;

public class CountingSort extends SortListDefault
{
    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public CountingSort(int lenght)
    {
        super(lenght);
    }

    // _______________________________ //
    // ********** Operações ********** //

    public void sort()
    {
        List list = getList();

        int max = list.max();
        int len = list.getLenght();
        int[] frequency = new int[max + 1];

        list.show("Antes:\t");

        for (int i = 0; i < len;  i++)
            frequency[list.getByKey(i)]++;

        for (int i = 1; i < frequency.length; i++)
            frequency[i] += frequency[i-1];

        List out = list.getCopy();

        for (int i = len - 1; i >= 0; i--)
        {
            int value = list.getByKey(i);
            frequency[value]--;
            int position = frequency[value];
            out.setByKey(position, value);
        }

        out.show("Depois:\t");
    }
}