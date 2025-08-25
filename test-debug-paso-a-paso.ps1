# Script para probar debug paso a paso
Write-Host "🐛 INICIANDO PRUEBA DE DEBUG" -ForegroundColor Cyan
Write-Host "================================" -ForegroundColor Cyan

Write-Host "`n📋 PASO 1: Verificando conexión del debugger..." -ForegroundColor Yellow

# Verificar si VS Code está conectado al debugger
$debugConnection = netstat -an | findstr ":5005"
if ($debugConnection -like "*ESTABLISHED*") {
    Write-Host "✅ Debugger conectado correctamente" -ForegroundColor Green
} else {
    Write-Host "⚠️  Debugger no conectado. Conecta desde VS Code:" -ForegroundColor Red
    Write-Host "   1. Ctrl+Shift+D" -ForegroundColor White
    Write-Host "   2. Seleccionar '🐛 Debug Cliente Juridico - Attach'" -ForegroundColor White
    Write-Host "   3. Presionar F5" -ForegroundColor White
    Write-Host "`n   Presiona cualquier tecla cuando hayas conectado el debugger..." -ForegroundColor Yellow
    $null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
}

Write-Host "`n📋 PASO 2: Colocando breakpoints..." -ForegroundColor Yellow
Write-Host "   🎯 Coloca breakpoints en estas líneas:" -ForegroundColor White
Write-Host "   - AccountController.java línea 29: System.out.println('🎯 DEBUG: Entrando al controlador...')" -ForegroundColor White
Write-Host "   - AccountController.java línea 33: String trama = service.process(dto);" -ForegroundColor White
Write-Host "   - AccountService.java línea 25: logger.info('Procesando cuenta...')" -ForegroundColor White

Write-Host "`n   Presiona cualquier tecla cuando hayas colocado los breakpoints..." -ForegroundColor Yellow
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")

Write-Host "`n📋 PASO 3: Enviando request que activará los breakpoints..." -ForegroundColor Yellow

$headers = @{
    "Content-Type" = "application/json"
}

$body = Get-Content "test-request-completo.json" -Raw

try {
    Write-Host "   🚀 Enviando POST a http://localhost:8081/api/accounts/process..." -ForegroundColor Cyan
    Write-Host "   ⏸️  DEBERÍA PAUSAR EN EL BREAKPOINT AHORA!" -ForegroundColor Red -BackgroundColor Yellow
    
    $response = Invoke-RestMethod -Uri "http://localhost:8081/api/accounts/process" -Method POST -Body $body -Headers $headers
    
    Write-Host "`n✅ Response recibida:" -ForegroundColor Green
    Write-Host "📏 Longitud: $($response.Length)" -ForegroundColor Cyan
    Write-Host "📄 Primeros 100 caracteres: $($response.Substring(0, [Math]::Min(100, $response.Length)))" -ForegroundColor White
} catch {
    Write-Host "❌ Error en la request: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n🎉 Prueba de debug completada!" -ForegroundColor Green
