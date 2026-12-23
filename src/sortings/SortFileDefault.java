package sortings;

import structures.file.File;

import java.util.Random;

public abstract class SortFileDefault
{
    // _________________________________ //
    // ********** Atributo(s) ********** //

    private File file;


    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public SortFileDefault(String filename, int lenght)
    {
        this.file = new File(filename);
        getRandomValues(file, lenght);
    }


    // ___________________________________________ //
    // ********** Getter(s) & Setter(s) ********** //

    public File getFile() { return file; }
    public void setFile(File file) { this.file = file; }


    // _______________________________ //
    // ********** Operações ********** //

    private void getRandomValues(File file, int lenght)
    {
        Random random = new Random();

        for (int i = 0; i < lenght; i++)
            file.write(random.nextInt(0, 10));
    }
}