# 🏛️ Muni Yau ML

Aplicación Android para la **Municipalidad de Yauyos** que utiliza inteligencia artificial (Gemini API) para clasificar y gestionar trámites municipales de forma eficiente.

---

## 📱 Capturas

> _Agregar screenshots de la app aquí_

---

## ✨ Funcionalidades

| Módulo | Descripción |
|--------|-------------|
| 📊 **Dashboard** | Resumen de trámites por estado: Recibidos, En proceso, Observados, Aprobados |
| 🤖 **Clasificador IA** | Clasifica automáticamente el tipo de trámite, área responsable y prioridad usando Gemini |
| 📋 **Trámites** | Listado de todos los expedientes con filtros por estado |
| 🔔 **Alertas** | Notificaciones de trámites críticos o urgentes |
| 🌐 **Portal Ciudadano** | Consulta del estado de un trámite por número de expediente |

---

## 🛠️ Tecnologías

- **Lenguaje:** Kotlin
- **UI:** ViewBinding + Navigation Component + Bottom Navigation
- **IA:** [Gemini 1.5 Flash API](https://aistudio.google.com/) (gratuita)
- **Red:** Retrofit + Coroutines
- **Arquitectura:** Fragment-based MVVM
- **Min SDK:** 26 (Android 8.0) | **Target SDK:** 34

---

## 🚀 Instalación

### Prerrequisitos
- Android Studio Hedgehog o superior
- JDK 17
- Cuenta Google para obtener API Key de Gemini

### Pasos

1. **Clona el repositorio**
   ```bash
   git clone https://github.com/TU_USUARIO/MuniYauML.git
   cd MuniYauML
   ```

2. **Obtén tu API Key de Gemini** (gratis, sin tarjeta)
   - Ve a [aistudio.google.com/app/apikey](https://aistudio.google.com/app/apikey)
   - Inicia sesión con tu cuenta Google
   - Clic en **"Create API Key"** → copia la key

3. **Configura la API Key**
   
   Abre el archivo:
   ```
   app/src/main/java/com/muniyau/ml/network/GeminiApi.kt
   ```
   Reemplaza `TU_API_KEY_AQUI` con tu key:
   ```kotlin
   const val GEMINI_API_KEY = "AIza..."
   ```

4. **Ejecuta en Android Studio**
   - `File → Open` → selecciona la carpeta del proyecto
   - Conecta un dispositivo o usa el emulador
   - Presiona ▶️ **Run**

---

## 📦 Descarga directa (APK)

> Descarga el APK debug desde la sección [Releases](../../releases)

---

## 📁 Estructura del proyecto

```
app/src/main/
├── java/com/muniyau/ml/
│   ├── data/          # Modelos de datos (Tramite, EstadoTramite, etc.)
│   ├── network/       # Gemini API client y repositorio
│   └── ui/
│       ├── MainActivity.kt
│       ├── dashboard/     # Pantalla de resumen
│       ├── clasificador/  # Clasificador IA
│       ├── tramites/      # Listado de trámites
│       ├── alertas/       # Alertas municipales
│       └── portal/        # Portal ciudadano
└── res/
    ├── layout/        # Archivos XML de vistas
    ├── navigation/    # Grafo de navegación
    └── values/        # Strings, temas
```

---

## ⚠️ Notas importantes

- La API Key de Gemini **no debe subirse al repositorio**. Agrégala localmente en `GeminiApi.kt`.
- Para producción, se recomienda mover la key a `local.properties` o a una variable de entorno.
- Límites gratuitos de Gemini: 15 requests/minuto · 1,000,000 tokens/día.

---

## 📄 Licencia

Proyecto desarrollado para la **Municipalidad Provincial de Yauyos** — Lima, Perú.
