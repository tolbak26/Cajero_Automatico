# Sistema de Cajero Automático

Sistema de cajero automático desarrollado con Spring Boot 3.5.6 y Java 17, implementando todos los principios de Programación Orientada a Objetos (POO).

## 🎯 Proyecto Académico POO

Este proyecto demuestra la aplicación completa de los principios de POO:
- **Herencia**: 3 jerarquías completas (Account, Person, Transaction)
- **Polimorfismo**: Métodos abstractos y sobrescritos
- **Encapsulamiento**: Atributos protegidos con getters/setters
- **Abstracción**: Clases abstractas e interfaces
- **Composición**: ATM compone dispositivos (CardReader, CashDispenser, etc.)
- **Asociación**: Relaciones entre Customer, Account, Card
- **Modularidad**: Organización en paquetes Java

📖 **Ver documentación completa:** [ARQUITECTURA_POO.md](ARQUITECTURA_POO.md)

## Características

### Funcionalidades del Cajero
- ✅ Consulta de saldo
- ✅ Retiro de dinero con validación de inventario
- ✅ Depósito de dinero
- ✅ Transferencias entre cuentas
- ✅ Historial de transacciones
- ✅ Validación de PIN con bloqueo automático
- ✅ Límites diarios de retiro
- ✅ Impresión de comprobantes
- ✅ Reposición de efectivo (operación administrativa)

### Arquitectura POO
- ✅ **26+ clases** organizadas en jerarquías
- ✅ **Dispositivos del cajero**: CardReader, CashDispenser, Screen, Printer
- ✅ **Tipos de cuenta**: Ahorros (con intereses) y Corriente (con sobregiro)
- ✅ **Validadores**: PinValidator, AmountValidator
- ✅ **Transacciones polimórficas**: Retiro, Depósito, Transferencia, Consulta
- ✅ **API REST completa** para integración web

## Tecnologías Utilizadas

- **Spring Boot 3.5.6**
- **Java 17**
- **Lombok** - Para reducir código boilerplate
- **Maven** - Gestión de dependencias

## Estructura del Proyecto

```
src/
├── main/
│   ├── java/co/edu/umanizales/cajero_automatico/
│   │   ├── controller/       # Controladores REST
│   │   ├── dto/              # Data Transfer Objects
│   │   ├── model/            # Modelos de dominio
│   │   ├── service/          # Lógica de negocio
│   │   └── CajeroAutomaticoApplication.java
│   └── resources/
│       └── application.properties
└── test/
```

## Instalación y Ejecución

### Requisitos Previos

- Java 17 o superior
- Maven 3.6+ (o usar el wrapper incluido)

### Opción 1: Ejecutar Demo de Consola (Recomendado para evaluación POO)

El Demo.java ejecuta todos los casos de uso del sistema mostrando todos los principios POO:

#### Windows:
```bash
.\mvnw.cmd compile exec:java -Dexec.mainClass="co.edu.umanizales.cajero_automatico.Demo"
```

#### Linux/Mac:
```bash
./mvnw compile exec:java -Dexec.mainClass="co.edu.umanizales.cajero_automatico.Demo"
```

**El Demo incluye:**
- ✅ Consulta de saldo exitosa
- ✅ Bloqueo de tarjeta por intentos fallidos de PIN
- ✅ Retiro de efectivo
- ✅ Validación de fondos insuficientes
- ✅ Depósito de efectivo
- ✅ Transferencia entre cuentas
- ✅ Validación de montos inválidos
- ✅ Reposición de efectivo (operación administrativa)
- ✅ Diferencias entre tipos de cuenta
- ✅ Historial de transacciones

### Opción 2: Ejecutar API REST

#### Windows:
```bash
.\mvnw.cmd spring-boot:run
```

#### Linux/Mac:
```bash
./mvnw spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

Ver [API_EXAMPLES.md](API_EXAMPLES.md) para ejemplos de uso de la API.

## API Endpoints

### Operaciones del Cajero

#### 1. Consultar Saldo
```http
POST /api/cajero/consultar-saldo
Content-Type: application/json

{
  "numeroCuenta": "1001",
  "pin": "1234"
}
```

#### 2. Realizar Retiro
```http
POST /api/cajero/retiro
Content-Type: application/json

{
  "numeroCuenta": "1001",
  "pin": "1234",
  "monto": 50000
}
```

#### 3. Realizar Depósito
```http
POST /api/cajero/deposito
Content-Type: application/json

{
  "numeroCuenta": "1001",
  "monto": 100000
}
```

#### 4. Realizar Transferencia
```http
POST /api/cajero/transferencia
Content-Type: application/json

{
  "numeroCuentaOrigen": "1001",
  "numeroCuentaDestino": "1002",
  "pin": "1234",
  "monto": 75000
}
```

#### 5. Obtener Historial de Transacciones
```http
POST /api/cajero/historial
Content-Type: application/json

{
  "numeroCuenta": "1001",
  "pin": "1234"
}
```

### Gestión de Cuentas

#### 1. Listar todas las cuentas
```http
GET /api/cuentas
```

#### 2. Obtener cuenta específica
```http
GET /api/cuentas/{numeroCuenta}
```

#### 3. Crear nueva cuenta
```http
POST /api/cuentas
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

## Datos de Prueba

El sistema incluye dos cuentas de prueba:

### Cuenta 1
- **Número de cuenta:** 1001
- **Tipo:** Ahorros
- **PIN:** 1234
- **Saldo inicial:** $1,000,000
- **Cliente:** Juan Pérez

### Cuenta 2
- **Número de cuenta:** 1002
- **Tipo:** Corriente
- **PIN:** 5678
- **Saldo inicial:** $500,000
- **Cliente:** María García

## Modelos de Datos

### Cliente
```java
{
  "id": String,
  "nombre": String,
  "apellido": String,
  "documentoIdentidad": String,
  "telefono": String,
  "email": String
}
```

### Cuenta
```java
{
  "numeroCuenta": String,
  "tipoCuenta": "AHORROS" | "CORRIENTE",
  "saldo": double,
  "pin": String,
  "cliente": Cliente,
  "fechaCreacion": LocalDateTime,
  "activa": boolean,
  "transacciones": List<Transaccion>
}
```

### Transacción
```java
{
  "id": String,
  "tipo": "RETIRO" | "DEPOSITO" | "CONSULTA_SALDO" | "TRANSFERENCIA",
  "monto": double,
  "fecha": LocalDateTime,
  "numeroCuenta": String,
  "cuentaDestino": String,
  "saldoAnterior": double,
  "saldoNuevo": double,
  "descripcion": String
}
```

## Validaciones Implementadas

- ✅ Validación de PIN correcto
- ✅ Verificación de saldo suficiente para retiros y transferencias
- ✅ Validación de montos positivos
- ✅ Verificación de cuentas activas
- ✅ Validación de cuentas existentes
- ✅ Prevención de transferencias a la misma cuenta

## Ejemplos de Uso con cURL

### Consultar saldo:
```bash
curl -X POST http://localhost:8080/api/cajero/consultar-saldo \
  -H "Content-Type: application/json" \
  -d "{\"numeroCuenta\":\"1001\",\"pin\":\"1234\"}"
```

### Realizar retiro:
```bash
curl -X POST http://localhost:8080/api/cajero/retiro \
  -H "Content-Type: application/json" \
  -d "{\"numeroCuenta\":\"1001\",\"pin\":\"1234\",\"monto\":50000}"
```

### Realizar depósito:
```bash
curl -X POST http://localhost:8080/api/cajero/deposito \
  -H "Content-Type: application/json" \
  -d "{\"numeroCuenta\":\"1001\",\"monto\":100000}"
```

## 📚 Documentación Disponible

- **[ARQUITECTURA_POO.md](ARQUITECTURA_POO.md)** - Documentación completa de la arquitectura POO con listado de clases base y derivadas
- **[API_EXAMPLES.md](API_EXAMPLES.md)** - Ejemplos detallados de uso de la API REST
- **[README.md](README.md)** - Este archivo

## 📦 Estructura de Clases

### Clases Base (5)
1. **Account** (abstracta) → CheckingAccount, SavingsAccount
2. **Person** (abstracta) → Customer, BankEmployee
3. **Transaction** (abstracta) → WithdrawalTransaction, DepositTransaction, TransferTransaction, BalanceInquiryTransaction
4. **Device** (interfaz) → CardReader, CashDispenser, Screen, Printer
5. **Validator<T>** (interfaz) → PinValidator, AmountValidator

### Clases de Soporte
- **Card** - Tarjeta bancaria con validación y bloqueo
- **BankDatabase** - Base de datos del banco
- **ATM** - Controlador principal del cajero (compone todos los dispositivos)

### Total: 26+ clases implementadas

## 🧪 Pruebas

Ejecutar pruebas unitarias:
```bash
.\mvnw.cmd test
```

## 🎯 Principios POO Demostrados

| Principio | Implementación |
|-----------|----------------|
| **Herencia** | Account → CheckingAccount/SavingsAccount<br>Person → Customer/BankEmployee<br>Transaction → 4 tipos |
| **Polimorfismo** | Métodos abstractos implementados diferente en cada subclase |
| **Encapsulamiento** | Todos los atributos privados/protegidos con getters/setters |
| **Abstracción** | Clases abstractas e interfaces (Account, Person, Transaction, Device, Validator) |
| **Composición** | ATM compone CardReader, CashDispenser, Screen, Printer |
| **Asociación** | Customer ↔ Account ↔ Card |
| **Constructores** | Múltiples constructores en todas las clases |
| **Sobreescritura** | Override en todas las subclases |
| **Modularidad** | Organización en paquetes (model, device, transaction, validator, etc.) |

## Autor

Desarrollado como proyecto de POO (Programación Orientada a Objetos)  
Universidad de Manizales

## Licencia

Este proyecto es de uso académico.
