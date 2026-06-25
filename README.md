# NubeAcadémicaApp - Código base Etapa 3

Este código es una base para implementar el CRUD solicitado en Android Studio usando Kotlin, Jetpack Compose y Firebase Cloud Firestore.

## Dónde colocar cada archivo

1. Crea un proyecto en Android Studio con **Empty Activity** y lenguaje **Kotlin**.
2. Cambia el `namespace`/paquete a `com.uvm.nubeacademica` o ajusta los `package` de los archivos.
3. Conecta Firebase desde **Tools > Firebase** o desde la consola de Firebase.
4. Descarga `google-services.json` y colócalo dentro de la carpeta `app/`.
5. Copia los archivos de este ZIP respetando la misma estructura.
6. Sincroniza Gradle y ejecuta en el emulador.
7. Genera el APK en **Build > Build Bundle(s) / APK(s) > Build APK(s)**.

## Archivos principales

- `Actividad.kt`: modelo de datos.
- `ActividadRepository.kt`: operaciones CRUD en Firestore.
- `ActividadScreen.kt`: pantalla con formulario y lista.
- `MainActivity.kt`: punto de entrada de la app.
- `firestore.rules`: reglas básicas de seguridad por usuario autenticado.

Nota: el proyecto requiere agregar tu propio archivo `google-services.json`; no se incluye porque contiene datos del proyecto Firebase.
