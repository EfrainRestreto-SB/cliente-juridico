# 🐛 **Guía Completa de Debug para Cliente Jurídico**

## **🎯 Estado Actual**
✅ **Aplicación corriendo en modo DEBUG**
- **Puerto aplicación**: 8081
- **Puerto debug**: 5005
- **Estado**: `Listening for transport dt_socket at address: 5005`

## **🔌 Conectar Debugger desde VS Code**

### **Paso 1: Ir a la pestaña Debug**
- Presiona `Ctrl + Shift + D` o haz clic en el ícono de "Run and Debug"

### **Paso 2: Seleccionar configuración**
- En el dropdown, selecciona: **"Debug Cliente Juridico - Attach"**

### **Paso 3: Conectar**
- Presiona `F5` o haz clic en el botón de play verde
- Deberías ver "Connected to debugger" en la consola de VS Code

## **🎯 Puntos de Debug Recomendados**

### **1. Método AccountService.process() - Línea 25**
```java
public String process(AccountRequestDto dto) {
    logger.info("Procesando cuenta para usuario: {}", dto.getUserId()); // ← BREAKPOINT AQUÍ
```

### **2. Antes de la llamada al mapper - Línea 28**
```java
String trama = AccountRpgMapper.map(dto); // ← BREAKPOINT AQUÍ
```

### **3. Después de generar la trama - Línea 29**
```java
logger.info("Trama generada exitosamente para usuario: {}, longitud: {}", 
           dto.getUserId(), trama.length()); // ← BREAKPOINT AQUÍ
```

### **4. En el AccountController.createAccount() - Línea 22**
```java
public ResponseEntity<String> createAccount(@Valid @RequestBody AccountRequestDto dto) {
    try {
        String trama = service.process(dto); // ← BREAKPOINT AQUÍ
```

## **🧪 Probar el Debug**

### **Método 1: Desde VS Code (Después de conectar el debugger)**
1. Coloca breakpoints en los puntos recomendados
2. Usar el REST Client de VS Code o Thunder Client
3. Hacer POST a: `http://localhost:8081/api/accounts/process`

### **Método 2: Desde PowerShell**
```powershell
# Ejecutar después de conectar el debugger
Invoke-RestMethod -Uri "http://localhost:8081/api/accounts/process" -Method POST -Body (Get-Content "test-request-completo.json" -Raw) -ContentType "application/json"
```

### **Método 3: Desde Postman**
- Usar la colección que ya creamos
- Ejecutar el request "Procesar Cliente Jurídico - Completo"

## **🔍 Variables a Inspeccionar Durante Debug**

### **En AccountService.process()**
- `dto`: Verifica que todos los campos estén llegando correctamente
- `dto.getUserId()`: Confirma el ID del usuario
- `dto.getEntidad()`: Inspecciona los datos de la entidad
- `dto.getRepresentanteLegal()`: Revisa datos del representante legal

### **En AccountRpgMapper.map()**
- `trama`: Ve cómo se va construyendo la trama paso a paso
- `entidadTrama`: Revisa la conversión de la entidad
- `representanteTrama`: Revisa la conversión del representante legal

## **🚦 Control de Ejecución**

### **Comandos de Debug**
- **F5**: Continue (continuar ejecución)
- **F10**: Step Over (saltar sobre el método)
- **F11**: Step Into (entrar al método)
- **Shift+F11**: Step Out (salir del método)
- **Ctrl+Shift+F5**: Restart debugging

### **Ventanas Útiles**
- **Variables**: Ve el valor de todas las variables locales
- **Watch**: Agrega expresiones específicas para monitorear
- **Call Stack**: Ve la pila de llamadas
- **Debug Console**: Ejecuta código Java en tiempo real

## **📊 Ejemplo de Sesión de Debug**

1. **Coloca breakpoint en línea 25 de AccountService**
2. **Conecta el debugger**
3. **Envía request desde Postman**
4. **Cuando pare en el breakpoint:**
   - Inspecciona `dto` en la ventana Variables
   - En Debug Console, ejecuta: `dto.getUserId()`
   - Presiona F10 para ir línea por línea

## **🛠️ Comandos Útiles**

### **Reiniciar aplicación en debug**
```powershell
# Si necesitas reiniciar
.\start-debug.ps1
```

### **Verificar que el puerto está disponible**
```powershell
netstat -an | findstr :5005
```

### **Matar proceso si es necesario**
```powershell
Get-Process -Name "java" | Where-Object {$_.Path -like "*target*"} | Stop-Process -Force
```

## **🚨 Troubleshooting**

### **Si el debugger no se conecta:**
1. Verifica que la aplicación muestre: "Listening for transport dt_socket at address: 5005"
2. Asegúrate de que no hay firewall bloqueando el puerto 5005
3. Reinicia VS Code y vuelve a intentar

### **Si los breakpoints no funcionan:**
1. Verifica que estés en la misma versión del código
2. Asegúrate de que los breakpoints estén en líneas ejecutables (no en comentarios)
3. Recompila el proyecto: `.\mvnw.cmd compile`

## **🎉 ¡Listo para Debug!**

Ahora puedes:
- ✅ Conectar el debugger desde VS Code
- ✅ Colocar breakpoints estratégicos
- ✅ Inspeccionar variables en tiempo real
- ✅ Rastrear la ejecución paso a paso
- ✅ Ver cómo se construye la trama RPG
