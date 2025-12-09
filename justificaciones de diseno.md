# Justificaciones de diseño

## Clase colección y criterios

Para resolver los filtros/criterios de la clase `Coleccion`, usamos el patrón strategy, haciendo que cada criterio
sea una estrategia diferente. De esta forma aumentamos la extensibilidad de los criterios, ya que crear uno
nuevo se reduce a crear un nuevo objeto o crear una nueva clase. Además, al no conocerse los criterios entre sí,
modificar un criterio no debería romper otro, como tampoco debería ocurrir al agregar nuevos atributos a los hechos,
aumentando así la mantenibilidad del código.


## Caso de uso

 - **CU "Importar hechos"** 

*"Como persona administradora, deseo poder importar hechos desde un archivo CSV"* (Página 8)

 - **CU "Etiquetar hechos"**

"Cualquier hecho provisto por contribuyentes de la plataforma podrá ser sometido a etapas de etiquetado y revisión manual por parte de las personas administradoras" (Página 7)


 - **CU "Crear coleccion"**

"*Como persona administradora, deseo crear una colección."* (Página 8)

 - **CU "Rechazar solicitud eliminacion"**

*"Como persona administradora, deseo poder aceptar o rechazar la solicitud de eliminación de un hecho"* (Página 8)

 - **CU "Aceptar solicitud eliminacion"**

 *"Como persona administradora, deseo poder aceptar o rechazar la solicitud de eliminación de un hecho"* (Página 8)

 - **CU "Solicitar eliminacion de un hecho"**

*"Como persona contribuyente, deseo poder solicitar la eliminación de un hecho"* (Página 8)

 - **CU "Subir hecho"**

*"Contribuyentes: personas que suben hechos a la plataforma, ya sean anónimas o registradas con datos personales"* (Página 5 - Glosario)


## Clase ExtractorHechos

Esto nos permite abstraer la responsabilidad de extraer los hechos (instancias de clase `Hecho`) de una `FuenteEstatica`. 
Nuestra clase se encargaría de recibir un lector por parámetro al momento de instanciarse. Esto permitiría poder elegir 
diferentes tipos de lectores, y extender fácilmente las opciones de estas. El método público `extraerHechos()` se encarga
de caster los campos String al formato requerido para crear las instancias de `Hecho`.

## Clase LectorCSV e Interface Lector

En la primera entrega (rama ENTREGA_1), se tiene solamente la clase `LectorCSV`, pero esta debería implementar una 
interfaz que llamaremos `Lector`, cuya firma consiste en el método `obtenerTablaCampos()`. Dicha firma tendrá que ser 
respetada por todas las clases que la implementen, y su funcionalidad es la de obtener la tabla de campos. En el caso
de `FuenteEstatica`, la tabla se obtiene a partir del archivo al cual hace referencia el `Path` que debe pasarse como 
parámetro durante la instanciación.

Se planea poder obtener los archivos soportados para la lectura a través de config files.

