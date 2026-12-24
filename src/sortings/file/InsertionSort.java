package sortings.file;

import sortings.SortFileDefault;
import structures.file.File;

import java.util.Scanner;

public class InsertionSort extends SortFileDefault
{
    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public InsertionSort(String filename)
    {
        super(filename, 0);
    }


    // _______________________________ //
    // ********** Operações ********** //

    public void sort()
    {
        Scanner scanner = new Scanner(System.in);
        File aux = getFile();
        int value = 0;

        while (value >= 0)
        {
            aux.show("Antes");

            value = scanner.nextInt();

            int n = aux.size();
            int i = 0;

            while (i < n && value > aux.read(i))
                i++;

            int cur = value;

            while (i < n)
            {
                int next = aux.read(i);
                aux.write(i, cur);
                cur = next;
                i++;
            }

            aux.write(cur);

            aux.show("Depois");
        }

        aux.closeRequest();
    }
}