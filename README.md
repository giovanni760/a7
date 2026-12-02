# PSP Programa 7

Correlacion, significancia, regresion lineal e intervalo de prediccion al 70%.
Requiere Java 21 y Maven (igual que el proyecto de referencia).

## Antes de entregar
Los datos de las pruebas estan en `src/main/java/psp/programa7/TestCase.java`
(TEST3 y TEST4 todavia traen numeros de ejemplo).

## Correr en tu computadora
    mvn verify
    mvn compile exec:java                      # corre test1, test2, test3 y test4
    mvn compile exec:java -Dexec.args=test1    # corre solo una prueba

## Jenkins
1. Sube el contenido de esta carpeta a un repositorio Git (el Jenkinsfile en la raiz).
2. Crea un job tipo Pipeline y elige "Pipeline script from SCM" > Git > URL de tu repo.
3. En "Script Path" deja `Jenkinsfile`, guarda y presiona "Build Now".
4. Abre "Console Output": las tablas de las 4 pruebas salen al final, en la etapa Deliver.
