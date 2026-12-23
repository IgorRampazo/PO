package sortings;

import structures.list.List;
import structures.list.Node;

import java.util.Random;

public abstract class SortListDefault
{
    // _________________________________ //
    // ********** Atributo(s) ********** //

    private List list;


    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public SortListDefault(int lenght)
    {
        this.list = new List();
        getRandomValues(list, lenght);
    }


    // ___________________________________________ //
    // ********** Getter(s) & Setter(s) ********** //

    public List getList() { return list; }
    public void setList(List list) { this.list = list; }


    // _______________________________ //
    // ********** Operações ********** //

    private void getRandomValues(List list, int lenght)
    {
        Random random = new Random();

        for (int i = 0; i < lenght; i++)
            list.add(random.nextInt(10));
    }

    //    public void replace(Node source, Node target)
//    {
//        Node aux_prev = source.getPrev();
//        Node aux_next = source.getNext();
//
//        source.setPrev(target.getPrev());
//        source.setPrev(target.getNext());
//
//        target.setPrev(aux_prev);
//        target.setPrev(aux_next);
//    }

    public void replace(Node source, Node target)
    {
        int aux = source.getValue();
        source.setValue(target.getValue());
        target.setValue(aux);
    }
}