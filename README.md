
Creaste todo hasta el punto F3. Vas por el F4
Te falta la configuracion en docker-compose para kafka


# Backend BP

Este documento explica como deployar los componetentes del test backend BP en contenedores

## Requerimientos 
 - Docker 
 - Docker compose
 - Newman (opcional)
## Instalacion
La serie de contenedores tratará de utilizar los puertos 8082, 8084, 9092, 9093, 29092 y 29093 para bindings locales (los primeros 2 para la API de REST expuesta, los otros 4 utilizados por Kafka para la intercomunicacion asincrona entre componentes), por lo que es necesario apagar cualquier aplicacion que utilice dichos puertos antes de hacer estos pasos

Use docker-compose para construir los componentes

```bash
docker-compose build
```
Y luego de que termine, ejecute los contenedores creados con :
```bash
docker-compose up
```

## Uso

Utilizando el archivo postman con nombre backend-bp.postman_collection.json, pueden ejecutarse la creacion de datos y validaciones de las aplicaciones desplegadas en el ambiente local via contenedores

De contar con el comando newman para ejecucion de archivos postman, puede ejecutarse todos los requests del mismo en secuencia utilizando el siguiente comando
```bash
newman run backend-bp.postman_collection.json
```

# Otros archivos
El archivo BaseDatos.sql muestra el contenido de las tablas generadas

# Otas consideraciones
 - Los archivos de Karate tuvieron conflictos con las librerias de ANTLR, y en la presente entrega estan comentados, ya que deberían ejecutarse en un proyecto aparte para evitar estos problemas
 - La base de datos en la actual implementacion es H2 en memoria, pero podria haberse aplicado otro tipo de base de datos y asegurar el docker-compose la construyera, pero al no ser parte de los requerimientos iniciales, no se profundizo en dicha implementacion
 - No se tomaron en cuenta consideraciones de autenticacion y autorizacion en la presente implementacion
