# Ocularis (Versión Final - EA4)
**App móvil inteligente para consulta, gestión y trazabilidad de exámenes oftalmológicos**

---

## 📌 Tabla de Contenidos
1. [Historial de Cambios (Changelog desde la Última Evaluación)](#-historial-de-cambios-changelog-desde-la-última-evaluación)
2. [Problemática del Negocio](#-problemática-del-negocio)
3. [Funcionalidades y Roles del Sistema](#-funcionalidades-y-roles-del-sistema)
4. [Arquitectura y Persistencia Offline-First (3NF)](#-arquitectura-y-persistencia-offline-first-3nf)
5. [Tecnologías y Stack Tecnológico](#-tecnoogías-y-stack-tecnológico)
6. [Accesibilidad Visual Avanzada (WCAG 2.2 AA)](#-accesibilidad-visual-avanzada-wcag-22-aa)
7. [Evidencia Técnica y Pruebas (Unitarias e Instrumentalizadas)](#-evidencia-técnica-y-pruebas-unitarias-e-instrumentalizadas)
8. [Guía de Instalación, Configuración y Reproducción](#-guía-de-instalación-configuración-y-reproducción)
9. [Organización del Repositorio](#-organización-del-repositorio)
10. [Flujo de Usuario Multirrol (UML)](#-flujo-de-usuario-multirrol)
11. [Identidad Visual](#-identidad-visual)

---

## 🔄 1. Historial de Cambios (Changelog desde la Última Evaluación)
Para esta entrega final (EA4), el proyecto ha incorporado mejoras arquitectónicas, de seguridad, de calidad de código y de pruebas exhaustivas:
* **Cobertura de Pruebas de UI Instrumentalizadas (`androidTest`):** Se desarrollaron y verificaron pruebas automatizadas con Jetpack Compose Testing para **las 11 pantallas** de la aplicación (`LoginScreenTest`, `HomeScreenTest`, `PacienteHomeScreenTest`, `AdminDashboardScreenTest`, `AtencionScreenTest`, `DetallePacienteScreenTest`, `GestionUsuariosScreenTest`, `HistorialScreenTest`, `HoraMedicaScreenTest`, `MisExamenesScreenTest`, `PerfilScreenTest`).
* **Nota de Compatibilidad de Pruebas de UI:** Se documentó formalmente que la ejecución de pruebas de UI instrumentadas con Espresso requiere ejecutarse en dispositivos o emuladores con **Android 13 (API 33) o inferior**, debido a restricciones internas de reflexión de la plataforma en versiones de Android 14+ (`InputManager.getInstance`).
* **Pruebas Unitarias (`src/test`):** Implementación de pruebas unitarias robustas utilizando **JUnit** y **MockK** para validar la lógica del `AppViewModel`, persistencia de sesión con `SharedPreferences`, manejo de roles y estados de sincronización.
* **Ampliación del Esquema de Base de Datos Local (Room 3NF):** Se expandió la infraestructura de Room para cubrir las 9 tablas normalizadas del backend (incorporando entidades y DAOs para `Sucursales`, `Citas Médicas`, `Recetas Médicas` y `Archivos Adjuntos de Exámenes`).
* **Accesibilidad Global Avanzada:** Se implementó el soporte universal para **Modo Daltonismo** (con paleta optimizada Azul/Amarillo para protanopía/deuteranopía), **Alto Contraste Clínico** y **Escala Dinámica de Texto global** (`fontScale` mediante `CompositionLocalProvider`), aplicándose de forma persistente (*DataStore*) en toda la aplicación.
* **Sincronización Offline-First Híbrida:** Se afinó el repositorio para operar de manera autónoma con Room sin conexión a internet y sincronizar automáticamente con InsForge Cloud (PostgreSQL / PostgREST) en segundo plano al restablecer la red.

---

## 🩺 2. Problemática del Negocio
En la práctica clínica oftalmológica actual, la gestión de expedientes, historiales y resultados de exploraciones avanzadas (como tomografías OCT, campimetrías y retinografías) sufre de **fragmentación y falta de interoperabilidad**. Los especialistas a menudo carecen de un acceso rápido, unificado y seguro al historial evolutivo del paciente, lo que retrasa los diagnósticos. 

**Ocularis** resuelve esta problemática centralizando los expedientes clínicos en una plataforma móvil multidispositivo, integrando sincronización inteligente *Offline-First*, seguridad biométrica, visualización de informes en PDF nativo (`PdfRenderer`) y estrictos estándares de accesibilidad visual.

---

## 👥 3. Funcionalidades y Roles del Sistema
El sistema opera bajo un modelo de **autenticación multirrol** conectado a un backend seguro en la nube (InsForge / PostgreSQL):

* **Administrador:** Panel de control con métricas operativas en tiempo real y gestión completa de usuarios, credenciales y roles.
* **Especialista (Oftalmólogo / Personal Médico):** Agenda dinámica, registro de nuevas atenciones, consulta de expedientes y alertas clínicas, generación y visualización de recetas e informes en PDF, y asistencia por voz (*TextToSpeech*).
* **Paciente:** Portal personalizado de salud visual, consulta de próximas citas, estado de confirmación y acceso al historial personal de exámenes.

---

## 🏛️ 4. Arquitectura y Persistencia Offline-First (3NF)
Ocularis implementa el patrón de arquitectura **MVVM (Model-View-ViewModel)** junto con una estrategia robusta de datos:
* **Base de Datos Local (Room / SQLite):** Normalizada en **Tercera Forma Normal (3NF)** (`usuarios`, `pacientes`, `especialistas`, `consultas_medicas`, `examenes`, `citas_medicas`, `recetas_medicas`, `sucursales`, `examen_archivos`) con auditoría y disparadores (*triggers* `actualizado_en` en PostgreSQL).
* **Capa de Repositorio (`Repository`):** Fuente única de verdad (*Single Source of Truth*), sirviendo datos reactivamente mediante `Flow` y corrutinas de Kotlin.
* **DataStore de Preferencias:** Almacenamiento local persistente para configuraciones de accesibilidad (Alto Contraste, Modo Daltonismo y Escala de Texto).

---

## 🛠️ 5. Tecnologías y Stack Tecnológico
* **Lenguaje:** Kotlin (100% nativo).
* **UI:** Jetpack Compose & Material Design 3 (M3).
* **Arquitectura:** MVVM, Coroutines & Flow.
* **Persistencia y Red:** Room Database, DataStore Preferences, Retrofit 2, Gson, OkHttp conectado a **InsForge Cloud (PostgreSQL / PostgREST / Auth)**.
* **APIs Nativas:** `BiometricPrompt`, `PdfDocument`, `PdfRenderer`, `TextToSpeech`, `Intent` (Llamadas, SMS, ShareSheet).

---

## ♿ 6. Accesibilidad Visual Avanzada (WCAG 2.2 AA)
* **Alto Contraste Clínico:** Paleta de colores de alto contraste para lecturas diagnósticas.
* **Modo Daltonismo:** Paleta optimizada en tonos azul/ámbar para protanopía y deuteranopía.
* **Escala Dinámica de Texto:** Ajuste universal de tamaño de fuente (Normal, Grande, XL) integrado mediante `CompositionLocalProvider`.
* **Lector de Voz (TTS):** Síntesis de voz en español para lectura de informes médicos.

---

## 🧪 7. Evidencia Técnica y Pruebas (Unitarias e Instrumentalizadas)
* **Pruebas Unitarias (`src/test/`):** Cobertura de lógica de negocio en `AppViewModelTest.kt` utilizando JUnit y MockK para validar estados de sesión, roles, manejo de errores y flujos reactivos.
* **Pruebas de UI Instrumentalizadas (`src/androidTest/`):** Cobertura automatizada con Compose Testing para las 11 pantallas principales de la aplicación.
* *Nota de Ejecución:* Las pruebas instrumentadas de UI deben ejecutarse en emuladores o dispositivos físicos con **Android 13 (API 33)** para asegurar la compatibilidad con las estrategias de inyección de eventos de Espresso.

---

## 🚀 8. Guía de Instalación, Configuración y Reproducción

### Requisitos Previos
* Android Studio (Koala / Ladybug o superior).
* SDK de Android (Compile SDK 37, Min SDK 24, Target SDK 36).
* Dispositivo físico o emulador configurado preferiblemente en **Android 13 (API 33)**.

### A. Configuración de la Base de Datos en la Nube (InsForge / PostgreSQL)
1. Ejecuta el script SQL completo (`script 3.sql`) en el **Editor SQL** de tu proyecto en la plataforma [InsForge](https://insforge.dev/) para crear las tablas normalizadas en 3NF, la función de auditoría y los *triggers*.
2. Las credenciales de conexión y la API Key están configuradas en `InsForgeClient.kt`.

### B. Compilación e Instalación de la APK en Dispositivo Físico
1. Clona el repositorio:
   ```bash
   git clone https://github.com/Tzequiel/Ocularis.git
   ```
2. Abre el proyecto en Android Studio y sincroniza Gradle (**File > Sync Project with Gradle Files**).
3. Selecciona tu dispositivo de pruebas (API 33 recomendada) y haz clic en **Run** ( ▶ ), o genera el APK firmado desde el menú superior:
   * **Build > Generate Signed App Bundle or APK...**
4. Instala el APK generado (`app-release.apk`) en tu dispositivo móvil.

---

## 📁 9. Organización del Repositorio
```text
Ocularis/
├── app/
│   ├── build.gradle.kts                # Configuración de compilación y dependencias
│   └── src/
│       ├── androidTest/java/.../ui/    # Pruebas de UI instrumentalizadas Compose (11 pantallas)
│       ├── test/java/.../viewmodel/    # Pruebas unitarias JUnit + MockK (AppViewModel)
│       └── main/
│           ├── AndroidManifest.xml     # Permisos de red, biometría y telefonía
│           └── java/com/duoc/ocularis/
│               ├── MainActivity.kt     # Punto de entrada y tema global de accesibilidad
│               ├── data/               # Capa de datos (Room Entities, DAOs, Retrofit API)
│               ├── model/              # Modelos de datos y roles (RolUsuario)
│               ├── navigation/         # Grafo de navegación (AppNavigation, Screen)
│               └── ui/                 # Capa de presentación (Screens, Components, Theme)
├── docs/
│   └── diseno/                         # Mockups, paleta de colores e interfaces gráficas
└── script 3.sql                        # Script SQL de la base de datos relacional (3NF)
```

---

## 📊 10. Flujo de Usuario Multirrol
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

## 🎨 11. Identidad Visual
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
