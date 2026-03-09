package com.mycompany.tareametodosjava_promedionotas;

public class TareaMetodosJava_PromedioNotas {

    public static void main(String[] args) {
        // Datos de prueba
        double nota1 = 8.5;
        double nota2 = 9.0;
        
        // 5. Llamada al método y muestra en consola
        double promedioFinal = calcularPromedio(nota1, nota2);
        
        System.out.println("El promedio del estudiante es: " + promedioFinal);
    }

    // 1. Declaración del método
    // 2. Parámetros: recibe las dos notas
    public static double calcularPromedio(double n1, double n2) {
        // 3. Cálculo: suma de notas dividida por la cantidad
        double promedio = (n1 + n2) / 2;
        
        // 4. Retorno del resultado
        return promedio;
    }
}
