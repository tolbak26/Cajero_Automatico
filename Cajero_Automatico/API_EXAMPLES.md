# Ejemplos de API - Cajero Automático

Este archivo contiene ejemplos prácticos para probar todas las funcionalidades del sistema.

## Datos de Cuentas de Prueba

### Cuenta 1
- **Número:** 1001
- **PIN:** 1234
- **Saldo Inicial:** $1,000,000
- **Tipo:** Ahorros
- **Cliente:** Juan Pérez

### Cuenta 2
- **Número:** 1002
- **PIN:** 5678
- **Saldo Inicial:** $500,000
- **Tipo:** Corriente
- **Cliente:** María García

---

## 1. Consultar Saldo

### Request
```json
POST http://localhost:8080/api/cajero/consultar-saldo
Content-Type: application/json

{
  "numeroCuenta": "1001",
  "pin": "1234"
}
```

### Response Exitosa
```json
{
  "exito": true,
  "mensaje": "Saldo consultado exitosamente",
  "data": 1000000.0
}
```

### cURL
```bash
curl -X POST http://localhost:8080/api/cajero/consultar-saldo \
  -H "Content-Type: application/json" \
  -d "{\"numeroCuenta\":\"1001\",\"pin\":\"1234\"}"
```

---

## 2. Realizar Retiro

### Request
```json
POST http://localhost:8080/api/cajero/retiro
Content-Type: application/json

{
  "numeroCuenta": "1001",
  "pin": "1234",
  "monto": 50000
}
```

### Response Exitosa
```json
{
  "exito": true,
  "mensaje": "Retiro realizado exitosamente",
  "data": {
    "id": "TRX00000001",
    "tipo": "RETIRO",
    "monto": 50000.0,
    "fecha": "2025-10-20T22:06:55",
    "numeroCuenta": "1001",
    "saldoAnterior": 1000000.0,
    "saldoNuevo": 950000.0,
    "descripcion": "Retiro en cajero automático"
  }
}
```

### cURL
```bash
curl -X POST http://localhost:8080/api/cajero/retiro \
  -H "Content-Type: application/json" \
  -d "{\"numeroCuenta\":\"1001\",\"pin\":\"1234\",\"monto\":50000}"
```

---

## 3. Realizar Depósito

### Request
```json
POST http://localhost:8080/api/cajero/deposito
Content-Type: application/json

{
  "numeroCuenta": "1002",
  "monto": 100000
}
```

### Response Exitosa
```json
{
  "exito": true,
  "mensaje": "Depósito realizado exitosamente",
  "data": {
    "id": "TRX00000002",
    "tipo": "DEPOSITO",
    "monto": 100000.0,
    "fecha": "2025-10-20T22:06:55",
    "numeroCuenta": "1002",
    "saldoAnterior": 500000.0,
    "saldoNuevo": 600000.0,
    "descripcion": "Depósito en cajero automático"
  }
}
```

### cURL
```bash
curl -X POST http://localhost:8080/api/cajero/deposito \
  -H "Content-Type: application/json" \
  -d "{\"numeroCuenta\":\"1002\",\"monto\":100000}"
```

---

## 4. Realizar Transferencia

### Request
```json
POST http://localhost:8080/api/cajero/transferencia
Content-Type: application/json

{
  "numeroCuentaOrigen": "1001",
  "numeroCuentaDestino": "1002",
  "pin": "1234",
  "monto": 75000
}
```

### Response Exitosa
```json
{
  "exito": true,
  "mensaje": "Transferencia realizada exitosamente",
  "data": {
    "id": "TRX00000003",
    "tipo": "TRANSFERENCIA",
    "monto": 75000.0,
    "fecha": "2025-10-20T22:06:55",
    "numeroCuenta": "1001",
    "cuentaDestino": "1002",
    "saldoAnterior": 1000000.0,
    "saldoNuevo": 925000.0,
    "descripcion": "Transferencia a cuenta 1002"
  }
}
```

### cURL
```bash
curl -X POST http://localhost:8080/api/cajero/transferencia \
  -H "Content-Type: application/json" \
  -d "{\"numeroCuentaOrigen\":\"1001\",\"numeroCuentaDestino\":\"1002\",\"pin\":\"1234\",\"monto\":75000}"
```

---

## 5. Obtener Historial de Transacciones

### Request
```json
POST http://localhost:8080/api/cajero/historial
Content-Type: application/json

{
  "numeroCuenta": "1001",
  "pin": "1234"
}
```

### Response Exitosa
```json
{
  "exito": true,
  "mensaje": "Historial obtenido exitosamente",
  "data": [
    {
      "id": "TRX00000001",
      "tipo": "CONSULTA_SALDO",
      "monto": 0.0,
      "fecha": "2025-10-20T22:00:00",
      "numeroCuenta": "1001",
      "saldoAnterior": 1000000.0,
      "saldoNuevo": 1000000.0,
      "descripcion": "Consulta de saldo"
    },
    {
      "id": "TRX00000002",
      "tipo": "RETIRO",
      "monto": 50000.0,
      "fecha": "2025-10-20T22:05:00",
      "numeroCuenta": "1001",
      "saldoAnterior": 1000000.0,
      "saldoNuevo": 950000.0,
      "descripcion": "Retiro en cajero automático"
    }
  ]
}
```

### cURL
```bash
curl -X POST http://localhost:8080/api/cajero/historial \
  -H "Content-Type: application/json" \
  -d "{\"numeroCuenta\":\"1001\",\"pin\":\"1234\"}"
```

---

## 6. Listar Todas las Cuentas

### Request
```json
GET http://localhost:8080/api/cuentas
```

### Response Exitosa
```json
{
  "exito": true,
  "mensaje": "Cuentas obtenidas exitosamente",
  "data": [
    {
      "numeroCuenta": "1001",
      "tipoCuenta": "AHORROS",
      "saldo": 1000000.0,
      "activa": true,
      "cliente": {
        "id": "1",
        "nombre": "Juan",
        "apellido": "Pérez",
        "documentoIdentidad": "123456789",
        "telefono": "3001234567",
        "email": "juan@email.com"
      }
    },
    {
      "numeroCuenta": "1002",
      "tipoCuenta": "CORRIENTE",
      "saldo": 500000.0,
      "activa": true,
      "cliente": {
        "id": "2",
        "nombre": "María",
        "apellido": "García",
        "documentoIdentidad": "987654321",
        "telefono": "3009876543",
        "email": "maria@email.com"
      }
    }
  ]
}
```

### cURL
```bash
curl -X GET http://localhost:8080/api/cuentas
```

---

## 7. Obtener Cuenta Específica

### Request
```json
GET http://localhost:8080/api/cuentas/1001
```

### Response Exitosa
```json
{
  "exito": true,
  "mensaje": "Cuenta encontrada",
  "data": {
    "numeroCuenta": "1001",
    "tipoCuenta": "AHORROS",
    "saldo": 1000000.0,
    "activa": true,
    "fechaCreacion": "2025-10-20T20:00:00",
    "cliente": {
      "id": "1",
      "nombre": "Juan",
      "apellido": "Pérez",
      "documentoIdentidad": "123456789",
      "telefono": "3001234567",
      "email": "juan@email.com"
    },
    "transacciones": []
  }
}
```

### cURL
```bash
curl -X GET http://localhost:8080/api/cuentas/1001
```

---

## 8. Crear Nueva Cuenta

### Request
```json
POST http://localhost:8080/api/cuentas
Content-Type: application/json

{
  "numeroCuenta": "1003",
  "tipoCuenta": "AHORROS",
  "pin": "9999",
  "cliente": {
    "id": "3",
    "nombre": "Carlos",
    "apellido": "López",
    "documentoIdentidad": "456789123",
    "telefono": "3005556677",
    "email": "carlos@email.com"
  }
}
```

### Response Exitosa
```json
{
  "exito": true,
  "mensaje": "Cuenta creada exitosamente",
  "data": {
    "numeroCuenta": "1003",
    "tipoCuenta": "AHORROS",
    "saldo": 0.0,
    "activa": true,
    "fechaCreacion": "2025-10-20T22:06:55",
    "cliente": {
      "id": "3",
      "nombre": "Carlos",
      "apellido": "López",
      "documentoIdentidad": "456789123",
      "telefono": "3005556677",
      "email": "carlos@email.com"
    }
  }
}
```

### cURL
```bash
curl -X POST http://localhost:8080/api/cuentas \
  -H "Content-Type: application/json" \
  -d "{\"numeroCuenta\":\"1003\",\"tipoCuenta\":\"AHORROS\",\"pin\":\"9999\",\"cliente\":{\"id\":\"3\",\"nombre\":\"Carlos\",\"apellido\":\"López\",\"documentoIdentidad\":\"456789123\",\"telefono\":\"3005556677\",\"email\":\"carlos@email.com\"}}"
```

---

## Casos de Error

### PIN Incorrecto
```json
{
  "exito": false,
  "mensaje": "PIN incorrecto",
  "data": null
}
```

### Saldo Insuficiente
```json
{
  "exito": false,
  "mensaje": "Saldo insuficiente",
  "data": null
}
```

### Cuenta No Encontrada
```json
{
  "exito": false,
  "mensaje": "Cuenta no encontrada",
  "data": null
}
```

### Monto Inválido
```json
{
  "exito": false,
  "mensaje": "El monto debe ser mayor a cero",
  "data": null
}
```

---

## Secuencia de Prueba Completa

1. **Listar todas las cuentas** para ver el estado inicial
2. **Consultar saldo** de la cuenta 1001
3. **Realizar un retiro** de $50,000 de la cuenta 1001
4. **Realizar un depósito** de $100,000 en la cuenta 1002
5. **Realizar una transferencia** de $75,000 de 1001 a 1002
6. **Obtener historial** de transacciones de la cuenta 1001
7. **Crear una nueva cuenta** 1003
8. **Consultar saldo** de la nueva cuenta

---

## Herramientas Recomendadas para Probar la API

- **Postman**: [https://www.postman.com/](https://www.postman.com/)
- **Insomnia**: [https://insomnia.rest/](https://insomnia.rest/)
- **Thunder Client**: Extensión de VS Code
- **cURL**: Línea de comandos
- **HTTPie**: [https://httpie.io/](https://httpie.io/)

---

## Notas Importantes

- Todos los endpoints que requieren autenticación necesitan el **número de cuenta** y el **PIN**
- Los depósitos NO requieren PIN (simulando depósito en efectivo)
- Las transferencias requieren que ambas cuentas estén activas
- El historial de transacciones incluye consultas de saldo, retiros, depósitos y transferencias
- Los montos deben ser mayores a cero
- Los IDs de transacción son generados automáticamente en formato TRX00000001, TRX00000002, etc.
