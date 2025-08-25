# Cliente Juridico - Davivienda

## Descripción

Este es un microservicio Spring Boot desarrollado para Davivienda que procesa información de cuentas y las convierte a formato de trama RPG. El servicio recibe datos de cuentas a través de una API REST y genera tramas con formato fijo para integración con sistemas legacy.

**Configurado para deployment en Apache TomEE con Java 11.**

## Funcionalidades

- **Procesamiento de Persona Jurídica**: Convierte datos completos de persona jurídica a formato de trama RPG
- **Datos Financieros y Regulatorios**: Procesa información financiera, accionistas, directivos y datos regulatorios
- **Validación de Datos**: Valida los campos de entrada usando Java Bean Validation
- **API REST**: Expone endpoints HTTP para el procesamiento
- **Logging**: Registra todas las operaciones para auditoría
- **Health Check**: Endpoint para verificar el estado del servicio
- **Deployment WAR**: Preparado para Apache TomEE

## Arquitectura

El proyecto sigue los principios de **Arquitectura Hexagonal** (Clean Architecture):

```
├── application/
│   └── service/         # Lógica de negocio
├── domain/
│   └── model/          # Modelos del dominio
├── infrastructure/
│   └── mapper/         # Mappers y adaptadores
└── web/
    ├── controller/     # Controladores REST
    └── dto/           # DTOs de entrada/salida
        └── in/        # DTOs de entrada (DatosPersonaJuridicaDto, etc.)
```

## Formato de Trama RPG

La trama generada tiene el siguiente formato con posiciones fijas:

| Campo | Posición | Longitud | Descripción |
|-------|----------|----------|-------------|
| Usuario ID | 1-10 | 10 | Identificador del usuario |
| Programa | 11-20 | 10 | Código del programa |
| Fecha/Hora | 21-40 | 20 | Timestamp de la operación |
| Código Pantalla | 41-45 | 5 | Código de pantalla |
| Código Operación | 46-50 | 5 | Código de operación |
| Flag Revaluación | 51 | 1 | Indicador de revaluación (Y/N) |
| Número Cuenta | 52-66 | 15 | Número de cuenta |

## Tecnologías Utilizadas

- **Java 11**: Lenguaje de programación (compatible con TomEE)
- **Spring Boot 2.7.18**: Framework principal (compatible con Java 11)
- **Spring Web**: Para crear la API REST
- **Spring Validation**: Para validación de datos (javax.validation)
- **Maven**: Gestión de dependencias y build
- **SLF4J**: Logging
- **Apache TomEE**: Servidor de aplicaciones Java EE

## Requisitos Previos

### Para Development:
- Java 11 o superior
- Maven 3.6+ (o usar el Maven Wrapper incluido)

### Para Production (TomEE):
- Apache TomEE 8.x o superior
- Java 11 (JRE/JDK)

## Instalación y Ejecución

### 1. Compilar el proyecto
```bash
# Usando Maven (si está instalado)
mvn clean package

# O usando Maven Wrapper (Windows)
.\mvnw.cmd clean package
```

Esto generará el archivo `cliente-juridico.war` en la carpeta `target/`.

### 2. Deployment en Apache TomEE

#### Opción A: Auto-deployment
1. Copiar el archivo `cliente-juridico.war` al directorio `webapps/` de TomEE
2. TomEE automáticamente desplegará la aplicación
3. La aplicación estará disponible en: `http://localhost:8080/cliente-juridico/`

#### Opción B: Manager GUI
1. Acceder al TomEE Manager: `http://localhost:8080/manager/`
2. Usar la sección "WAR file to deploy" para subir el archivo WAR
3. Hacer clic en "Deploy"

#### Opción C: Command Line
```bash
# Copiar el WAR al directorio webapps de TomEE
cp target/cliente-juridico.war $TOMEE_HOME/webapps/

# Reiniciar TomEE si es necesario
$TOMEE_HOME/bin/startup.sh  # Linux/Mac
$TOMEE_HOME/bin/startup.bat # Windows
```

### 3. Verificar el deployment
Una vez desplegado, verificar en:
- TomEE logs: `$TOMEE_HOME/logs/catalina.out`
- Health check: `http://localhost:8080/cliente-juridico/accounts/health`

## API Endpoints

### Procesar Persona Jurídica
**POST** `/cliente-juridico/accounts/process`

Procesa datos completos de una persona jurídica y retorna la trama RPG generada.

**Request Body:**
```json
{
  "datosGeneralesPJ": {
    "codigoSegmento": "01",
    "tipoPersona": "J",
    "codigoPais": "CO",
    "tipoDocumento": "NIT",
    "numeroDocumento": "123456789",
    "digitoVerificacion": "1",
    "primerNombre": "EMPRESA",
    "primerApellido": "EJEMPLO",
    "razonSocial": "EMPRESA EJEMPLO S.A.S."
  },
  "datosRepresentanteLegalPJ": {
    "tipoDocumentoRL": "CC",
    "numeroDocumentoRL": "12345678",
    "primerNombreRL": "JUAN",
    "primerApellidoRL": "PEREZ"
  },
  "datosFinancierosPJ": {
    "ingresosMensuales": "50000000",
    "egresosMensuales": "30000000",
    "activosLiquidos": "100000000"
  },
  "datosRegulatoriosPJ": {
    "informacionTributaria": "REGIMEN_COMUN",
    "operacionesInternacionales": "SI"
  },
  "datosAccionistasPJ": [
    {
      "tipoDocumento": "CC",
      "numeroDocumento": "87654321",
      "primerNombre": "MARIA",
      "primerApellido": "GONZALEZ",
      "participacion": "60.5"
    }
  ],
  "datosDirectivosPJ": [
    {
      "tipoDocumento": "CE",
      "numeroDocumento": "11111111",
      "primerNombre": "CARLOS",
      "primerApellido": "RODRIGUEZ",
      "cargo": "PRESIDENTE"
    }
  ],
  "datosControlantePJ": [
    {
      "tipoDocumento": "CC",
      "numeroDocumento": "99999999",
      "primerNombre": "ANA",
      "primerApellido": "MARTINEZ",
      "tipoControl": "ACCIONARIO"
    }
  ],
  "datosReferenciasBancarias": [
    {
      "entidadFinanciera": "BANCO_EJEMPLO",
      "tipoProducto": "CUENTA_CORRIENTE",
      "numeroProducto": "1234567890"
    }
  ],
  "datosReferenciasComerciales": [
    {
      "nombreEmpresa": "PROVEEDOR_EJEMPLO",
      "tipoRelacion": "PROVEEDOR",
      "tiempoRelacion": "2_AÑOS"
    }
  ],
  "datosExclusivosBanco": {
    "codigoOficina": "001",
    "codigoAsesor": "A123",
    "fechaVinculacion": "2024-01-15"
  }
}
```

**Response:**
```
Trama RPG generada con los datos de la persona jurídica procesados exitosamente.
```

### Health Check
**GET** `/cliente-juridico/accounts/health`

Verifica que el servicio está funcionando.

**Response:**
```
Cliente Juridico Service is running
```

### Actuator Endpoints (Production Monitoring)
- **Health**: `/cliente-juridico/actuator/health`
- **Info**: `/cliente-juridico/actuator/info`

## Estructura de DTOs

El sistema utiliza una estructura compleja de DTOs para manejar todos los datos de persona jurídica:

### DTO Principal
- **DatosPersonaJuridicaDto**: DTO principal que contiene todas las categorías de datos

### DTOs de Categorías
- **DatosGeneralesPJDto**: Información básica de la persona jurídica
- **DatosRepresentanteLegalPJDto**: Datos del representante legal
- **DatosFinancierosPJDto**: Información financiera (ingresos, egresos, activos)
- **DatosRegulatoriosPJDto**: Datos regulatorios y tributarios
- **DatosAccionistasPJDto**: Lista de accionistas
- **DatosDirectivosPJDto**: Lista de directivos
- **DatosControlantePJDto**: Lista de controlantes
- **DatosReferenciasBancariasPJDto**: Referencias bancarias
- **DatosReferenciasComerciales**: Referencias comerciales
- **DatosExclusivosBancoPJDto**: Datos exclusivos del banco

Todas las listas soportan múltiples elementos para capturar relaciones complejas (múltiples accionistas, directivos, etc.)

## Ejemplo de Uso

### cURL
```bash
curl -X POST "http://localhost:8080/cliente-juridico/accounts/process" \
  -H "Content-Type: application/json" \
  -d @ejemplo-persona-juridica.json
```

### PowerShell
```powershell
$headers = @{'Content-Type' = 'application/json'}
$body = Get-Content "ejemplo-persona-juridica.json" -Raw

Invoke-RestMethod -Uri "http://localhost:8080/cliente-juridico/accounts/process" -Method POST -Headers $headers -Body $body
```

**Archivo de ejemplo incluido:** `ejemplo-persona-juridica.json` contiene un ejemplo completo con todas las categorías de datos.

## Validaciones

El sistema valida automáticamente todos los campos de entrada usando Bean Validation. Las validaciones incluyen:

### Datos Generales
- Campos requeridos: `codigoSegmento`, `tipoPersona`, `numeroDocumento`
- Formatos específicos para tipos de documento y códigos país

### Datos Financieros
- Valores numéricos para montos (ingresos, egresos, activos)
- Rangos válidos según regulaciones bancarias

### Datos de Personas (Representante Legal, Accionistas, Directivos)
- Formatos de documentos de identificación
- Nombres y apellidos requeridos
- Validaciones específicas por tipo de relación

### Listas Dinámicas
- Múltiples accionistas con validación de participación total
- Múltiples directivos con cargos únicos
- Referencias bancarias y comerciales opcionales pero validadas

Todas las validaciones siguen estándares bancarios colombianos y regulaciones de Davivienda.

## Configuración TomEE

### Variables de Entorno (Opcional)
```bash
# Para configurar el puerto de TomEE (por defecto 8080)
export CATALINA_OPTS="-Dserver.port=8080"

# Para configurar el contexto de la aplicación
# El contexto se define por el nombre del archivo WAR
```

### Configuración Avanzada
Para configuraciones avanzadas, modificar `application.properties`:

```properties
# Configuración de logging
logging.level.com.personajuridica.rpg=INFO
logging.level.org.springframework=WARN

# Actuator endpoints (para monitoreo)
management.endpoints.web.exposure.include=health,info
management.endpoint.health.show-details=when-authorized
```

## Estructura del Proyecto WAR

```
cliente-juridico.war
├── WEB-INF/
│   ├── web.xml                    # Descriptor de aplicación web
│   ├── classes/                   # Clases Java compiladas
│   │   ├── com/example/rpg/       # Código de la aplicación
│   │   └── application.properties # Configuración
│   └── lib/                       # Librerías JAR dependencias
├── META-INF/
│   └── MANIFEST.MF               # Manifiesto del JAR
└── static/                       # Recursos estáticos (si los hay)
```

## Troubleshooting

### Problemas Comunes

1. **Error de contexto duplicado**
   - Verificar que no hay otra versión del WAR desplegada
   - Limpiar el directorio `webapps/` y `work/` de TomEE

2. **Error de Java Version**
   - Verificar que TomEE esté ejecutándose con Java 11+
   - Comprobar: `$JAVA_HOME` apunta a JDK 11+

3. **Error de dependencias**
   - Verificar que todas las librerías estén incluidas en `WEB-INF/lib/`
   - El WAR es self-contained (incluye todas las dependencias)

4. **Error de puerto**
   - Verificar que el puerto 8080 esté disponible
   - Cambiar puerto en `$TOMEE_HOME/conf/server.xml` si es necesario

### Logs
- **TomEE logs**: `$TOMEE_HOME/logs/catalina.out`
- **Aplicación logs**: Se muestran en catalina.out con el formato configurado

## Testing

### Compilar y ejecutar pruebas
```bash
mvn test
# O
.\mvnw.cmd test
```

### Pruebas de integración en TomEE
1. Desplegar el WAR en TomEE de desarrollo
2. Utilizar el archivo `ejemplo-persona-juridica.json` para pruebas
3. Ejecutar pruebas contra el endpoint `/accounts/process`
4. Verificar logs de la aplicación y formato de trama RPG generada

## Contacto

- **Proyecto**: Cliente Juridico Davivienda
- **Versión**: 1.0-SNAPSHOT
- **Target**: Apache TomEE + Java 11
- **Autor**: Equipo de Desarrollo Davivienda

## Deployment Checklist

- [ ] Java 11+ instalado en el servidor
- [ ] Apache TomEE 8.x+ instalado y configurado
- [ ] Archivo `cliente-juridico.war` generado sin errores
- [ ] WAR copiado a `$TOMEE_HOME/webapps/`
- [ ] TomEE reiniciado
- [ ] Health check responde: `GET /cliente-juridico/accounts/health`
- [ ] Endpoint principal responde: `POST /cliente-juridico/accounts/process`
- [ ] Prueba con archivo ejemplo: `ejemplo-persona-juridica.json`
- [ ] Logs revisados para errores
