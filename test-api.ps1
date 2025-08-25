# Script para probar el API Cliente Jurídico
# Ejecutar con: .\test-api.ps1

Write-Host "🚀 Probando API Cliente Jurídico..." -ForegroundColor Green

# Configuración
$baseUrl = "http://localhost:8081"
$headers = @{
    "Content-Type" = "application/json"
}

Write-Host "`n1️⃣ Probando Health Check..." -ForegroundColor Yellow
try {
    $healthResponse = Invoke-RestMethod -Uri "$baseUrl/api/accounts/health" -Method GET
    Write-Host "✅ Health Check: $healthResponse" -ForegroundColor Green
}
catch {
    Write-Host "❌ Error en Health Check: $($_.Exception.Message)" -ForegroundColor Red
    exit 1
}

Write-Host "`n2️⃣ Probando procesamiento de cliente jurídico..." -ForegroundColor Yellow

$body = @{
    userId = "TEST001"
    program = "JURIDICO"
    timeDate = "20250811120000"
    screenCode = "JUR01"
    operationCode = "CRE01"
    entidad = @{
        tipoIdentificacion = "NIT"
        tipoCliente = "J"
        numeroIdentificacion = "1234567890"
        nombreRazonSocial = "EMPRESA TEST POSTMAN"
        direccion1 = "DIRECCION TEST"
    }
    representanteLegal = @{
        nombre = "JUAN PEREZ LOPEZ"
        numeroIdentificacion = "12345678"
    }
    informacionFinanciera = @{
        ingresoMensual = 1000000.00
    }
    relacionPep = @{
        relacionConPep = "N"
    }
} | ConvertTo-Json -Depth 5

try {
    $processResponse = Invoke-RestMethod -Uri "$baseUrl/api/accounts/process" -Method POST -Body $body -Headers $headers
    Write-Host "✅ Procesamiento exitoso!" -ForegroundColor Green
    Write-Host "📋 Trama generada:" -ForegroundColor Cyan
    Write-Host $processResponse -ForegroundColor White
    Write-Host "`n📏 Longitud de la trama: $($processResponse.Length) caracteres" -ForegroundColor Cyan
}
catch {
    Write-Host "❌ Error en procesamiento: $($_.Exception.Message)" -ForegroundColor Red
    if ($_.Exception.Response) {
        Write-Host "📄 Respuesta del servidor:" -ForegroundColor Yellow
        $errorResponse = $_.Exception.Response.GetResponseStream()
        $reader = New-Object System.IO.StreamReader($errorResponse)
        Write-Host $reader.ReadToEnd() -ForegroundColor Red
    }
}

Write-Host "`n🎉 Pruebas completadas!" -ForegroundColor Green
