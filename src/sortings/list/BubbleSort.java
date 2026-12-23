package sortings.list;

import sortings.SortListDefault;
import structures.list.Node;

public class BubbleSort extends SortListDefault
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
        Node aux = getList().getStart();
        Node i, j, k;

        getList().show("Antes:\t");

        for (i = aux; i.getNext() != null; i = i.getNext())
            for (j = aux; j.getNext() != null; j = j.getNext())
                if (j.getNext().getValue() < j.getValue())
                    replace(j.getNext(), j);

        getList().show("Depois:\t");
    }
}