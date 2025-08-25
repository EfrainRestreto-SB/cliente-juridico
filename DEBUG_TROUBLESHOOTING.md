# 🐛 GUÍA RÁPIDA: ¿Por qué no funciona el debug desde Postman?

## 🔍 **DIAGNÓSTICO RÁPIDO**

### ✅ **LO QUE YA ESTÁ FUNCIONANDO:**
- ✅ Aplicación corriendo en modo debug (puerto 5005)
- ✅ API respondiendo en puerto 8081
- ✅ Postman enviando requests correctamente
- ✅ Logs apareciendo en consola

### ❌ **LO QUE FALTA:**
- ❌ **VS Code NO está conectado al debugger**

## 🚀 **SOLUCIÓN PASO A PASO:**

### **PASO 1: Conectar VS Code al Debugger**
```
1. En VS Code: Ctrl + Shift + D (o click en Run and Debug)
2. En el dropdown, seleccionar: "🐛 Debug Cliente Juridico - Attach"
3. Presionar F5 o click en el botón de play verde
4. En la consola de VS Code debería aparecer: "Attached to remote target"
```

### **PASO 2: Colocar Breakpoints**
Coloca breakpoints en estas líneas específicas:

**AccountController.java:**
- Línea 29: `System.out.println("🎯 DEBUG: Entrando al controlador...");`
- Línea 33: `String trama = service.process(dto);`

**AccountService.java:**
- Línea 25: `logger.info("Procesando cuenta para usuario: {}", dto.getUserId());`

### **PASO 3: Probar desde Postman**
- POST a: `http://localhost:8081/api/accounts/process`
- Body: Usar el JSON de `test-request-completo.json`
- **RESULTADO ESPERADO:** La ejecución debe pausar en el primer breakpoint

## 🔧 **VERIFICACIONES:**

### **1. Verificar conexión del debugger:**
```powershell
netstat -an | findstr :5005
# Debe mostrar: TCP 127.0.0.1:5005 0.0.0.0:0 LISTENING
```

### **2. Verificar logs en tiempo real:**
Ahora los logs incluyen mensajes especiales con 🎯 DEBUG que te ayudarán a rastrear el flujo.

### **3. Si aún no funciona:**

**Opción A: Reiniciar todo**
```powershell
# 1. Matar todos los procesos Java
Get-Process -Name "java" | Stop-Process -Force

# 2. Reiniciar aplicación
.\start-debug.ps1

# 3. Reconectar debugger en VS Code
```

**Opción B: Usar el script de debug paso a paso**
```powershell
.\test-debug-paso-a-paso.ps1
```

## 🎯 **¿CÓMO SABER SI ESTÁ FUNCIONANDO?**

### **Cuando VS Code se conecta correctamente:**
- En la barra de estado de VS Code aparece: "Attached to localhost:5005"
- Los breakpoints cambian de color rojo hueco a rojo sólido
- En la consola DEBUG aparece: "Attached to remote target"

### **Cuando haces la request desde Postman:**
- VS Code debe pausar automáticamente en el breakpoint
- La línea actual se resalta en amarillo
- Aparecen las ventanas de Variables, Watch, Call Stack

## 🆘 **TROUBLESHOOTING COMÚN:**

### **Problema:** "Cannot connect to localhost:5005"
**Solución:** La aplicación no está en modo debug
```powershell
# Verificar que veas esta línea al iniciar:
# "Listening for transport dt_socket at address: 5005"
```

### **Problema:** Los breakpoints están "grises"
**Solución:** VS Code no está conectado
```
1. Verificar que seleccionaste la configuración correcta
2. Reconectar el debugger (F5)
```

### **Problema:** El breakpoint no para la ejecución
**Solución:** 
```
1. Verificar que el breakpoint esté en una línea ejecutable (no comentarios)
2. Recompilar: .\mvnw.cmd compile
3. Reiniciar debug
```

## 🎉 **TEST FINAL:**

Una vez conectado el debugger, ejecuta:
```powershell
.\test-debug-paso-a-paso.ps1
```

Este script te guiará paso a paso y confirmará que todo está funcionando correctamente.
