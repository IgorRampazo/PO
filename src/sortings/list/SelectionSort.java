package sortings.list;

import sortings.SortListDefault;
import structures.list.Node;

public class SelectionSort extends SortListDefault
{
    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public SelectionSort(int lenght)
    {
        super(lenght);
    }

    // _______________________________ //
    // ********** Operações ********** //

    public void sort()
    {
        Node i, j, menor;

        getList().show("Antes:\t");

        for (i = getList().getStart(); i.getNext() != null; i = i.getNext())
        {
            menor = i;

            for (j = i; j != null; j = j.getNext())
                if (j.getValue() < menor.getValue())
                    menor = j;

            replace(i, menor);
        }


        getList().show("Depois:\t");
    }
}