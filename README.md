# Kotlin Multiplatform Push Notifications Demo 🚀

Este repositorio contiene una **aplicación demo (POC)** desarrollada con **Kotlin Multiplatform (KMP)** y **Compose Multiplatform**, cuyo objetivo es mostrar cómo implementar **notificaciones Push** en Android e iOS.

La idea principal es evidenciar que, aunque gran parte del código puede compartirse entre plataformas (pantalla principal, lógica común, etc.), el manejo de notificaciones Push requiere **implementaciones específicas** en cada tecnología.

### Android

<table>
  <tr>
    <td>
  <img src="https://github.com/user-attachments/assets/4db7a862-82c5-4259-b4ca-d8dc31e0e9fe" alt="Demo iOS 2" width="200"/>
    </td>
    <td>
     <img src="https://github.com/user-attachments/assets/114253d3-ee26-4d35-9bed-5640a4d35b84" alt="Demo iOS 2" width="200"/>
    </td>
    <td>
  <img src="https://github.com/user-attachments/assets/5d72b8c5-a2dd-4f7d-8e33-cc4ba19cf2d1" alt="Demo iOS 2" width="200"/>
    </td>
        <td>
  <img src="https://github.com/user-attachments/assets/135983ba-465b-4471-ba80-de3760dbf9e2" alt="Demo iOS 2" width="200"/>
    </td>

  </tr>
</table>


### iOS

<table>
  <tr>
    <td>
       <img src="https://github.com/user-attachments/assets/3fa2118e-dbeb-496b-a064-72966c4241ee" alt="Demo iOS 2" width="200"/>
    </td>
    <td>
       <img src="https://github.com/user-attachments/assets/9ee300d7-c820-4986-9e86-27c600fe4118" alt="Demo iOS 1" width="200"/>
    </td>
    <td>
      <img src="https://github.com/user-attachments/assets/bb61b915-50fd-4102-a3fe-c2eeea2b315b" alt="Demo iOS 3" width="200"/><br/>
      <img src="https://github.com/user-attachments/assets/9bc2c919-a02d-467f-8412-205ffa54f48a" alt="Demo iOS 4" width="200"/>
    </td>
        <td>
  <img src="https://github.com/user-attachments/assets/f5e7bf43-8959-4883-bb27-f94c1867a7a6" alt="Demo iOS 2" width="200"/>
    </td>

  </tr>

</table>


---

## ✨ Características principales
- **Código compartido**: Pantalla principal y lógica común en `commonMain`.
- **Implementación específica de Push**:
  - **Android** → Integración con el sistema de notificaciones nativo.
  - **iOS** → Implementación con APIs propias de iOS.
- **Multiplataforma**: Target para Android, iOS, Web y Desktop (JVM).
- **POC demostrativa**: Ejemplo práctico para entender cómo separar responsabilidades en proyectos KMP.

---

## 📂 Estructura del proyecto
- `/composeApp` → Código compartido entre plataformas.
  - `commonMain` → Lógica común y UI principal.
  - `androidMain` → Código específico para Android (notificaciones Push).
  - `iosMain` → Código específico para iOS (notificaciones Push).
  - `jvmMain` → Código específico para Desktop (JVM).
  - `wasmJsMain` → Código específico para WebAssembly.
- `/iosApp` → Punto de entrada para la aplicación iOS. Aquí también puede integrarse código SwiftUI si se requiere.

---

## ▶️ Ejecución

### Android
```
./gradlew :androidApp:installDebug
```

### iOS
Abrir el proyecto en **Xcode** y ejecutar en un simulador o dispositivo físico.

### Web
```
./gradlew :composeApp:wasmJsBrowserDevelopmentRun
```

### Desktop (JVM)
Ejecutar la aplicación desde el módulo jvmMain.



