# Script para ejecutar la aplicación en modo debug
# Usar: .\start-debug.ps1

Write-Host "🐛 Iniciando Cliente Jurídico en modo DEBUG..." -ForegroundColor Cyan

# Configuración de variables de entorno
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.7.6-hotspot"
$env:MAVEN_OPTS = "-Xdebug -Xrunjdwp:transport=dt_socket,server=y,suspend=n,address=5005"

Write-Host "🔧 Configuración de Debug:" -ForegroundColor Yellow
Write-Host "   - Puerto de aplicación: 8081" -ForegroundColor White
Write-Host "   - Puerto de debug: 5005" -ForegroundColor White
Write-Host "   - Modo suspend: No (la app inicia inmediatamente)" -ForegroundColor White

Write-Host "`n📡 Para conectar el debugger desde VS Code:" -ForegroundColor Green
Write-Host "   1. Ir a la pestaña 'Run and Debug' (Ctrl+Shift+D)" -ForegroundColor White
Write-Host "   2. Seleccionar 'Debug Cliente Juridico - Attach'" -ForegroundColor White
Write-Host "   3. Presionar F5 o hacer clic en el botón de play" -ForegroundColor White

Write-Host "`n🚀 Iniciando aplicación..." -ForegroundColor Green

# Cambiar al directorio del proyecto
Set-Location "c:\Users\user\Documents\Proyectos\Davivienda\cliente-juridico"

# Ejecutar Maven con Spring Boot
.\mvnw.cmd spring-boot:run
