package sortings;

import structures.list.List;
import structures.list.Node;

import java.util.Random;

public abstract class SortVectorDefault
{
    // _________________________________ //
    // ********** Atributo(s) ********** //

    int[] vector;


    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public int[] getVector() { return vector; }
    public void setVector(int[] vector) { this.vector = vector; }


    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public SortVectorDefault(int lenght)
    {
        this.vector = new int[lenght];
        getRandomValues(vector, lenght);
    }


    // _______________________________ //
    // ********** Operações ********** //

    private void getRandomValues(int[] vector, int lenght)
    {
        Random random = new Random();

        for (int i = 0; i < lenght; i++)
            vector[i] = random.nextInt(10);
    }

    public void replace(int i, int j)
    {
        int aux = vector[i];
        vector[i] = vector[j];
        vector[j] = aux;
    }

    public void show()
    {
        int i;

        System.out.printf("[");

        for (i = 0; i < vector.length; i++)
            System.out.printf("[" + vector[i] + "]");

        System.out.printf("]");

        System.out.println();
    }

    public void show(String title)
    {
        System.out.printf(title + "\t");
        show();
    }

    public int max()
    {
        int maior = 0;

        for (int i = 0; i < vector.length; i++)
            if (vector[i] > maior)
                maior = vector[i];

        return maior;
    }

    public void copy(int[] target, int[] source)
    {
        for (int i = 0; i < source.length; i++)
            target[i] = source[i];
    }
}