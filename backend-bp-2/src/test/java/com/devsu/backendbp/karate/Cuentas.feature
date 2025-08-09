Scenario: Testing valid GET cuentas endpoint
Given url 'http://localhost:8082/cuentas'
When method GET
Then status 200

Scenario: Testing valid POST cuentas endpoint
Given url 'http://localhost:8082/cuentas'
And request { 'numeroCuenta': '123123123', 'clienteId': 1, 'tipoCuenta': 'Cuenta Corriente', 'saldoInicial': 540.25, 'estado': true}
When method POST
Then status 201
And match $ contains {clienteId:"#notnull"}

