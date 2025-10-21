

# Arquitectura POO - Sistema de Cajero Automático

## 📋 Listado de Clases Base y sus Derivados

### 1. Account (Clase Base Abstracta)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.account.Account`

**Responsabilidad:** Representa una cuenta bancaria genérica con operaciones de depósito, retiro y gestión de transacciones.

**Principios POO Demostrados:**
- ✅ **Encapsulamiento**: Atributos protegidos con getters/setters
- ✅ **Abstracción**: Métodos abstractos `getAccountType()` y `calculateFees()`
- ✅ **Polimorfismo**: Comportamiento diferente según tipo de cuenta
- ✅ **Composición**: Contiene lista de Transaction

**Subclases:**

#### 1.1 CheckingAccount (Cuenta Corriente)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.account.CheckingAccount`

**Características específicas:**
- Sobregiro permitido
- Cuota de manejo mensual
- Límite de retiro más alto
- Transacciones gratis limitadas

**Métodos sobreescritos:**
- `getAccountType()` → "CUENTA CORRIENTE"
- `calculateFees()` → Calcula cuota mensual + comisiones por transacción
- `withdraw()` → Permite sobregiro
- `getAvailableBalance()` → Incluye sobregiro

#### 1.2 SavingsAccount (Cuenta de Ahorros)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.account.SavingsAccount`

**Características específicas:**
- Tasa de interés anual
- Límite de retiros mensuales
- Saldo mínimo requerido
- Sin cuota de manejo

**Métodos sobreescritos:**
- `getAccountType()` → "CUENTA DE AHORROS"
- `calculateFees()` → Retorna intereses ganados (negativo)
- `withdraw()` → Valida retiros mensuales y saldo mínimo

---

### 2. Person (Clase Base Abstracta)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.person.Person`

**Responsabilidad:** Representa una persona genérica en el sistema bancario.

**Principios POO Demostrados:**
- ✅ **Encapsulamiento**: Datos personales protegidos
- ✅ **Abstracción**: Métodos abstractos `getRole()` y `getSpecificInfo()`
- ✅ **Polimorfismo**: Cada tipo de persona tiene comportamiento específico

**Subclases:**

#### 2.1 Customer (Cliente)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.person.Customer`

**Características específicas:**
- Número de cliente único
- Tipo de cliente (VIP, Regular)
- Lista de cuentas asociadas
- Fecha de registro

**Métodos sobreescritos:**
- `getRole()` → "CLIENTE"
- `getSpecificInfo()` → Información de cliente

**Asociaciones:**
- **Tiene múltiples** `Account` (Asociación 1:N)

#### 2.2 BankEmployee (Empleado del Banco)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.person.BankEmployee`

**Características específicas:**
- ID de empleado
- Cargo y departamento
- Permisos administrativos
- Salario

**Métodos sobreescritos:**
- `getRole()` → "EMPLEADO_BANCO"
- `getSpecificInfo()` → Información laboral

---

### 3. Device (Interfaz)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.device.Device`

**Responsabilidad:** Define el contrato para dispositivos físicos del cajero.

**Principios POO Demostrados:**
- ✅ **Abstracción**: Interfaz con métodos obligatorios
- ✅ **Polimorfismo**: Implementaciones específicas por dispositivo

**Métodos obligatorios:**
- `initialize()`
- `getStatus()`
- `isOperational()`
- `reset()`
- `getDeviceName()`

**Implementaciones:**

#### 3.1 CardReader (Lector de Tarjetas)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.device.CardReader`

**Funcionalidad específica:**
- Leer tarjetas
- Expulsar tarjetas
- Retener tarjetas bloqueadas
- Control de intentos fallidos

#### 3.2 CashDispenser (Dispensador de Efectivo)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.device.CashDispenser`

**Funcionalidad específica:**
- Inventario de billetes por denominación
- Dispensar efectivo
- Algoritmo de dispensación
- Alertas de efectivo bajo

**Composición:** Contiene `Map<Integer, Integer>` de billetes

#### 3.3 Screen (Pantalla)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.device.Screen`

**Funcionalidad específica:**
- Mostrar mensajes
- Mostrar menús
- Mostrar errores
- Historial de mensajes

#### 3.4 Printer (Impresora de Comprobantes)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.device.Printer`

**Funcionalidad específica:**
- Imprimir comprobantes
- Control de nivel de papel
- Formato de recibos
- Alertas de papel bajo

**Asociación:** Trabaja con `Transaction` para imprimir

---

### 4. Transaction (Clase Base Abstracta)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.transaction.Transaction`

**Responsabilidad:** Representa una transacción bancaria genérica.

**Principios POO Demostrados:**
- ✅ **Encapsulamiento**: Datos de transacción protegidos
- ✅ **Abstracción**: Métodos abstractos `execute()`, `validate()`, `getTransactionType()`
- ✅ **Polimorfismo**: Cada tipo de transacción se ejecuta diferente

**Subclases:**

#### 4.1 WithdrawalTransaction (Retiro)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.transaction.WithdrawalTransaction`

**Métodos sobreescritos:**
- `getTransactionType()` → "RETIRO"
- `validate()` → Valida saldo, monto, múltiplo de billetes
- `execute()` → Retira de la cuenta

**Asociación:** Requiere `Account`

#### 4.2 DepositTransaction (Depósito)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.transaction.DepositTransaction`

**Métodos sobreescritos:**
- `getTransactionType()` → "DEPOSITO"
- `validate()` → Valida monto positivo
- `execute()` → Deposita en la cuenta

**Asociación:** Requiere `Account`

#### 4.3 TransferTransaction (Transferencia)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.transaction.TransferTransaction`

**Métodos sobreescritos:**
- `getTransactionType()` → "TRANSFERENCIA"
- `validate()` → Valida ambas cuentas, saldo suficiente
- `execute()` → Retira de origen y deposita en destino

**Asociación:** Requiere dos `Account` (origen y destino)

#### 4.4 BalanceInquiryTransaction (Consulta de Saldo)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.transaction.BalanceInquiryTransaction`

**Métodos sobreescritos:**
- `getTransactionType()` → "CONSULTA_SALDO"
- `validate()` → Valida cuenta activa
- `execute()` → Registra consulta

**Asociación:** Requiere `Account`

---

### 5. Validator<T> (Interfaz Genérica)
**Ubicación:** `co.edu.umanizales.cajero_automatico.validator.Validator`

**Responsabilidad:** Define el contrato para validadores.

**Principios POO Demostrados:**
- ✅ **Abstracción**: Interfaz genérica
- ✅ **Polimorfismo**: Implementaciones específicas
- ✅ **Genéricos**: Validator<T>

**Implementaciones:**

#### 5.1 PinValidator
**Ubicación:** `co.edu.umanizales.cajero_automatico.validator.PinValidator`

**Funcionalidad:**
- Validar PIN
- Contar intentos fallidos
- Bloquear después de N intentos
- Bloquear tarjeta automáticamente

**Asociación:** Puede trabajar con `Card`

#### 5.2 AmountValidator
**Ubicación:** `co.edu.umanizales.cajero_automatico.validator.AmountValidator`

**Funcionalidad:**
- Validar monto mínimo/máximo
- Validar múltiplo de denominación
- Validar contra saldo disponible

---

### 6. Clases de Soporte

#### 6.1 Card (Tarjeta)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.Card`

**Responsabilidad:** Representa una tarjeta bancaria.

**Características:**
- Validación de PIN
- Estado de bloqueo
- Límite diario de retiro
- Fecha de expiración

**Asociación:** 
- Asociada a `Account`
- Asociada a `Customer`

#### 6.2 BankDatabase (Base de Datos del Banco)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.BankDatabase`

**Responsabilidad:** Almacenar y gestionar todos los datos del banco.

**Composición/Asociación:**
- Contiene `Map<String, Customer>`
- Contiene `Map<String, Account>`
- Contiene `Map<String, Card>`
- Contiene `Map<String, BankEmployee>`

**Principios POO:**
- ✅ **Encapsulamiento**: Métodos de acceso controlado
- ✅ **Singleton Pattern** (implícito en Demo)

#### 6.3 ATM (Cajero Automático - Clase Principal)
**Ubicación:** `co.edu.umanizales.cajero_automatico.model.ATM`

**Responsabilidad:** Coordinar todos los componentes del sistema.

**Composición (ATM "tiene" estos dispositivos):**
- `CardReader`
- `CashDispenser`
- `Screen`
- `Printer`

**Asociación:**
- Asociado a `BankDatabase`
- Trabaja con `Card`, `Account`, `Transaction`

**Principios POO:**
- ✅ **Composición**: Tiene dispositivos
- ✅ **Asociación**: Usa base de datos
- ✅ **Coordinación**: Orquesta todas las operaciones

---

## 📊 Resumen de Principios POO

### Herencia
| Clase Base | Subclases |
|------------|-----------|
| Account | CheckingAccount, SavingsAccount |
| Person | Customer, BankEmployee |
| Transaction | WithdrawalTransaction, DepositTransaction, TransferTransaction, BalanceInquiryTransaction |

### Implementación de Interfaces
| Interfaz | Implementaciones |
|----------|------------------|
| Device | CardReader, CashDispenser, Screen, Printer |
| Validator<T> | PinValidator, AmountValidator |

### Composición
- **ATM** compone: CardReader, CashDispenser, Screen, Printer
- **BankDatabase** compone: Múltiples Maps de entidades
- **Account** compone: List<Transaction>
- **CashDispenser** compone: Map<Integer, Integer> (inventario)

### Asociación
- **Customer** ↔ **Account** (1:N)
- **Customer** ↔ **Card** (1:N)
- **Card** ↔ **Account** (1:1)
- **ATM** ↔ **BankDatabase** (1:1)
- **Transaction** ↔ **Account** (N:1)

### Encapsulamiento
- Todos los atributos son `private` o `protected`
- Acceso mediante getters/setters (usando Lombok @Data)
- Validaciones internas en métodos

### Polimorfismo
- Métodos abstractos implementados de forma diferente en cada subclase
- Interfaz `Device` con comportamientos específicos
- `Transaction.execute()` funciona diferente en cada tipo

### Abstracción
- Clases abstractas: Account, Person, Transaction
- Interfaces: Device, Validator
- Ocultan detalles de implementación

### Sobreescritura (Override)
- Todas las subclases sobrescriben métodos abstractos
- CheckingAccount sobrescribe `withdraw()` para permitir sobregiro
- SavingsAccount sobrescribe `withdraw()` para limitar retiros

### Constructores
- Cada clase tiene constructores apropiados
- Constructores con parámetros y sin parámetros
- Inicialización de estado en constructores

### Modularidad
- Organización en paquetes:
  - `model/` - Modelos de dominio
  - `model/account/` - Jerarquía de cuentas
  - `model/person/` - Jerarquía de personas
  - `model/device/` - Dispositivos del cajero
  - `model/transaction/` - Jerarquía de transacciones
  - `validator/` - Validadores
  - `controller/` - Controladores REST
  - `service/` - Servicios de negocio
  - `dto/` - Data Transfer Objects

---

## 🎯 Total de Clases Implementadas

### Clases Base (5)
1. Account (abstracta)
2. Person (abstracta)
3. Transaction (abstracta)
4. Device (interfaz)
5. Validator<T> (interfaz)

### Clases Derivadas (11)
1. CheckingAccount
2. SavingsAccount
3. Customer
4. BankEmployee
5. CardReader
6. CashDispenser
7. Screen
8. Printer
9. WithdrawalTransaction
10. DepositTransaction
11. TransferTransaction
12. BalanceInquiryTransaction
13. PinValidator
14. AmountValidator

### Clases de Soporte (3)
1. Card
2. BankDatabase
3. ATM

### Clases REST API (7)
1. CajeroController
2. CuentaController
3. CuentaService
4. Varias DTO classes

**TOTAL: 26+ clases**

---

## ✅ Cumplimiento de Requisitos

| Requisito | Estado | Evidencia |
|-----------|--------|-----------|
| Mínimo 10 clases | ✅ | 26+ clases |
| Herencia | ✅ | 3 jerarquías completas |
| Encapsulamiento | ✅ | Todos los atributos protegidos |
| Polimorfismo | ✅ | Métodos abstractos/interfaz |
| Constructores | ✅ | En todas las clases |
| Getters/Setters | ✅ | Lombok @Data |
| Composición | ✅ | ATM tiene dispositivos |
| Asociación | ✅ | Customer-Account-Card |
| Sobreescritura | ✅ | Override en todas las subclases |
| Modularidad | ✅ | Organizado en paquetes |
| Manejo de errores | ✅ | Validaciones y excepciones |
| Dataset de ejemplo | ✅ | BankDatabase inicializa datos |
| Demo ejecutable | ✅ | Demo.java completo |
| Documentación | ✅ | README.md y este documento |

---

## 🚀 Compilación y Ejecución

### Con Maven (Recomendado):
```bash
# Compilar
mvnw clean compile

# Ejecutar Demo
mvnw exec:java -Dexec.mainClass="co.edu.umanizales.cajero_automatico.Demo"

# Ejecutar API REST
mvnw spring-boot:run
```

### Con Java puro:
```bash
# Compilar (desde raíz del proyecto)
javac -d target/classes src/main/java/co/edu/umanizales/cajero_automatico/**/*.java

# Ejecutar Demo
java -cp target/classes co.edu.umanizales.cajero_automatico.Demo
```

---

## 📝 Casos de Uso Implementados

1. ✅ Inserción de tarjeta y validación de PIN
2. ✅ Bloqueo de tarjeta tras N intentos fallidos
3. ✅ Consulta de saldo
4. ✅ Retiro de efectivo
5. ✅ Validación de fondos insuficientes
6. ✅ Depósito de efectivo
7. ✅ Transferencia entre cuentas
8. ✅ Emisión de comprobantes
9. ✅ Reposición de efectivo (operación administrativa)
10. ✅ Historial de transacciones
11. ✅ Validación de montos (mínimo, máximo, múltiplo)
12. ✅ Límites diarios de retiro
13. ✅ Comportamiento diferenciado por tipo de cuenta

---

**Autor:** Sistema de Cajero Automático  
**Materia:** Programación Orientada a Objetos  
**Fecha:** Octubre 2025
