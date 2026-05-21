# 🚀 Quick Start - Urban Sales App

## Requisitos Mínimos
- Android Studio Giraffe+
- JDK 11+
- SDK Android 34

## Instalación Rápida (3 pasos)

### 1️⃣ Clonar el proyecto
```bash
git clone <repo-url>
cd UrbanSalesApp
```

### 2️⃣ Sincronizar Gradle
```bash
./gradlew sync
```

### 3️⃣ Ejecutar en dispositivo/emulador
```bash
./gradlew installDebug
```

O desde Android Studio:
- Abre el proyecto
- Conecta un dispositivo Android
- Click en **Run** ▶️

## 📍 Dónde Están los Archivos Importantes

| Archivo | Ubicación | Propósito |
|---------|-----------|----------|
| **App UI** | `src/commonMain/kotlin/App.kt` | Interfaz Compose |
| **API Client** | `src/commonMain/kotlin/ApiClient.kt` | Llamadas HTTP con Ktor |
| **Modelos** | `src/commonMain/kotlin/Models.kt` | Datos de zapatillas |
| **Actividad** | `src/androidMain/kotlin/MainActivity.kt` | Punto entrada Android |
| **Permisos** | `src/androidMain/AndroidManifest.xml` | Configuración permisos |
| **Build** | `module.yaml` | Configuración Amper |

## 🔄 Cambiar URL de API

1. Abre: `src/commonMain/kotlin/ApiClient.kt`
2. Busca: `private const val BASE_URL`
3. Reemplaza la URL:
```kotlin
private const val BASE_URL = "https://tu-nueva-api.com/api/zapatillas"
```
4. Rebuild: `./gradlew clean build`

## ⚡ Comandos Útiles

```bash
# Compilar
./gradlew build

# Ejecutar tests
./gradlew test

# Limpiar cachés
./gradlew clean

# Debug en emulador
./gradlew installDebug

# Generar APK
./gradlew assembleDebug
```

## 🎨 Personalización

### Cambiar colores
Edita: `src/androidMain/res/values/colors.xml`

### Cambiar textos
Edita: `src/androidMain/res/values/strings.xml`

### Cambiar temas
Edita: `src/androidMain/res/values/themes.xml`

## 📱 Emulador Android Studio

Si no tienes emulador:
1. **Tools** → **Device Manager**
2. **Create Device** → Selecciona un Pixel 5
3. Click en **Play** ▶️

## ✅ Verificar que Funciona

1. Ejecuta la app
2. Espera que cargue el listado
3. Deberías ver al menos una zapatilla
4. Prueba scrollear

## 🆘 Problemas Comunes

| Problema | Solución |
|----------|----------|
| **Gradle no sincroniza** | `./gradlew clean` y reinicia Studio |
| **API no carga** | Verifica conexión internet y URL de API |
| **App lenta** | Usa emulador con al menos 2GB RAM |
| **Permisos denegados** | Verifica `AndroidManifest.xml` |

## 📞 Soporte

Consulta `README.md` para documentación completa.

---

**¡Listo para comenzar!** 🎉
