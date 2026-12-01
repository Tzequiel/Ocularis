# Ocularis
**App móvil inteligente para consulta, gestión y trazabilidad de exámenes oftalmológicos**

---

## 📌 Tabla de Contenidos
1. [Problemática](#-problemática)
2. [Funcionalidades y Roles del Sistema](#-funcionalidades-y-roles-del-sistema)
3. [Arquitectura y Persistencia Offline-First](#-arquitectura-y-persistencia-offline-first)
4. [Tecnologías y Librerías Utilizadas](#-tecnologías-y-librerías-utilizadas)
5. [Accesibilidad Visual (WCAG 2.2 AA)](#-accesibilidad-visual-wcag-22-aa)
6. [Recursos Nativos Integrados](#-recursos-nativos-de-android-integrados)
7. [Guía de Instalación y Ejecución (APK y Servicios)](#-guía-de-instalación-y-ejecución-apk-y-servicios)
8. [Organización del Repositorio](#-organización-del-repositorio)
9. [Flujo de Usuario Multirrol](#-flujo-de-usuario-multirrol)
10. [Identidad Visual y Diseños](#-identidad-visual)

---

## 🩺 1. Problemática
En la práctica clínica oftalmológica actual, la gestión de expedientes, historiales y resultados de exploraciones avanzadas (como tomografías OCT, campimetrías y retinografías) suele sufrir de **fragmentación y falta de interoperabilidad**. Los especialistas a menudo carecen de un acceso rápido, unificado y seguro al historial evolutivo del paciente, lo que retrasa los diagnósticos. Asimismo, los pacientes tienen dificultades para consultar sus informes de forma digital y los centros enfrentan desafíos cuando operan en zonas con conectividad intermitente. 

**Ocularis** resuelve esta problemática centralizando los expedientes clínicos en una plataforma móvil multidispositivo, integrando sincronización inteligente *Offline-First* (con base de datos local y en la nube), seguridad biométrica, visualización de informes en PDF nativo y estrictos estándares de accesibilidad visual.

---

## 👥 2. Funcionalidades y Roles del Sistema
El sistema opera bajo un modelo de **autenticación multirrol** conectado a un backend seguro en la nube (InsForge / PostgreSQL):

* **Administrador:**
  * Panel de control con métricas operativas en tiempo real (usuarios activos, exámenes diarios, consultas y estado de servidores).
  * Gestión completa de cuentas (creación, asignación de roles y eliminación de usuarios).
* **Especialista (Oftalmólogo / Personal Médico):**
  * Agenda y listado dinámico de pacientes y atenciones pendientes del día.
  * Registro de nuevas atenciones clínicas con buscador de pacientes.
  * Consulta de expedientes, alertas oftalmológicas (miopía, glaucoma, cataratas) e historial de exámenes.
  * Visualización y descarga de informes en PDF mediante motor nativo (`PdfRenderer`).
  * Asistencia por voz (*TextToSpeech*) para lectura de diagnósticos.
* **Paciente:**
  * Portal personalizado de salud visual.
  * Consulta de próximas citas y estado de confirmación.
  * Historial de exámenes clínicos personales con acceso a descarga y visualización de resultados.

---

## 🏛️ 3. Arquitectura y Persistencia Offline-First
Ocularis implementa el patrón de arquitectura **MVVM (Model-View-ViewModel)** junto con una estrategia robusta de datos:
* **Base de Datos Local (Room / SQLite):** Estructurada en **Tercera Forma Normal (3NF)** (`usuarios`, `pacientes`, `especialistas`, `consultas_medicas`, `examenes`, `citas_medicas`, `recetas_medicas`, `sucursales`, `examen_archivos`).
* **Capa de Repositorio (`Repository`):** Actúa como única fuente de verdad (*Single Source of Truth*), sirviendo datos instantáneamente desde Room para garantizar velocidad y soporte sin conexión (*Offline-First*).
* **Sincronización en Segundo Plano:** Al detectar conectividad, la aplicación sincroniza bidireccionalmente los registros nuevos y actualizados con la base de datos en la nube mediante Retrofit y PostgREST.
* **DataStore de Preferencias:** Almacenamiento local cifrado y persistente para configuraciones de accesibilidad (alto contraste y escala de texto).

---

## 🛠️ 4. Tecnologías y Librerías Utilizadas
* **Lenguaje:** Kotlin (100% nativo).
* **Interfaz de Usuario (UI):** Jetpack Compose & Material Design 3 (M3).
* **Arquitectura:** MVVM, Coroutines & Flow (Programación Reactiva).
* **Persistencia:** Room Database (ORM local) & DataStore Preferences.
* **Red y Backend:** Retrofit 2, Gson, OkHttp (Interceptor de logging) conectado a **InsForge Cloud (PostgreSQL / PostgREST / Auth)**.
* **APIs Nativas:** `BiometricPrompt`, `PdfDocument`, `PdfRenderer`, `TextToSpeech`, `Intent` (Llamadas, SMS, ShareSheet).

---

## ♿ 5. Accesibilidad Visual Obligatoria (WCAG 2.2 AA)
Pensado para pacientes y especialistas con baja visión o daltonismo:
* **Alto Contraste Clínico:** Paleta de colores optimizada para lecturas diagnósticas de alta precisión.
* **Modo Daltonismo:** Optimización visual de colores para daltonismo (Protanopía / Deuteranopía).
* **Escala Dinámica de Texto:** Ajuste universal de tamaño de fuente (Normal 1.0x, Grande 1.25x, XL 1.5x) integrado globalmente mediante densidades tipográficas.
* **Lector de Voz (TTS):** Síntesis de voz integrada para lectura de informes médicos en español.

---

## ⚡ 6. Recursos Nativos de Android Integrados
* **Biometría:** Autenticación por huella dactilar o reconocimiento facial.
* **Telefonía y Mensajería:** Enlaces directos a llamadas y SMS desde el perfil del paciente (`ACTION_DIAL` / `smsto:`).
* **Impresión y Visor PDF:** Renderizado de páginas con `PdfRenderer` sobre `Canvas` y exportación mediante `ShareSheet`.
* **Síntesis de Voz:** Locución automatizada de diagnósticos clínicos.

---

## 🚀 7. Guía de Instalación y Ejecución (APK y Servicios)

### Requisitos Previos
* Android Studio (Koala / Ladybug o superior).
* SDK de Android (Compile SDK 37, Min SDK 24, Target SDK 36).
* Dispositivo físico Android (recomendado con Android 13 / API 33 o superior) o Emulador configurado.

### A. Ejecutar el Servidor / Base de Datos (InsForge / PostgreSQL)
1. El esquema relacional y datos iniciales se encuentran listos en el archivo de script SQL (`script 3.sql`).
2. Sube y ejecuta el script en el **Editor SQL** de tu proyecto en la plataforma [InsForge](https://insforge.dev/) para crear las 9 tablas normalizadas en 3FN, tipos enumerados, disparadores (*triggers* de auditoría `actualizado_en`) y datos semilla.
3. Las credenciales de conexión y la API Key están configuradas en `InsForgeClient.kt`.

### B. Compilar e Instalar la APK en un Teléfono Físico
1. Clona o descarga el repositorio en tu equipo:
   ```bash
   git clone https://github.com/Tzequiel/Ocularis.git
   ```
2. Abre el proyecto en Android Studio.
3. Conecta tu teléfono físico mediante USB (asegúrate de tener habilitada la **Depuración USB** en las Opciones de Desarrollador).
4. En Android Studio, selecciona tu dispositivo en la barra superior de despliegue.
5. Haz clic en el botón **Run** ( ▶ ) o compila el APK firmado desde el menú superior:
   * **Build > Generate Signed App Bundle or APK...**
6. Instala el APK generado (`app-release.apk` o mediante compilación directa por USB) en el dispositivo móvil.

---

## 📁 8. Organización del Repositorio
Para facilitar la revisión y reproducción del trabajo, el repositorio se estructura de la siguiente manera:
```text
Ocularis/
├── app/
│   ├── build.gradle.kts                # Configuración de dependencias y compilación
│   └── src/
│       ├── androidTest/java/.../ui/    # Pruebas de UI instrumentalizadas Compose (11 pantallas)
│       ├── test/java/.../viewmodel/    # Pruebas unitarias JUnit + MockK (AppViewModel)
│       └── main/
│           ├── AndroidManifest.xml     # Permisos de red, biometría y telefonía
│           └── java/com/duoc/ocularis/
│               ├── MainActivity.kt     # Punto de entrada y configuración de tema global
│               ├── data/               # Capa de datos (Room Entities, DAOs, Retrofit API)
│               ├── model/              # Modelos de datos y roles (RolUsuario)
│               ├── navigation/         # Grafo de navegación (AppNavigation, Screen)
│               └── ui/                 # Capa de presentación (Screens, Components, Theme)
├── docs/
│   └── diseno/                         # Mockups, paleta de colores e interfaces gráficas
└── script 3.sql                        # Script SQL de la base de datos relacional (3NF)
```

---

## 📊 9. Flujo de Usuario Multirrol
```mermaid
stateDiagram-v2
    direction TB
    [*] --> Login: Iniciar App
    
    Login --> ValidarCredenciales: Ingresar credenciales / Biometría
    ValidarCredenciales --> Login: Credenciales incorrectas
    
    ValidarCredenciales --> AdminDashboard: Rol Administrador
    ValidarCredenciales --> InicioEspecialista: Rol Especialista
    ValidarCredenciales --> PortalPaciente: Rol Paciente
    
    AdminDashboard --> GestionUsuarios: Administrar Cuentas
    GestionUsuarios --> AdminDashboard: Guardar / Eliminar
    
    InicioEspecialista --> DetallePaciente: Seleccionar paciente
    DetallePaciente --> ListaExamenes: Ver lista completa de exámenes
    ListaExamenes --> DetalleExamen: Seleccionar examen específico
    DetalleExamen --> VisorPdf: Visualizar / Descargar PDF (PdfRenderer)
    
    InicioEspecialista --> NuevaAtencion: Registrar Nueva Atención
    NuevaAtencion --> InicioEspecialista: Guardar en Room DB
    
    InicioEspecialista --> DirectorioPacientes: Pestaña Directorio
    InicioEspecialista --> PerfilEspec: Pestaña Perfil
    
    PortalPaciente --> MisExamenes: Consultar Exámenes Personales
    MisExamenes --> DetalleExamen: Ver Detalle y Escuchar por Voz (TTS)
    
    PerfilEspec --> Login: Cerrar Sesión Segura
    PortalPaciente --> Login: Cerrar Sesión Segura
    AdminDashboard --> Login: Cerrar Sesión Segura
    
    InicioEspecialista --> [*]: Salir
```

---

## 🎨 10. Identidad Visual y Paleta de Colores
* **Logotipo:** Ubicado en `docs/diseno/logo.png`.
* **Paleta de Colores Oficial:** 

| Color | Código | Vista Previa |
| :--- | :--- | :--- |
| **Fondo** | `#FFFFFA` | <img src="https://placehold.co/50x50/FFFFFA/FFFFFA.png" width="20" height="20"> |
| **Texto** | `#0D5C63` | <img src="https://placehold.co/50x50/0D5C63/0D5C63.png" width="20" height="20"> |
| **Secundario** | `#44A1A0` | <img src="https://placehold.co/50x50/44A1A0/44A1A0.png" width="20" height="20"> |
| **Adicional** | `#78CDD7` | <img src="https://placehold.co/50x50/78CDD7/78CDD7.png" width="20" height="20"> |
| **Principal** | `#247B7B` | <img src="https://placehold.co/50x50/247B7B/247B7B.png" width="20" height="20"> |

---

## ✒️ Integrantes
**Equipo Bizcochitos**
* **Richard Hernández:** Líder
* **Cesar Molina:** Frontend
