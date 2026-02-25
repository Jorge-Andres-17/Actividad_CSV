import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LeeCSV {
    public static void main(String[] args) {
        String rutaArchivo = "datos.csv";

        int estudiantesConNotaAlta = 0;
        int totalEstudiantes = 0;
        int sumaEdades = 0;
        boolean primeraLinea = true;

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {

                //ignora la primer fila
                if (primeraLinea) {
                    primeraLinea = false;
                    continue;
                }

                String[] columnas = linea.split(",");

                int edad = Integer.parseInt(columnas[1].trim());
                double nota = Double.parseDouble(columnas[2].trim());

                // estudiantes con nota igual o mayor a noventa
                if (nota >= 90) {
                    estudiantesConNotaAlta++;
                }

                // promedio de edad
                sumaEdades += edad;
                totalEstudiantes++;

                // Imprime cada fil
                for (String celda : columnas) {
                    System.out.print(celda + "\t");
                }
                System.out.println();
            }

            // Resultados
            System.out.println("\n RESULTADOS ");
            System.out.println("Estudiantes con nota >= 90: " + estudiantesConNotaAlta);
            System.out.println("Promedio de edad: " + (double) sumaEdades / totalEstudiantes);

        } catch (IOException e) {
            System.out.println("Error al leer el archivo CSV: " + e.getMessage());
        }
    }
}