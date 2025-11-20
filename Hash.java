import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

public class Hash {

    // Cuenta el número de líneas que tiene un archivo
    int countFileLines(String fileName) {
        File file;
        FileReader reader;
        BufferedReader bufer;
        int numLines = 0;

        try {
            file = new File("C:\\archivos\\" + fileName);
            reader = new FileReader(file);
            bufer = new BufferedReader(reader);
            while ((bufer.readLine()) != null) {
                numLines++;
            }
            reader.close();
        } catch (Exception e) {
            System.out.println("Error al leer el archivo: " + e.toString());
        }
        return numLines;
    }

    // Lee un archivo de texto con datos tipo String y almacenarlo en un arreglo
    public String[] fileToStringArray(String fileName) {
        File file;
        FileReader reader;
        BufferedReader bufer;
        String linea;
        String[] array = null;
        int i = 0;
        int t;
        try {
            t = countFileLines(fileName);
            array = new String[t];
            file = new File("C:\\archivos\\" + fileName);
            reader = new FileReader(file);
            bufer = new BufferedReader(reader);
            while ((linea = bufer.readLine()) != null) {
                array[i] = linea;
                i++;
            }
            reader.close();
        } catch (Exception e) {
            System.out.println("Error al leer el archivo: " + e.toString());
        }
        return array;
    }

    // Crear un archivo con información de un arreglo de Strings
    public void writeStringArrayToFile(String fileName, String[] array) {
        FileWriter file;
        PrintWriter writer;
        try {
            file = new FileWriter("c:\\archivos\\" + fileName);
            writer = new PrintWriter(file);
            for (String unDato : array)
                writer.println(unDato);
            file.close();
        } catch (Exception e) {
            System.out.println("Error al crear el archivo: " + e.toString());
        }
    }

    // Método para leer entrada del usuario
    public String readUserInput() {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String input = "";
        try {
            input = reader.readLine();
        } catch (IOException e) {
            System.out.println("Error al leer la entrada: " + e.toString());
        }
        return input;
    }

    // Función hash para obtener el índice basado en la primera letra
    private int hashFunction(String name) {
        if (name == null || name.isEmpty()) return 0;
        char firstChar = Character.toUpperCase(name.charAt(0));
        return firstChar - 'A'; // A=0, B=1, ..., Z=25
    }

    // Algoritmo de ordenación con tabla hash
    public String[] hashSort(String[] names) {
        if (names.length == 0) return names;

        // Crear tabla hash con 26 buckets (A-Z)
        LinkedList<String>[] hashTable = new LinkedList[26];
        for (int i = 0; i < 26; i++) {
            hashTable[i] = new LinkedList<>();
        }

        // Insertar nombres en la tabla hash
        for (String name : names) {
            if (name != null && !name.isEmpty()) {
                int index = hashFunction(name);
                hashTable[index].add(name);
            }
        }

        // Ordenar cada bucket individualmente
        for (int i = 0; i < 26; i++) {
            Collections.sort(hashTable[i]);
        }

        // Recolectar nombres ordenados de la tabla hash
        ArrayList<String> sortedList = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            sortedList.addAll(hashTable[i]);
        }

        // Convertir de ArrayList a Array
        return sortedList.toArray(new String[0]);
    }

    // Método para leer archivo, ordenarlo con Hash Sort y guardar resultado
    public void sortFileWithHashSort(String inputFile, String outputFile) {
        try {
            // Leer el archivo de entrada
            String[] array = fileToStringArray(inputFile);
            
            // Aplicar Hash Sort
            String[] sortedArray = hashSort(array);
            
            // Guardar el resultado
            writeStringArrayToFile(outputFile, sortedArray);
            
        } catch (Exception e) {
            System.out.println("Error durante el ordenamiento: " + e.toString());
        }
    }

    // Método para mostrar información de la tabla hash (para debugging)
    public void showHashTableInfo(String[] names) {
        LinkedList<String>[] hashTable = new LinkedList[26];
        for (int i = 0; i < 26; i++) {
            hashTable[i] = new LinkedList<>();
        }

        for (String name : names) {
            if (name != null && !name.isEmpty()) {
                int index = hashFunction(name);
                hashTable[index].add(name);
            }
        }

    }

    // Método main para probar la funcionalidad
    public static void main(String[] args) {
        Hash files = new Hash();
        
        // Pedir archivo de entrada
        System.out.print("Ingrese el nombre del archivo con nombres: ");
        String archivoEntrada = files.readUserInput();
        
        // Pedir archivo de salida
        System.out.print("Ingrese el nombre del archivo resultado: ");
        String archivoSalida = files.readUserInput();

        // Mostrar información de distribución
        String[] nombres = files.fileToStringArray(archivoEntrada);
        files.showHashTableInfo(nombres);
        
        files.sortFileWithHashSort(archivoEntrada, archivoSalida);
        
        System.out.println("Proceso de ordenamiento completado!");
    }
}