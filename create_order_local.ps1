$json = '{"description":"new order"}'
$response = Invoke-RestMethod -Uri 'http://localhost:8082/orders' -Method Post -Headers @{'Content-Type'='application/json'} -Body $json
Write-Output $response
