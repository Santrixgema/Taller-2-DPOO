package uniandes.dpoo.estructuras.logica;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;

import jdk.internal.org.jline.terminal.TerminalBuilder.SystemOutput;

/**
 * Esta clase tiene un conjunto de métodos para practicar operaciones sobre arreglos de enteros y de cadenas.
 *
 * Todos los métodos deben operar sobre los atributos arregloEnteros y arregloCadenas.
 * 
 * No pueden agregarse nuevos atributos.
 * 
 * Implemente los métodos usando operaciones sobre arreglos (ie., no haga cosas como construir listas para evitar la manipulación de arreglos).
 */
public class SandboxArreglos
{
    /**
     * Un arreglo de enteros para realizar varias de las siguientes operaciones.
     * 
     * Ninguna posición del arreglo puede estar vacía en ningún momento.
     */
    private int[] arregloEnteros;

    /**
     * Un arreglo de cadenas para realizar varias de las siguientes operaciones
     * 
     * Ninguna posición del arreglo puede estar vacía en ningún momento.
     */
    private String[] arregloCadenas;

    /**
     * Crea una nueva instancia de la clase con los dos arreglos inicializados pero vacíos (tamaño 0)
     */
    public SandboxArreglos( )
    {
        arregloEnteros = new int[]{};
        arregloCadenas = new String[]{};
    }

    /**
     * Retorna una copia del arreglo de enteros, es decir un nuevo arreglo del mismo tamaño que contiene copias de los valores del arreglo original
     * @return Una copia del arreglo de enteros
     */
    public int[] getCopiaEnteros()
    {
    	int[] copia = new int[arregloEnteros.length];
        int i = 0;
        while (i < arregloEnteros.length) {
     	   copia[i] = arregloEnteros[i];
     	   i ++;
        }
        return copia;
    }

    /**
     * Retorna una copia del arreglo de cadenas, es decir un nuevo arreglo del mismo tamaño que contiene copias de los valores del arreglo original
     * @return Una copia del arreglo de cadenas
     */
    public String[] getCopiaCadenas( )
    {
    	String[] copia = new String[arregloCadenas.length];
        int i = 0;
        while (i < arregloCadenas.length) {
     	   copia[i] = arregloCadenas[i];
     	   i ++;
        }
        return copia;
    }

    /**
     * Retorna la cantidad de valores en el arreglo de enteros
     * @return
     */
    public int getCantidadEnteros( )
    {
        return arregloEnteros.length;
    }

    /**
     * Retorna la cantidad de valores en el arreglo de cadenas
     * @return
     */
    public int getCantidadCadenas( )
    {
    	return arregloCadenas.length;
    }

    /**
     * Agrega un nuevo valor al final del arreglo. Es decir que este método siempre debería aumentar en 1 la capacidad del arreglo.
     * 
     * @param entero El valor que se va a agregar.
     */
    public void agregarEntero( int entero )
    {
    	int[] copia = new int[arregloEnteros.length + 1];
        int i = 0;
        while (i < arregloEnteros.length) {
     	   copia[i] = arregloEnteros[i];
     	   i ++;
        }
        copia[copia.length -1] = entero;
        arregloEnteros = copia;
    }

    /**
     * Agrega un nuevo valor al final del arreglo. Es decir que este método siempre debería aumentar en 1 la capacidad del arreglo.
     * 
     * @param cadena La cadena que se va a agregar.
     */
    public void agregarCadena( String cadena )
    {
    	String[] copia = new String[arregloCadenas.length + 1];
        int i = 0;
        while (i < arregloCadenas.length) {
     	   copia[i] = arregloCadenas[i];
     	   i ++;
        }
        copia[copia.length -1] = cadena;
        arregloCadenas = copia;
    }

    /**
     * Elimina todas las apariciones de un determinado valor dentro del arreglo de enteros
     * @param valor El valor que se va eliminar
     */
    public void eliminarEntero( int valor )
    {
    	int contador = 0;
    	int i = 0;
    	while (i< arregloEnteros.length) {
    		if (arregloEnteros[i] == valor) {
    			contador ++;
    		}
    		i ++;
    	}
    		
    	int[] copia = new int[arregloEnteros.length - contador];
        int j = 0;
        int indice = 0;
        while (j < arregloEnteros.length) {
        	if (arregloEnteros[j] != valor) {
         	copia[indice] = arregloEnteros[j];
         	indice ++;
            }
        	j ++;
    	}
        arregloEnteros = copia;
    }

    /**
     * Elimina todas las apariciones de un determinado valor dentro del arreglo de cadenas
     * @param cadena La cadena que se va eliminar
     */
    public void eliminarCadena( String cadena )
    {
    	int contador = 0;
    	int i = 0;
    	while (i< arregloCadenas.length) {
    		if (arregloCadenas[i].equals(cadena)) {
    			contador ++;
    		}
    		i ++;
    	}
    		
    	String[] copia = new String[arregloCadenas.length - contador];
        int j = 0;
        int indice = 0;
        while (j < arregloCadenas.length) {
        	if (arregloCadenas[j].equals(cadena) == false) {
         	copia[indice] = arregloCadenas[j];
         	indice ++;
            }
        	j ++;
    	}
        arregloCadenas = copia;
    }

    /**
     * Inserta un nuevo entero en el arreglo de enteros.
     * 
     * @param entero El nuevo valor que debe agregarse
     * @param posicion La posición donde debe quedar el nuevo valor en el arreglo aumentado. Si la posición es menor a 0, se inserta el valor en la primera posición. Si la
     *        posición es mayor que el tamaño del arreglo, se inserta el valor en la última posición.
     */
    public void insertarEntero( int entero, int posicion )
    {
    	int[] copia = new int[arregloEnteros.length + 1];
        int i = 0;
        if (posicion < 0) {
        	copia[0] = entero;
        	while (i < arregloEnteros.length) {
        		copia[i + 1] = arregloEnteros[i];
        		i ++;
        	}
        }
        else if (posicion >= arregloEnteros.length) {
        	copia[copia.length - 1] = entero;
        	while (i < arregloEnteros.length) {
        		copia[i] = arregloEnteros[i];
        		i ++;
        	}
        }
        else {
        	boolean encontrado = false;
        	while (i < arregloEnteros.length) {
        		if (i == posicion && encontrado == false) {
        			encontrado = true;
        			copia[i] = entero;
        			i --;
        		}
        		else if (encontrado == true) {
        			copia[i + 1] = arregloEnteros[i];
        		}
        		else {
        			copia[i] = arregloEnteros[i];
        		}
        		i++;
        	}
        }
        arregloEnteros = copia;
    }

    /**
     * Elimina un valor del arreglo de enteros dada su posición.
     * @param posicion La posición donde está el elemento que debe ser eliminado. Si el parámetro posicion no corresponde a ninguna posición del arreglo de enteros, el método
     *        no debe hacer nada.
     */
    public void eliminarEnteroPorPosicion( int posicion )
    {
    	if (posicion < 0 || posicion >= arregloEnteros.length) {
    	}
    	else {
    		int[] copia = new int[arregloEnteros.length - 1];
        	int i = 0;
        	int j = 0;
        		while (i < arregloEnteros.length) {
        			if (i == posicion) {
        				i ++;
        				continue;
        			}
        			copia[j] = arregloEnteros[i];
        			i ++;
        			j ++;
        		}
        		arregloEnteros = copia;
    	}
    }

    /**
     * Reinicia el arreglo de enteros con los valores contenidos en el arreglo del parámetro 'valores' truncados.
     * 
     * Es decir que si el valor fuera 3.67, en el nuevo arreglo de enteros debería quedar el entero 3.
     * @param valores Un arreglo de valores decimales.
     */
    public void reiniciarArregloEnteros( double[] valores )
    {
    	int[] copia = new int[valores.length];
    	int i = 0;
    	while (i < valores.length) {
    		copia[i] = (int) valores[i];
    		i ++;
    	}
    	arregloEnteros = copia;
    }

    /**
     * Reinicia el arreglo de cadenas con las representaciones como Strings de los objetos contenidos en el arreglo del parámetro 'objetos'.
     * 
     * Use el método toString para convertir los objetos a cadenas.
     * @param valores Un arreglo de objetos
     */
    public void reiniciarArregloCadenas( Object[] objetos )
    {
    	String[] copia = new String[objetos.length];
    	int i = 0;
    	while (i < objetos.length) {
    		copia[i] = objetos[i].toString();
    		i ++;
    	}
    	arregloCadenas = copia;
    }

    /**
     * Modifica el arreglo de enteros para que todos los valores sean positivos.
     * 
     * Es decir que si en una posición había un valor negativo, después de ejecutar el método debe quedar el mismo valor muliplicado por -1.
     */
    public void volverPositivos( )
    {
    	int[] copia = new int[arregloEnteros.length];
    	int i = 0;
    	while (i < arregloEnteros.length) {
    		if (arregloEnteros[i] < 0) {
    			copia[i] = (arregloEnteros[i] * -1);
    			i ++;
    		}
    		else {
    			copia[i] = arregloEnteros[i];
    			i ++;
    		}
    	}
    	arregloEnteros = copia;
    }

    /**
     * Modifica el arreglo de enteros para que todos los valores queden organizados de menor a mayor.
     */
    public void organizarEnteros( )
    {
    	Arrays.sort(arregloEnteros);
    }

    /**
     * Modifica el arreglo de cadenas para que todos los valores queden organizados lexicográficamente.
     */
    public void organizarCadenas( )
    {
    	Arrays.sort(arregloCadenas);
    }

    /**
     * Cuenta cuántas veces aparece el valor recibido por parámetro en el arreglo de enteros
     * @param valor El valor buscado
     * @return La cantidad de veces que aparece el valor
     */
    public int contarApariciones( int valor )
    {
        int i = 0;
        int contador = 0;
    	while (i < arregloEnteros.length) {
    		if (arregloEnteros[i] == valor) {
    			contador ++;
    		}
    		i ++;
    	}
    	return contador;
    }

    /**
     * Cuenta cuántas veces aparece la cadena recibida por parámetro en el arreglo de cadenas.
     * 
     * La búsqueda no debe diferenciar entre mayúsculas y minúsculas.
     * @param cadena La cadena buscada
     * @return La cantidad de veces que aparece la cadena
     */
    public int contarApariciones( String cadena )
    {
    	int i = 0;
        int contador = 0;
    	while (i < arregloCadenas.length) {
    		if (arregloCadenas[i].equalsIgnoreCase(cadena)) {
    			contador ++;
    		}
    		i ++;
    	}
    	return contador;
    }

    /**
     * Busca en qué posiciones del arreglo de enteros se encuentra el valor que se recibe en el parámetro
     * @param valor El valor que se debe buscar
     * @return Un arreglo con los números de las posiciones del arreglo de enteros en las que se encuentra el valor buscado. Si el valor no se encuentra, el arreglo retornado
     *         es de tamaño 0.
     */
    public int[] buscarEntero( int valor )
    {
        int i = 0;
        int j = 0;
        int contador = 0;
        while(i < arregloEnteros.length) {
        	if (arregloEnteros[i] == valor) {
        		contador ++;
        	}
        	i ++;
        }
        i = 0;
        int[] arreglo = new int[contador];
        while(i < arregloEnteros.length) {
        	if (arregloEnteros[i] == valor) {
        		arreglo[j] = i;
        		j ++;
        	}
        	i ++;
        }
        return arreglo;
    }

    /**
     * Calcula cuál es el rango de los enteros (el valor mínimo y el máximo).
     * @return Un arreglo con dos posiciones: en la primera posición, debe estar el valor mínimo en el arreglo de enteros; en la segunda posición, debe estar el valor máximo
     *         en el arreglo de enteros. Si el arreglo está vacío, debe retornar un arreglo vacío.
     */
    public int[] calcularRangoEnteros( )
    {
        if (arregloEnteros.length == 0) {
        	int[] arreglo = new int[0];
        	return arreglo;
        }
        else {
        	int i = 0;
        	int menor = Integer.MAX_VALUE;
        	int mayor = Integer.MIN_VALUE;
        	while (i < arregloEnteros.length) {
        		if (arregloEnteros[i] < menor) {
        			menor =  arregloEnteros[i];
        		}
        		if (arregloEnteros[i] > mayor) {
        			mayor =  arregloEnteros[i];
        		}
        		i ++;
        	}
        	int[] arreglo = new int[2];
        	arreglo[0] = menor;
        	arreglo[1] = mayor;
        	return arreglo;
        }
    }

    /**
     * Calcula un histograma de los valores del arreglo de enteros y lo devuelve como un mapa donde las llaves son los valores del arreglo y los valores son la cantidad de
     * veces que aparece cada uno en el arreglo de enteros.
     * @return Un mapa con el histograma de valores.
     */
    public HashMap<Integer, Integer> calcularHistograma( )
    {
        HashMap<Integer,Integer> mapa = new HashMap<Integer,Integer>();
        int i = 0;
        while (i < arregloEnteros.length) {
        	int llave = arregloEnteros[i];
        	if (mapa.containsKey(llave) == false) {
        		mapa.put(llave, 1);
        	}
        	else {
        		int cantidad = mapa.get(llave);
        		cantidad ++;
        		mapa.put(llave, cantidad);
        	}
        	i ++;
        }
        return mapa;
    }

    /**
     * Cuenta cuántos valores dentro del arreglo de enteros están repetidos.
     * @return La cantidad de enteos diferentes que aparecen más de una vez
     */
    public int contarEnterosRepetidos( )
    {
    	HashMap<Integer, Integer> mapa = calcularHistograma();
    	int contador = 0;
    	Set<Integer> llaves = mapa.keySet();
    	for (int llave : llaves ) {
    		int valor = mapa.get(llave);
    		if (valor > 1) {
    			contador ++;
    		}
    	}
    	return contador;
    }

    /**
     * Compara el arreglo de enteros con otro arreglo de enteros y verifica si son iguales, es decir que contienen los mismos elementos exactamente en el mismo orden.
     * @param otroArreglo El arreglo de enteros con el que se debe comparar
     * @return True si los arreglos son idénticos y false de lo contrario
     */
    public boolean compararArregloEnteros( int[] otroArreglo )
    {
    	if (arregloEnteros.length != otroArreglo.length) {
    		return false;
    	}
    	boolean iguales = true;
    	int i = 0;
        while (i < arregloEnteros.length && iguales) {
        	if (arregloEnteros[i] != otroArreglo[i]) {
        		iguales = false;
        	}
        	i ++;
        }
        return iguales;
    }

    /**
     * Compara el arreglo de enteros con otro arreglo de enteros y verifica que tengan los mismos elementos, aunque podría ser en otro orden.
     * @param otroArreglo El arreglo de enteros con el que se debe comparar
     * @return True si los elementos en los dos arreglos son los mismos
     */
    public boolean mismosEnteros( int[] otroArreglo )
    {
    	if(arregloEnteros.length != otroArreglo.length) {
    		return false;
    	}
        HashMap<Integer, Integer> mapaOri = calcularHistograma();
        HashMap<Integer,Integer> mapaOtro = new HashMap<Integer,Integer>();
        int i = 0;
        while (i < otroArreglo.length) {
        	int llave = otroArreglo[i];
        	if (mapaOtro.containsKey(llave) == false) {
        		mapaOtro.put(llave, 1);
        	}
        	else {
        		int cantidad = mapaOtro.get(llave);
        		cantidad ++;
        		mapaOtro.put(llave, cantidad);
        	}
        	i ++;
        }
        if (mapaOri.equals(mapaOtro)) {
        	return true;
        }
        else {
        	return false;
        }
    }

    /**
     * Cambia los elementos del arreglo de enteros por una nueva serie de valores generada de forma aleatoria.
     * 
     * Para generar los valores se debe partir de una distribución uniforme usando Math.random().
     * 
     * Los números en el arreglo deben quedar entre el valor mínimo y el máximo.
     * @param cantidad La cantidad de elementos que debe haber en el arreglo
     * @param minimo El valor mínimo para los números generados
     * @param maximo El valor máximo para los números generados
     */
    public void generarEnteros( int cantidad, int minimo, int maximo )
    {
    	int[] copia = new int[cantidad];
    	int i = 0;
    	while (i < copia.length) {
    		copia[i] = (int) (Math.random() * (maximo - minimo + 1)) + minimo;
    		i ++;
    	}
    	arregloEnteros = copia;
    }
}
