package sortings.list;

import sortings.SortListDefault;
import structures.list.List;

public class CombSort extends SortListDefault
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
        List list = getList();

        int lenght = list.getLenght();
        int gap = lenght;
        double factor = 1.3;

        boolean trocou = true;

        list.show("Antes:\t");

        while (gap > 1 && trocou)
        {
            gap = (int) (gap / factor);

            if (gap < 1)
                gap = 1;

            trocou = false;

            for (int i = 0; i + gap < lenght; i++)
                if (list.getByKey(i) > list.getByKey(i + gap))
                {
                    replace(list.getNodeByKey(i), list.getNodeByKey(i + gap));
                    trocou = true;
                }
        }

        list.show("Depois:\t");
    }
}