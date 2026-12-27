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
}