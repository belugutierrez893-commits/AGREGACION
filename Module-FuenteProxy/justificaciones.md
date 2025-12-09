## Justificaciones de diseño
### Fuente proxy:
- Se utilizó una clase abstracta "FuenteProxy" con un metodo abstracto ```hechos()``` que cada fuente proxy concreta debe implementar, ya que pueden haber distintas apis que requieran una autenticacion previa para devolver hechos, como en el caso de la api de la cátedra.
  

- Se pensó anteriormente implementar un patrón Strategy, definiendo una clase abstracta "FuenteProxy" que seria la estrategia, y tener un único controlador use un Service como estrategia. No se tomó en cuenta esto porque todas las fuentes proxy deberían responder a los mismos endpoints (en el caso de la api de la cátedra, no tiene implementado los endpoints ```/colecciones``` ni ```/solicitudes```)


- El filtro de hechos se implementó usando un CriterioCompuesto diseñado en la primer entrega.  


- El filtro de Colecciones segun un identificador fue pensado en base a el titulo de una coleccion, mas que por un "id", ya que lo más logico sería tener colecciones organizadas por titulos. Por ejemplo "robos en tal lugar" "inundaciones en tal otro lugar".



- En el POST al endpoint ```"/solicitudes"``` se devuelve un mensaje de éxito o no éxito. Se debe mandar un JSON respetando este formato:
```
{
    "mensajeJustificativo":"quiero eliminar este hecho porque bla bla bla",
    "hechoAEliminar": {
        "titulo": "hecho a eliminar",
        "desripcion":"descripcion del hecho",
        "categoria":{
             "nombre":"nombre categoria"
        },
        "ubicacion":{
            "latitud":"-34.6037",
            "longitud":"-57.2001"
        },
        "fechaCarga":"2018-12-09T19:01:00",
        "fechaAcontecimiento":"2018-12-10T00:00:00"
    }
}


```
- Hay colecciones y hechos cargados en memoria para verificar si la fuente proxy los consume como esperaba.
  * ```/coleccionesprueba```: expone colecciones que son consumidas en el endpoint ```/colecciones```
  * ```/hechosprueba```: expone hechos que son consumidos en el endpoint ```/hechos```
