# 🚀 **Guía para Probar el API Cliente Jurídico con Postman**

## **📋 Configuración Inicial**

### **1. URL Base de la aplicación**
```
http://localhost:8080
```

### **2. Endpoints disponibles**

#### **🔍 Health Check (GET)**
- **URL**: `http://localhost:8080/api/accounts/health`
- **Método**: `GET`
- **Respuesta esperada**: `"OK"`

#### **📤 Procesar Cliente Jurídico (POST)**
- **URL**: `http://localhost:8080/api/accounts/process`
- **Método**: `POST`
- **Content-Type**: `application/json`

## **📝 Configuración en Postman**

### **Prueba 1: Health Check**
1. **Crear nueva request**
   - Método: `GET`
   - URL: `http://localhost:8080/api/accounts/health`
   
2. **Enviar request**
   - Debería devolver: `"OK"`

### **Prueba 2: Procesar Cliente Jurídico**
1. **Crear nueva request**
   - Método: `POST`
   - URL: `http://localhost:8080/api/accounts/process`

2. **Configurar Headers**
   - `Content-Type: application/json`

3. **Configurar Body**
   - Seleccionar: `raw`
   - Tipo: `JSON`
   - Copiar el siguiente JSON:

```json
{
  "userId": "USER001",
  "program": "JURIDICO",
  "timeDate": "20250811142500",
  "screenCode": "JUR01",
  "operationCode": "CRE01",
  "entidad": {
    "usoInternoIbs": "S",
    "empresaCotizaEnBolsa": "EMPRESAX",
    "tipoIdentificacion": "NIT",
    "flagLenguaje": "S",
    "tipoCliente": "J",
    "tipoEntidad": "SOCIEDAD",
    "numeroCliente": "123456789",
    "claseEntidad": "RESPONSABILIDAD_LTDA",
    "nivelRiesgo": "BAJO",
    "nombreRazonSocial": "EMPRESA EJEMPLO SOCIEDAD LIMITADA",
    "direccion1": "CARRERA 15 # 93-45 OFICINA 501",
    "direccion2": "CENTRO EMPRESARIAL TORRES DEL NORTE",
    "direccion3": "CHAPINERO BOGOTA DC",
    "numeroIdentificacion": "9001234567",
    "telefonoEntidad": "6013456789",
    "correoElectronico": "contacto@empresaejemplo.com.co",
    "detallesIngresosNoOperacionales": "INVERSIONES Y RENDIMIENTOS",
    "codigoNegocios": "4511",
    "origenRecursos": "LICI"
  },
  "representanteLegal": {
    "nombre": "CARLOS ANDRES RODRIGUEZ MARTINEZ",
    "direccion": "CALLE 85 # 20-15 APARTAMENTO 301",
    "numeroIdentificacion": "79123456789",
    "fechaExpedicionDia": "15",
    "fechaExpedicionMes": "03",
    "fechaExpedicionAnio": "2010",
    "telefonoCelular": "3201234567",
    "telefonoFijo": "6012345678",
    "correoElectronico": "carlos.rodriguez@empresaejemplo.com.co",
    "direccionTrabajo1": "CARRERA 15 # 93-45 OFICINA 501",
    "direccionTrabajo2": "CENTRO EMPRESARIAL TORRES DEL NORTE",
    "direccionTrabajo3": "CHAPINERO BOGOTA DC",
    "fechaNacimientoDia": "22",
    "fechaNacimientoMes": "07",
    "fechaNacimientoAnio": "1985",
    "primerNombre": "CARLOS ANDRES",
    "primerApellido": "RODRIGUEZ",
    "descripcionActividadEconomica": "ADMINISTRACION EMPRESARIAL",
    "paisNacimiento": "CO",
    "paisTrabajo": "COLOMBIA"
  },
  "informacionFinanciera": {
    "fechaCorteDia": "31",
    "fechaCorteMes": "12",
    "fechaCorteAnio": "2024",
    "ingresoMensual": 50000000.00
  },
  "relacionPep": {
    "relacionConPep": "N",
    "codigoRelacionPep": ""
  }
}
```

## **🎯 Respuestas Esperadas**

### **✅ Respuesta Exitosa (200 OK)**
```
USER001JURIDICO20250811142500JUR01CRE01S...{trama completa}
```

### **❌ Respuesta de Error (400 Bad Request)**
Si algún campo requerido está vacío o mal formateado:
```json
{
  "timestamp": "2025-08-11T14:25:00.000+00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/api/accounts/process"
}
```

## **🧪 Casos de Prueba Adicionales**

### **Prueba con datos mínimos**
```json
{
  "userId": "TEST001",
  "program": "JURIDICO",
  "timeDate": "20250811120000",
  "screenCode": "JUR01",
  "operationCode": "CRE01",
  "entidad": {
    "tipoIdentificacion": "NIT",
    "tipoCliente": "J",
    "numeroIdentificacion": "1234567890",
    "nombreRazonSocial": "EMPRESA TEST",
    "direccion1": "DIRECCION TEST"
  },
  "representanteLegal": {
    "nombre": "JUAN PEREZ",
    "numeroIdentificacion": "12345678"
  },
  "informacionFinanciera": {
    "ingresoMensual": 1000000.00
  },
  "relacionPep": {
    "relacionConPep": "N"
  }
}
```

## **🔧 Troubleshooting**

### **Error de Conexión**
- Verificar que la aplicación esté ejecutándose en `http://localhost:8080`
- Revisar los logs de la aplicación

### **Error 400 - Bad Request**
- Verificar que todos los campos requeridos estén presentes
- Revisar el formato de fechas y números
- Validar que el JSON esté bien formateado

### **Error 500 - Internal Server Error**
- Revisar los logs de la aplicación
- Verificar que el mapper esté funcionando correctamente

## **📊 Logs de la Aplicación**
Los logs mostrarán información como:
```
INFO - Procesando cuenta para usuario: USER001
INFO - Trama generada exitosamente para usuario: USER001, longitud: XXX
```
