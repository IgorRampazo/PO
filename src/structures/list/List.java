package structures.list;

public class List
{
    // _________________________________ //
    // ********** Atributo(s) ********** //

    private Node start, end;
    private int lenght;


    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public List()
    {
        this.start = this.end = null;
        this.lenght = 0;
    }

    public List(Node start)
    {
        this.start = this.end = start;
        if (start == null)
            return;

        start.setPrev(null);
        lenght = 1;
        while (end.getNext() != null)
        {
            end.getNext().setPrev(end);
            end = end.getNext();
            lenght++;
        }
    }


    // ___________________________________________ //
    // ********** Getter(s) & Setter(s) ********** //


    public Node getStart() { return start; }
    public void setStart(Node start) { this.start = start; }

    public Node getEnd() { return end; }
    public void setEnd(Node end) { this.end = end; }

    public int getLenght() { return lenght; }
    public void setLenght(int lenght) { this.lenght = lenght; }


    // _______________________________ //
    // ********** Operações ********** //

    public boolean isEmpty()
    {
        return start == null;
    }

    public void add(int value)
    {
        Node node = new Node(value);

        if (isEmpty())
            start = end = node;
        else
        {
            end.setNext(node);
            node.setPrev(end);
            end = node;
        }
        lenght++;
    }

    public Node remove()
    {
        return removeByKey(lenght - 1);
    }

    public Node removeByKey(int key)
    {
        if (key >= lenght || key < 0)
            return null;
        else
        {
            Node aux = start;
            for (int i = 0; i < key; i++)
                aux = aux.getNext();

            Node prev = aux.getPrev();
            Node next = aux.getNext();

            if (prev == null)
                start = next;
            else
                prev.setNext(next);

            if (next == null)
                end = prev;
            else
                next.setPrev(prev);

            aux.setPrev(null);
            aux.setNext(null);

            lenght--;

            return aux;
        }
    }

    public void show()
    {
        System.out.printf("[");
        for (Node aux = start; aux != null; aux = aux.getNext())
            System.out.printf("[" + aux.getValue() + "]");

        System.out.printf("]");

        System.out.println();
    }

    public void show(String title)
    {
        System.out.printf(title + "\t");
        show();
    }
}