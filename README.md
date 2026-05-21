# Urban Sales - App Móvil Kotlin Multiplatform

App móvil Android de venta de zapatillas construida con **Kotlin Multiplatform** y **Compose Multiplatform**.

## 📱 Características

- 📋 Listado de zapatillas desde API REST
- 🎨 Interfaz moderna con Compose Material 3
- 🔗 Conecta a https://9d23-81-42-195-94.ngrok-free.app/api/zapatillas
- ⚡ Llamadas HTTP asincrónicas con Ktor
- 📦 Serialización JSON con Kotlin Serialization

## 🛠️ Estructura del Proyecto

```
UrbanSalesApp/
├── module.yaml                          # Configuración Amper
├── settings.gradle.kts                  # Configuración Gradle
├── build.gradle.kts                     # Build script raíz
├── src/
│   ├── commonMain/
│   │   └── kotlin/com/urbansales/
│   │       ├── App.kt                  # Interfaz UI con Compose
│   │       ├── Models.kt               # Modelos de datos
│   │       └── ApiClient.kt            # Cliente HTTP con Ktor
│   └── androidMain/
│       ├── kotlin/com/urbansales/
│       │   └── MainActivity.kt          # Actividad principal
│       ├── AndroidManifest.xml          # Manifiesto Android
│       └── res/
│           ├── values/
│           │   ├── strings.xml          # Strings de la app
│           │   ├── themes.xml           # Temas
│           │   └── colors.xml           # Colores
└── androidApp/
    └── build.gradle.kts                 # Build Android
```

## 🚀 Comenzar

### Requisitos
- Android Studio Giraffe o superior
- JDK 11+
- Gradle 8.1+

### Instalación

1. **Clonar/descargar el proyecto**
```bash
cd UrbanSalesApp
```

2. **Sincronizar Gradle**
```bash
./gradlew sync
```

3. **Compilar el proyecto**
```bash
./gradlew build
```

4. **Ejecutar en Android Studio**
```bash
./gradlew assembleDebug
```

## 🔧 Configuración

### Cambiar la URL de la API

Edita el archivo `src/commonMain/kotlin/com/urbansales/ApiClient.kt`:

```kotlin
companion object {
    private const val BASE_URL = "https://tu-url-aqui.com/api/zapatillas"
}
```

### Agregar nuevas dependencias en Amper

Edita `module.yaml`:

```yaml
dependencies:
  tu-dependencia: "version"
```

## 📱 Pantallas

### Pantalla Principal
- **Header**: Titulo de la app con gradiente
- **Lista de Zapatillas**: Scroll vertical con tarjetas
- **Tarjeta de Producto**: Muestra modelo, marca, talla y precio

### Estados
- **Cargando**: Spinner mientras se obtienen datos
- **Error**: Mensaje de error si falla la API
- **Vacío**: Mensaje si no hay productos

## 🎨 Diseño

- **Colores**: Gradiente morado (667eea → 764ba2)
- **Material 3**: Componentes modernos
- **Responsive**: Se adapta a diferentes tamaños de pantalla

## 📡 API Integrada

Consume zapatillas de: `https://9d23-81-42-195-94.ngrok-free.app/api/zapatillas`

**Estructura de respuesta:**
```json
{
  "data": [
    {
      "id": 1,
      "modelo": "Nike Air Force 1",
      "marca": "Nike",
      "precio": "89.99",
      "talla": "42",
      "stock": 15
    }
  ],
  "pagination": {
    "page": 1,
    "limit": 20,
    "total": 150
  }
}
```

## 🧪 Testing

```bash
# Ejecutar tests
./gradlew test

# Ejecutar tests de instrumentación
./gradlew connectedAndroidTest
```

## 📚 Tecnologías

- **Kotlin**: Lenguaje de programación
- **Compose Multiplatform**: UI declarativa
- **Ktor Client**: HTTP client
- **Kotlin Serialization**: JSON parsing
- **Coroutines**: Programación asincrónica
- **Android**: Platform nativo

## 📄 Licencia

Proyecto educativo - Urban Sales

## 👨‍💻 Autor

Desarrollado con Kotlin Multiplatform y Amper
