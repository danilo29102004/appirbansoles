# 🏗️ Estructura Completa del Proyecto

```
UrbanSalesApp/                                      # Raíz del proyecto
│
├── 📄 module.yaml                                 # ⭐ Configuración Amper (build system)
├── 📄 settings.gradle.kts                         # ⭐ Configuración Gradle
├── 📄 build.gradle.kts                            # Build script raíz
├── 📄 gradlew                                     # Gradle Wrapper (Linux/Mac)
├── 📄 gradlew.bat                                 # Gradle Wrapper (Windows)
│
├── 📁 gradle/
│   └── 📁 wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties               # Versión Gradle 8.3
│
├── 📁 src/                                         # ⭐ CÓDIGO FUENTE
│   │
│   ├── 📁 commonMain/                             # 🟦 Código compartido (Multiplatform)
│   │   ├── 📁 kotlin/com/urbansales/
│   │   │   ├── 📄 App.kt                          # ⭐ UI PRINCIPAL con Compose
│   │   │   ├── 📄 ApiClient.kt                    # ⭐ CLIENTE HTTP (Ktor)
│   │   │   └── 📄 Models.kt                       # ⭐ MODELOS DE DATOS
│   │   └── 📁 resources/
│   │
│   └── 📁 androidMain/                            # 🟢 Código específico Android
│       ├── 📁 kotlin/com/urbansales/
│       │   └── 📄 MainActivity.kt                  # ⭐ ACTIVIDAD PRINCIPAL
│       │
│       ├── 📄 AndroidManifest.xml                 # ⭐ MANIFIESTO (permisos Internet)
│       │
│       └── 📁 res/                                # Recursos Android
│           ├── 📁 values/
│           │   ├── 📄 strings.xml                 # Textos de la app
│           │   ├── 📄 colors.xml                  # Paleta de colores
│           │   └── 📄 themes.xml                  # Temas (Material 3)
│           ├── 📁 drawable/                       # (Opcional) Imágenes
│           ├── 📁 mipmap/                         # Iconos de app
│           └── 📁 layout/                         # (Opcional) Layouts XML
│
├── 📁 androidApp/
│   └── 📄 build.gradle.kts                        # Build script de Android
│
├── 📄 README.md                                   # Documentación completa
├── 📄 QUICK_START.md                              # Guía rápida
├── 📄 .gitignore                                  # Archivos ignorados por Git
└── 📄 PROJECT_STRUCTURE.md                        # Este archivo

```

---

## 🔑 Archivos Clave

### 1. **module.yaml** ⭐⭐⭐
   - **Qué es**: Configuración central de Amper (build system)
   - **Ubicación**: `/UrbanSalesApp/module.yaml`
   - **Contiene**:
     - Versión de Kotlin
     - Dependencias (Compose, Ktor, Serialización, etc.)
     - Configuración Android (SDK, target, etc.)

### 2. **App.kt** ⭐⭐⭐
   - **Qué es**: Interfaz principal con Compose Multiplatform
   - **Ubicación**: `/src/commonMain/kotlin/com/urbansales/App.kt`
   - **Contiene**:
     - Pantalla de lista de zapatillas
     - Tarjetas de producto
     - Estados (cargando, error, vacío)
     - Colores y estilos

### 3. **ApiClient.kt** ⭐⭐⭐
   - **Qué es**: Cliente HTTP que conecta con la API REST
   - **Ubicación**: `/src/commonMain/kotlin/com/urbansales/ApiClient.kt`
   - **Contiene**:
     - URL de la API: `https://9d23-81-42-195-94.ngrok-free.app/api/zapatillas`
     - Cliente Ktor configurado
     - Método `getZapatillas()` que hace la llamada HTTP

### 4. **Models.kt** ⭐
   - **Qué es**: Modelos de datos serializables
   - **Ubicación**: `/src/commonMain/kotlin/com/urbansales/Models.kt`
   - **Contiene**:
     - `Zapatilla` - Datos de cada zapatilla
     - `ZapatillaResponse` - Respuesta de la API
     - `Vendedor` - Info del vendedor
     - `Pagination` - Información de paginación

### 5. **MainActivity.kt** ⭐
   - **Qué es**: Punto de entrada de la app Android
   - **Ubicación**: `/src/androidMain/kotlin/com/urbansales/MainActivity.kt`
   - **Contiene**:
     - `setContent { App() }` - Renderiza la UI de Compose

### 6. **AndroidManifest.xml** ⭐⭐
   - **Qué es**: Configuración del app para Android
   - **Ubicación**: `/src/androidMain/AndroidManifest.xml`
   - **Importante**:
     - `<uses-permission android:name="android.permission.INTERNET" />`
     - `<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />`
     - Declaración de MainActivity

---

## 🗂️ Flujo de Archivos

```
┌─────────────────────────────────────────┐
│   MainActivity.kt (Punto de entrada)    │
└────────────┬────────────────────────────┘
             │ onCreate()
             ↓
┌─────────────────────────────────────────┐
│   App() - Composable (App.kt)           │
└────────────┬────────────────────────────┘
             │
             ├─→ ZapatillaListScreen()
             │   ├─→ ApiClient.getZapatillas()
             │   │   └─→ ktor HTTP GET
             │   │       └─→ API REST
             │   │
             │   ├─→ if loading: LoadingScreen()
             │   ├─→ if error: ErrorScreen()
             │   ├─→ if empty: EmptyScreen()
             │   └─→ if success: ZapatillasList()
             │       └─→ LazyColumn
             │           └─→ ZapatillaCard × N
             │               ├─→ Modelo
             │               ├─→ Marca
             │               ├─→ Precio
             │               └─→ Talla
             │
             └─→ Estilos desde:
                 ├─ colors.xml
                 ├─ strings.xml
                 └─ themes.xml
```

---

## 📦 Dependencias Principales

Todas definidas en `module.yaml`:

```yaml
Compose:           # UI moderna
├─ androidx-compose-ui
├─ androidx-compose-foundation
└─ androidx-compose-material3

Networking:        # Llamadas HTTP
├─ ktor-client-core
├─ ktor-client-android
└─ ktor-client-serialization

JSON:              # Serialización
└─ kotlinx-serialization-json

Async:             # Programación asincrónica
├─ kotlinx-coroutines-core
└─ kotlinx-coroutines-android
```

---

## 🎯 Cómo Funciona la App

1. **Inicio**: Android Studio abre `MainActivity.kt`
2. **Render**: Muestra `App()` (Composable de App.kt)
3. **Fetch**: `ZapatillaListScreen()` llama a `ApiClient.getZapatillas()`
4. **HTTP**: Ktor hace GET a la URL de la API
5. **Parse**: Kotlin Serialization parsea la JSON
6. **Display**: Renderiza tarjetas con Compose
7. **Interacción**: Usuario puede hacer scroll y ver detalles

---

## ✅ Checklist de Archivos

- [x] `module.yaml` - Configuración Amper
- [x] `settings.gradle.kts` - Settings Gradle
- [x] `build.gradle.kts` - Build scripts
- [x] `App.kt` - UI Principal
- [x] `ApiClient.kt` - Cliente HTTP
- [x] `Models.kt` - Modelos de datos
- [x] `MainActivity.kt` - Actividad Android
- [x] `AndroidManifest.xml` - Permisos
- [x] `colors.xml` - Colores
- [x] `strings.xml` - Strings
- [x] `themes.xml` - Temas
- [x] `README.md` - Documentación
- [x] `QUICK_START.md` - Inicio rápido

---

¡Todos los archivos están listos para usar! 🚀
