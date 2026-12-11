# Primer-Lote
Primer lote de ejercicios de leetcode (easy)

Ejercicio 1:
Para este ejercicio se crean dos variables que recorran el arreglo "nums" i que empieza en 0 y j que empieza en i+1, y compara si la suma i+j= el numero que estamos buscando, y se agregan a un arreglo nuevo llamado salida (de espacio 2) que contiene el indice en i y en j.

Ejercicio 9:
Para este ejercicio se toma el numero que se introduce y se toma el digito con el modulo 10, se agrega a la variable "invertido" y se actualiza para tomar el siguiente digito, se repite el ciclo hasta que el numero sea mayor que 0 y se regresa el booleano "original==invertido".

Ejercicio 13:
Se crea el metodo valor(), que nos ayuda a remplazar el valor de cada caracter en el String a su valor numerico, despues compara si el valor de un caracter es menor que el de el siguiente y dependiendo de si sea mayor o menor se suma o se resta, cuando llegamos a el ultimo caracter de la cadena "s" se suma automaticamente el valor del caracter.

Ejercicio 14:
Para este ejercicio se crea un String nuevo "referencia" que guarda la primer palabra del arreglo "strs", luego con una variable i se recorren las letras de las palabras en el arreglo y se comparan, cuando encuentra un caracter diferente se devuelve la subcadena de "referencia" desde el caracter 0 hasta el caracter que recorrio.

Ejercicio 20:
Para este ejercicio se crearon los metodos "esApertura, esCierre, corresponden", para modificar el String delimitadores, se recorre el String s, buscando los delimitadores, se agrega si es apertura y si es cierre se comprueba si existen aperturas en "delimitadores" en caso de que no haya devuelve false, y en caso de que haya se confirma si corresponden, si corresponden se elimina la apertura, se devuelve el booleano delimitadores.length()==0 para verificar si se cerraron correctamente todos los delimitadores.

Ejercicio 21:
Para este ejercicio se crea un nodo auxiliar que empieza en -1 para utilizarlo como referencia, despues mientras se cumpla la condicion de que el siguiente nodo de ambas listas sea diferente de null, se comparan los valores de los nodos y el menor se agrega a la nueva lista, cuando alguna de las dos listas sea null, se agregan los siguientes nodos de la lista que aun tenga nodos diferentes de null, y se devuelve la nueva lista.

Ejercicio 27:
Para este ejercicio se declara la variable k inicializada en 0, y se recorre con un for el arreglo, si encuentra que i es diferente de "val" se agrega en el mismo arreglo en la posicion k, se regresa k.

Ejercicio 66:
Para este ejercicio se recorre el arreglo "digits" desde el final de este, si se encuentra que es un nueve se reemplaza con un 0 simulando que se haga la suma y a los demas elementos del arreglo se les suma 1, en caso de que el arreglo se haga mas grande se crea un nuevo arreglo con "digits.length+1" para evitar un desbordamiento y se regresa el mismo.

Ejercicio 67:
Para este ejercicio, declaro dos variables que recorren los String a y b respectivamente y convierten los digitos correspondientes para hacer la suma como enteros 1 o 0, se guarda el acarreo para continuar con las sumas en caso de ser necesarios y se agregan a resultado los bits que se consiguen con suma%2, el ciclo se repite mientras tengamos que recorrer con i, o con j, o el acarreo sea 1. Se devuelve la cadena al reves porque la suma se hace de izquierda a derecha.

Ejercicio 69:
Para este ejercicio se comprueba de uno en uno si el numero "raizx" multiplicado por si mismo es menor o igual a el numero que estamos buscando, asi encontrando el numero entero mas cercano a el cuadrado del numero.
