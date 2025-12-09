# Documentación Thymeleaf

1. https://www.thymeleaf.org/documentation.html
2. https://www.thymeleaf.org/doc/tutorials/2.1/usingthymeleaf.html
3. 

## Quotes interesantes sacados de la documentación #2

Thymeleaf’s core is a DOM processing engine.

[...] it uses its own high-performance DOM implementation —not the standard DOM API— for building in-memory tree representations of your templates, [...]

[...] and the **set of data** that is passed to the template for its representation —known as the context.

The use of a DOM template representation makes it very well suited for web applications because web documents are very often represented as object trees (in fact DOM trees are the way browsers represent web pages in memory). 

[...] they [templates] don’t normally change while the application is running

Nevertheless, there is a restriction: this architecture also requires the use of bigger amounts of memory space for each template execution than other template parsing/processing approaches, which means that you should not use the library for creating big data XML documents (as opposed to web documents).

The reason we consider this restriction only applies to data XML files and not web XHTML/HTML5 is that you should never generate web documents so big that your users’ browsers set ablaze and/or explode – remember that these browsers will also have to create DOM trees for your pages!

Thymeleaf is especially suited for working in web applications. And web applications are based on a series of standards that everyone should know very well but few do – even if they have been working with them for years.

https://www.thymeleaf.org/doc/articles/fromhtmltohtmlviahtml.html


## Tipos de expresiones en Thymeleaf

Fuente: https://stackoverflow.com/questions/57511424/difference-between-and

The types of expressions Thymeleaf supports are:

1. ${...} - Variable Expressions. These are the standard expressions.
2. *{...} - Selection Variable Expressions. These are the same as variable expressions, except that they are used in combination with a a th:object attribute. For example, if you have <form th:object="${form}">, then the expression *{field} resolves to ${form.field}. These are mostly used when using th:field attributes while creating a form.
3. #{...} - Message Expressions. These expressions are mainly used to externalize text. For example, to provide text in different languages by reading from a messages file.
4. @{...} - Link URL Expressions. Used to generate URLs, see the standard url syntax.
5. ~{...} - Fragment Expression. Used to specify which fragment to include, see fragment specification syntax.

## Tutorial definitivo con ejemplos incluidos

https://certidevs.com/tutorial-spring-boot-thymeleaf

# Aclaraciones sobre este módulo 

Entiendo que no debería tener Persistencia.



# Requerimientos

Tres tipos de Usuarios:

* Visualizador,

* Contribuyente y

* Administrador.



## Landing Page

- [-] Presenta propósito y objetivos de MetaMapa

- [-] Mostrar ejemplos *destacados* de **colecciones** y **hechos**

- [ ] Enlaces de acceso a:

    - [x] Visualizaciones de **hechos** [según el ayudante es: colecciones] *sin login* --> es el botón de Ver Hechos

    - [x] Registro o Inicio de sesion para **contribuyentes** y **admins** --> [ayudantes dijeron que no va en la landing page]

    - [ ] Información legal y de privacidad

- [x] Acceso anónimo para *visualizar* **hechos** y **colecciones**

- [x] Mostrar **hechos** en un **mapa interactivo** --> permitir ver sus detalles al hacer clic en cada marcador

- [-] Permitir registro de **contribuyentes** con nombre obligatorio y otros datos opcionales --> **admins** no se registran, se asignan (el cómo no importa ahora)

- [ ] Permitir inicio de sesión de **contribuyentes** y **admins**





## Visualizador 

Cualquier persona (anónima o identificada) que entre a ver Hechos

- [x] Puede acceder a listado de colecciones disponibles

- [-] Puede filtrar hechos dentro de una colección por: fecha, ubicación, categoría y fuente

- [ ] Puede alternar entre los modos de navegación: curado e irrestricto

- [x] Puede visualizar detalles de un hecho: incluye ubicación, contenido multimedia y fuente

- [ ] Puede generar solicitudes de eliminación de hechos con una justificación mínima de 500 caracteres



## Contribuyente

Contribuyente: cualquier persona (registrada o no) que haya subido un hecho. 

- [-] Contrib, registrado o anon, puede subir nuevos hechos con un formulario que permite adjuntar:

    * Título

    * Descripción

    * Categoría

    * Ubicación

    * Fecha

    * Multimedia

- [ ] Contrib registrado puede editar hechos que haya creado, en un plazo de 7 días

- [ ] Contrib, registrado o anon, puede generar solis de eliminación de hechos existentes --> [preguntar si necesita justificación] --> en tal caso Generación de Solis de Elim son para Visualizador y Contribuyente 



## Adminstrador

- [ ] Puede acceder a un panel de control con **resumen de actividad** de:

    * Hechos

    * Fuentes

    * Solis de eliminación

- [ ] Puede crear/editar/eliminar colecciones

- [ ] Puede configurar fuentes (estáticas/dinámicas/proxy) asociadas a una colección

- [-] Puede configurar algorit de consenso para cada colección

- [ ] Puede aprobar, rechazar o "aceptar con modificaciones" los hechos subidos por Contribs

- [ ] Puede aprobar o rechazar solis de elim de hechos

- [ ] Puede importar hechos desde archivos CSV --> pueden tener más de 10k entradas





## BONUS

- [ ] Implementar un SSO con soporte de Social-Login





# Rutas de las Vistas

## Públicas:

- / & /home 
- /agregar-hecho 
- /registrarse 
- /iniciar-sesion 

- /colecciones 
- /coleccion/{id} 
- /hecho/{id} 
- /mapa 

- /test 
- /error

## Para gente autenticada:

- "/crear-solicitud-eliminacion" --> Contrib, registrado o anon

- /administrador
  - "/editar-coleccion"
  - "/aprobar-solicitud-eliminacion"
  - "/rechazar-solicitud-eliminacion"
  - "/aceptar-solicitud-eliminacion-con-modificaciones"
  - "/importar-hechos"
  - "/configurar-fuentes"
  - "/configurar-algoritmo-consenso"

- /cerrar-sesion
- /perfil

- "/editar-hecho" --> Contrib Registrado


# ROLES DEL SISTEMA

- Usuario

- Visualizador

- Contribuyente

- Administrador

- Gestionar Colecciones




