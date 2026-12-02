# PSP Programa 7

Correlacion, significancia, regresion lineal e intervalo de prediccion al 70%.
Requiere Java 21 y Maven (igual que el proyecto de referencia).

## Antes de entregar
Edita `datos/prueba3.txt` y `datos/prueba4.txt` con tus programas 3 a 6 y el
estimado de tu programa 7. Los numeros que traen son de ejemplo.

## Correr en tu computadora
    mvn verify
    mvn compile exec:java -Dexec.mainClass=psp.programa7.Main -Dexec.args="datos/prueba1.txt datos/prueba2.txt datos/prueba3.txt datos/prueba4.txt"

## Jenkins
1. Sube el contenido de esta carpeta a un repositorio Git (el Jenkinsfile en la raiz).
2. Crea un job tipo Pipeline y elige "Pipeline script from SCM" > Git > URL de tu repo.
3. En "Script Path" deja `Jenkinsfile`, guarda y presiona "Build Now".
4. Abre "Console Output": las tablas de las 4 pruebas salen al final, en la etapa Deliver.
