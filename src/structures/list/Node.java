package structures.list;

public class Node
{
    // _________________________________ //
    // ********** Atributo(s) ********** //

    private Node next, prev;
    int value;


    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public Node(int value)
    {
        this.value = value;
    }


    // ___________________________________________ //
    // ********** Getter(s) & Setter(s) ********** //

    public Node getNext() { return next; }
    public void setNext(Node next) { this.next = next; }

    public Node getPrev() { return prev; }
    public void setPrev(Node prev) { this.prev = prev; }

    public void setPrevNext(Node prev, Node next) { this.prev = prev; this.next = next; }

    public int getValue() { return value; }
    public void setValue(int value) { this.value = value; }
}