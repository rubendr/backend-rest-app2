$json = '{"name":"Test User"}'
$response = Invoke-RestMethod -Uri 'http://localhost:8080/api/users' -Method Post -Headers @{'Content-Type'='application/json'} -Body $json
Write-Output $response
