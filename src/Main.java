import sortings.list.BubbleSort;
import sortings.list.InsertionSort;
import sortings.list.SelectionSort;

void main()
{
    final String folder = "sort_files/";
    java.io.File dir = new java.io.File(folder);

    if (!dir.exists())
        dir.mkdir();


    System.out.println("\n***** Lista *****\n");

    System.out.println("\n * Bubble Sort");

    BubbleSort bubbleSortList = new BubbleSort(10);
    bubbleSortList.sort();

    System.out.println("\n * Selection Sort");

    SelectionSort selectionSort = new SelectionSort(10);
    selectionSort.sort();

    System.out.println("\n * Insertion Sort");

    InsertionSort insertionSort = new InsertionSort();
    insertionSort.sort();

    System.out.println("\n***** Arquivo *****\n");

    sortings.file.BubbleSort bubbleSortFile = new sortings.file.BubbleSort(folder + "bubble_sort", 10);
    bubbleSortFile.sort();
}