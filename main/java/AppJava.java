import java.util.Arrays;
import java.util.ArrayList;

public class AppJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("HOLA MUNDOOOOOOOO DESDE JAVA!!!!");
			
		int a = 4;
		int b = 8;
		int multiplicacion = a * b;
		System.out.println("Resultado: " + multiplicacion);
		
		// ¿Cómo se declara un arreglo en Java?
		// Para declarar un arreglo se debe especificar el tipo de dato seguido de corchetes y el nombre de la variable.
		// Es necesario definir su tamaño usando el operador new.
		// Ejemplos: 
		//Declarar primero y luego inicializar con tamaño.
		int[] numeros;
		numeros = new int[4];
		// Declarar e inicializar con valores directamente
		int[] numero = {25, 50, 30, 40};
		
		// Métodos y utilidades principales para arreglos
		// La clase java.util.Arrays es una utilidad fundamental que proporciona métodos estaticos para manipular, ordenar, buscar y comparar arreglos arrayde manera eficiente:
		// Arrays.sort() : ordena los elementos de un arreglo en orden ascendente
		System.out.println("Arrays.sort(): ");
		int[] valores = {5, 2, 8, 1};
		Arrays.sort(valores); 
		System.out.println(Arrays.toString(valores));
		
		//Arrays.binarySearch() : Busca un elemento dentro de un arreglo ordenado usando binaria. Devuelve el índice del elemento si lo encuentra
		int[] numbinary = {1, 2, 5, 8};
		int posicion = Arrays.binarySearch(numbinary, 8);
		System.out.println(posicion); 
		
		//Arrays.copyOf() : Copia un arreglo en otro nuevo, indicando el nuevo tamaño, si el tamaño es mayor los espacios se llenan con valores por defecto
		System.out.println("Arrays.copyOf(): ");
		int[]original = {10, 20, 30}; 
		int[]copia = Arrays.copyOf(original, 5);
		System.out.println(Arrays.toString(copia)); 
		
		//Arrays.fill() : Llena todo el arreglo con valor especifico
		System.out.println("Arrays.fill(): ");
		int[] numfill = new int[4];
		Arrays.fill(numfill, 12);
		System.out.println(Arrays.toString(numfill));
		
		//Arrays.equals() :  Compara si dos arreglos tienen los mismos elementos en el mismo orden.
		System.out.println("Arrays.equals()");
		int[] x = {4, 5, 6};
		int[] y = {4, 5, 6};
		System.out.println(Arrays.equals(x,  y));
		
		// Arrays.toString() : Convierte el arreglo en una cadena legible
		System.out.println("Arrays.toString(): ");
		int[] arregloCadena = {12, 24, 78};
		System.out.println(Arrays.toString(arregloCadena));
		
		//Arrays.stream() : convierte el arreglo en un Stream para usar programacion funcional
		System.out.println("Arrays.stream: ");
		int[] arregloStream = {10, 20, 15, 5}; 
		int suma = Arrays.stream(arregloCadena).sum();
		System.out.println(suma);
		
		// ¿Cómo se recorren los arreglos en Java?
		// Se recorren comunmente mediante bucles for tradicionales o for-each, accediendo a cada elemento secuencialmente.
		// Se utiliza la propiedad .length para conocer el tamaño y evitar errores de limites
		// El indice siempre comienza en cero y termina en la longitud menos uno
		
		// For tradicional (con índices): usa una variable indice (i) para recorrer el arreglo desde 0 hasta length -1. Es util cuando se necesita conocer la posicion del elemento.
		System.out.println("For tradicional (con índices): ");
		int[] forTradicional = {10, 20, 30, 40, 50};
		for (int i = 0; i < forTradicional.length; i++) {
			System.out.println("Posicion: " + i + "Valor: " + forTradicional[i]);
		}
		
		// For-each : recorre directamente los valores del arreglo sin usar indices explicitos, se utiliza cuando solo necesitas leer los elementos.
		System.out.println("For-Each: "); 
		int[] forEach = {10, 20, 30, 40, 50};
		for (int valor : forEach) {
			System.out.println("Valor: " + valor); 
		}
		
		// Streams (Arrays.stream(...).forEach(...)) : Usando la clase java.util.Arrays se puede convertir el arreglo en un Stream y aplicar funciones.
		System.out.println("Streams (Arrays.stream(...).forEach(...))");
		int[] streamArray = {10, 20, 30, 40, 50};
		Arrays.stream(streamArray)
	      .forEach(valor -> System.out.println("Valor: " + valor)); 
		
		//  Diferencias entre arreglos y ArrayList en Java
		// Tamaño fijo vs tamaño dinámico
		//Tamaño fijo: Cuando creas un arreglo, debes definir su tamaño y no puede cambiar si se necesita de más espacio se debe crear otro arreglo 
		//int[] tamañoFijo = new int[4];
		
		//Tamaño dinámico: Puede crecer o reducirse automaticamente no se necesita definir el tamaño inicial
		//ArrayList<Integer> tamañoDinamico = new ArrayList<>();
		//tamañoDinamico.add(10);
		//tamañoDinamico.add(20);
		//tamañoDinamico.add(30);
		
		//Tipos primitivos vs clases envolventes
		
		//Arreglos: Pueden almacenar tipos primitivos directamente
		//int[] primitivos = {1, 2, 3};
		
		//ArrayList: no pueden alamacenar primitivos directamente se debe utilizar clases envolventes
		//ArrayList<Integer> noPrimitivos = new ArrayList<>();
		//noPrimitivos.add(5);
		
		//Métodos disponibles
		
		//Arreglos: Tienen pocas operaciones propias, .length (no es método, es propiedad, Se apoyan en la clase Arrays.
		//int[] arreglosPropios = {1, 2, 3};
		//System.out.println(arreglosPropios.length);
		
		//ArrayList: tiene muchos metodos utiles.
		//ArrayList<String> nombres = new ArrayList<>();

		//nombres.add("Jhony");     // Agrega
		//nombres.remove(0);       // Elimina por índice
		//nombres.size();          // Tamaño
		//nombres.get(0);          // Obtener elemento
		//nombres.set(0, "Abraham"); // Modificar
		
		//Rendimiento: 
		
		//Los arreglos son mas rapidos, tienen menos consumo de memoria pero no cambian de tamaño
		//son ideales cuando sabes cuantos elementos necesitas y se busca un maximo rendimiento
		
		//ArrayList: 
		
		//Ligeramente es mas lento por redimensionamiento y uso de objetos a la vez es muy flexible
		// es ideal cuando no se sabe cuantos elementos se tendran y necesitas agregar y eliminar constantemente
		
		// ¿Cuándo usar cada uno?
		
		//se debe utilizar arreglos array cuando el tamaño de los datos es fijo y se busca un mayor rendimiento
		//se debe utilizar ArrayList cuando el tamañao puede cambiar y necesitas metidos como add() o remove() par mayor flexibilidad.


		
		
		
		
		
		
		
	}

}
