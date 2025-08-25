Write-Host "🐛 INICIANDO PRUEBA DE DEBUG" -ForegroundColor Cyan
Write-Host "================================" -ForegroundColor Cyan

Write-Host "`n📋 PASO 1: Verificando estado..." -ForegroundColor Yellow
$debugPort = netstat -an | findstr ":5005"
if ($debugPort) {
    Write-Host "✅ Puerto 5005 disponible para debug" -ForegroundColor Green
} else {
    Write-Host "❌ Puerto 5005 no disponible" -ForegroundColor Red
}

Write-Host "`n📋 PASO 2: Instrucciones para VS Code..." -ForegroundColor Yellow
Write-Host "   1. Abrir VS Code" -ForegroundColor White
Write-Host "   2. Presionar Ctrl+Shift+D" -ForegroundColor White
Write-Host "   3. Seleccionar '🐛 Debug Cliente Juridico - Attach'" -ForegroundColor White
Write-Host "   4. Presionar F5" -ForegroundColor White
Write-Host "   5. Colocar breakpoints en:" -ForegroundColor White
Write-Host "      - AccountController.java línea 29" -ForegroundColor Cyan
Write-Host "      - AccountController.java línea 33" -ForegroundColor Cyan

Write-Host "`n📋 PASO 3: Enviando request de prueba..." -ForegroundColor Yellow

$headers = @{"Content-Type" = "application/json"}
$body = Get-Content "test-request-completo.json" -Raw

Write-Host "   🚀 Enviando request..." -ForegroundColor Cyan
Write-Host "   ⏸️  DEBERÍA PAUSAR EN EL BREAKPOINT!" -ForegroundColor Red -BackgroundColor Yellow

$response = Invoke-RestMethod -Uri "http://localhost:8081/api/accounts/process" -Method POST -Body $body -Headers $headers

Write-Host "`n✅ Response recibida!" -ForegroundColor Green
Write-Host "📏 Longitud: $($response.Length)" -ForegroundColor Cyan

Write-Host "`n🎉 Si pausó en VS Code, ¡el debug funciona!" -ForegroundColor Green
