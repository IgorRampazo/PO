
import sortings.list.*;

void main()
{
    Scanner scanner = new Scanner(System.in);
    String folder = "sort_files/";

    new File(folder).mkdirs();

    int mode;

    do
    {
        System.out.println("\n$ ********** Ordenações ********** $\n");
        System.out.print("(1) Lista / (2) Arquivo / (3) Vetor / (0) Sair: ");

        mode = scanner.nextInt();

        switch (mode)
        {
            case 1 -> listMenu(scanner);
            case 2 -> fileMenu(scanner, folder);
            case 3 -> vectorMenu(scanner);
        }

    } while (mode != 0);
}

void listMenu(Scanner scanner)
{
    int option;

    do
    {
        option = getMenu(scanner, "Lista");

        switch (option)
        {
            case 1 -> new BubbleSort(10).sort();
            case 2 -> new SelectionSort(10).sort();
            case 3 -> new InsertionSort().sort();
            case 4 -> new CountingSort(10).sort();
            case 5 -> new ShakerSort(10).sort();
            case 6 -> new CombSort(10).sort();
        }

    } while (option != 0);
}

void fileMenu(Scanner scanner, String folder)
{
    int option;

    do
    {
        option = getMenu(scanner, "Arquivo");

        switch (option)
        {
            case 1 -> new sortings.file.BubbleSort(folder + "bubble_sort", 10).sort();
            case 2 -> new sortings.file.SelectionSort(folder + "selection_sort", 10).sort();
            case 3 -> new sortings.file.InsertionSort(folder + "insertion_sort").sort();
            case 4 -> new sortings.file.CountingSort(folder + "counting_sort", 10).sort();
            case 5 -> new sortings.file.ShakerSort(folder + "shaker_sort", 10).sort();
            case 6 -> new sortings.file.ShakerSort(folder + "comb_sort", 10).sort();
        }

    } while (option != 0);
}

void vectorMenu(Scanner scanner)
{
    int option;

    do
    {
        option = getMenu(scanner, "Vetor");

        switch (option)
        {
            case 1 -> new sortings.vector.BubbleSort(10).sort();
            case 2 -> new sortings.vector.SelectionSort(10).sort();
            case 3 -> new sortings.vector.InsertionSort(10).sort();
            case 4 -> new sortings.vector.CountingSort(10).sort();
            case 5 -> new sortings.vector.ShakerSort(10).sort();
            case 6 -> new sortings.vector.CombSort(10).sort();
        }

    } while (option != 0);
}

int getMenu(Scanner scanner, String title)
{
    System.out.print("\033[H\033[2J");

    System.out.flush();

    System.out.println("\n******** " + title + " ********\n");

    System.out.println("(1) - Bubble Sort");
    System.out.println("(2) - Selection Sort");
    System.out.println("(3) - Insertion Sort");
    System.out.println("(4) - Counting Sort");
    System.out.println("(5) - Shaker Sort");
    System.out.println("(6) - Comb Sort");
    System.out.println("(0) - Voltar...");

    System.out.print(": ");

    return scanner.nextInt();
}