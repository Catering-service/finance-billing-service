$gatewayUrl = "http://localhost:8080/finance/test/load-balancing"
$totalRequests = 100

Write-Host "--- STARTING LOAD BALANCING TEST (100 REQUESTS) ---" -ForegroundColor Cyan
Write-Host "Target URL: $gatewayUrl`n"

$results = @()
$counts = @{}
$startTime = Get-Date

for ($i = 1; $i -le $totalRequests; $i++) {
    try {
        $resp = Invoke-RestMethod -Uri $gatewayUrl -Method Get
        $results += $resp

        if ($resp -match "\d{4}") {
            $port = $matches[0]
            $counts[$port]++
        }

        Write-Host "Request ${i}: Response received from instance on port $port"
    }
    catch {
        Write-Host "Request ${i}: ERROR! Please check if the Gateway is running." -ForegroundColor Red
    }
}

$endTime = Get-Date
$totalSeconds = ($endTime - $startTime).TotalSeconds

Write-Host "`n========================================" -ForegroundColor Gray
Write-Host "          TESTING REPORT SUMMARY        " -ForegroundColor White -BackgroundColor DarkBlue
Write-Host "========================================" -ForegroundColor Gray
Write-Host "Total Requests: $totalRequests"
Write-Host "Total Duration: $([Math]::Round($totalSeconds, 2)) seconds" -ForegroundColor Yellow

foreach ($port in $counts.Keys) {
    $percentage = ($counts[$port] / $totalRequests) * 100
    Write-Host "Instance (Port $port): $($counts[$port]) requests ($percentage%)" -ForegroundColor Green
}
Write-Host "========================================`n"