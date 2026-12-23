package sortings.list;

import sortings.SortListDefault;
import structures.list.Node;

import java.util.Scanner;

public class InsertionSort extends SortListDefault
{
    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public InsertionSort()
    {
        super(0);
    }

    // _______________________________ //
    // ********** Operações ********** //

    public void sort()
    {
        Node i, ant, cur, aux;
        int value;
        Scanner scanner = new Scanner(System.in);

        value = scanner.nextInt();

        while (value >= 0)
        {
            getList().show("Antes:\t");

            ant = null;
            cur = getList().getStart();

            while (cur != null && value > cur.getValue())
            {
                ant = cur;
                cur = cur.getNext();
            }

            Node novo = new Node(value);

            if (getList().isEmpty())
                getList().add(value);
            else if (cur == null)
            {
                ant.setNext(novo);
                novo.setPrev(ant);
                getList().setEnd(novo);
            }
            else if (cur.getPrev() == null)
            {
                novo.setPrevNext(ant, cur);
                cur.setPrev(novo);
                getList().setStart(novo);
            }
            else
            {
                ant.setNext(novo);
                cur.setPrev(novo);
                novo.setPrevNext(ant, cur);
            }


            getList().show("Depois:\t");

            value = scanner.nextInt();
        }
    }
}
