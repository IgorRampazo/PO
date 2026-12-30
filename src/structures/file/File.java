
package structures.file;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class File
{
    // _________________________________ //
    // ********** Atributo(s) ********** //

    private final Path file;


    // ____________________________________ //
    // ********** Construtor(es) ********** //

    public File(String filename)
    {
        file = Path.of(filename);

        try
        {
            if (!Files.exists(file))
                Files.createFile(file);
        }
        catch (IOException e)
        {
            throw new UncheckedIOException(e);
        }
    }


    // _______________________________ //
    // ********** Operações ********** //

    public void write(int value)
    {
        write(size(), value);
    }

    public void write(int pos, int value)
    {
        List<String> lines = readLines();
        check(pos, lines.size() + 1);

        if (pos == lines.size())
            lines.add(String.valueOf(value));
        else
            lines.set(pos, String.valueOf(value));

        save(lines);
    }

    public int read(int pos)
    {
        List<String> lines = readLines();
        check(pos, lines.size());

        return Integer.parseInt(lines.get(pos));
    }

    public void replace(int i, int j)
    {
        int a = read(i);
        int b = read(j);

        write(i, b);
        write(j, a);
    }

    public int size()
    {
        return readLines().size();
    }

    public boolean isEmpty()
    {
        return size() == 0;
    }

    public void show(String titulo)
    {
        System.out.print(titulo + "\t" + "[");

        for (int i = 0; i < size(); i++)
            System.out.print("[" + read(i) + "]");

        System.out.println("]");
    }

    public void close()
    {
    }

    private List<String> readLines()
    {
        try
        {
            return new ArrayList<>(
                    Files.readAllLines(file, StandardCharsets.UTF_8)
            );
        }
        catch (IOException e)
        {
            throw new UncheckedIOException(e);
        }
    }

    private void save(List<String> lines)
    {
        try
        {
            Files.write(file, lines, StandardCharsets.UTF_8);
        }
        catch (IOException e)
        {
            throw new UncheckedIOException(e);
        }
    }

    private void check(int pos, int limite)
    {
        if (pos < 0 || pos >= limite)
            throw new IndexOutOfBoundsException("Posição inválida: " + pos);
    }

    public void clear()
    {
        save(List.of());
    }

    public void closeRequest()
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nApagar o arquivo? (> 0 = Sim / <= 0 = Não): ");

        if (scanner.nextInt() > 0)
            clear();
    }

    public int max()
    {
        int maior = 0;

        for (int i = 0; i < size(); i++)
            if (read(i) > maior)
                maior = read(i);

        return maior;
    }
}