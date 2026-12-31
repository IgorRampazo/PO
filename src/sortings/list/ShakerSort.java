package sortings.list;

import sortings.SortListDefault;
import structures.list.List;
import structures.list.Node;

public class ShakerSort extends SortListDefault
{
    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public ShakerSort(int lenght)
    {
        super(lenght);
    }

    // _______________________________ //
    // ********** Operações ********** //

    public void sort()
    {
        List list = getList();

        Node start = list.getStart();
        Node end = list.getEnd();

        list.show("Antes:\t");

        while (start != end)
        {
            for (Node aux = start; aux != end; aux = aux.getNext())
                if (aux.getValue() > aux.getNext().getValue())
                    replace(aux, aux.getNext());

            end = end.getPrev();

            if (start != end)
            {
                for (Node aux = end; aux != start; aux = aux.getPrev())
                    if (aux.getValue() < aux.getPrev().getValue())
                        replace(aux, aux.getPrev());

                start = start.getNext();
            }
        }

        list.show("Depois:\t");
    }
}