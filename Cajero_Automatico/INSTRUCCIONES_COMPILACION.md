# Instrucciones de Compilación y Ejecución

## 📋 Requisitos Previos

- **Java JDK 17 o superior** instalado y configurado
- **Maven** (incluido el wrapper mvnw en el proyecto)
- Variable de entorno `JAVA_HOME` configurada

## ✅ Verificar Instalación de Java

```bash
java -version
```

Debe mostrar Java 17 o superior.

## 🔨 Compilación

### Opción 1: Con Maven Wrapper (Recomendado)

#### Windows (PowerShell o CMD):
```bash
.\mvnw.cmd clean compile
```

#### Linux/Mac:
```bash
./mvnw clean compile
```

### Opción 2: Con Maven instalado localmente

```bash
mvn clean compile
```

### Opción 3: Compilación con javac (sin Maven)

**Nota:** Esta opción requiere descargar manualmente Lombok y Spring Boot.

```bash
# Desde la raíz del proyecto
javac -d target/classes -cp "lib/*" src/main/java/co/edu/umanizales/cajero_automatico/**/*.java
```

## 🚀 Ejecución

### Opción 1: Ejecutar Demo de Consola (✅ RECOMENDADO PARA EVALUACIÓN)

Este Demo muestra todos los casos de uso y principios POO en acción.

#### Windows:
```bash
.\mvnw.cmd clean compile exec:java -Dexec.mainClass="co.edu.umanizales.cajero_automatico.Demo"
```

#### Linux/Mac:
```bash
./mvnw clean compile exec:java -Dexec.mainClass="co.edu.umanizales.cajero_automatico.Demo"
```

#### Salida Esperada:
```
╔════════════════════════════════════════════════════════════╗
║    SISTEMA DE CAJERO AUTOMÁTICO - DEMO COMPLETO           ║
║    Demonstración de Programación Orientada a Objetos      ║
╚════════════════════════════════════════════════════════════╝

=== ESTADO DEL CAJERO ===
ATM ID: ATM001
Ubicación: Centro Comercial Principal
Lector de tarjetas: ESPERANDO TARJETA
Dispensador: OPERATIVO - $11000000
Pantalla: OPERATIVO
Impresora: OPERATIVO (100% papel)

============================================================
ESCENARIO 1: Consulta de saldo exitosa
============================================================
[PANTALLA] Tarjeta leída. Por favor ingrese su PIN.
[PANTALLA] Autenticación exitosa. Bienvenido.
[PANTALLA] Su saldo actual es: $1000000.00
[PANTALLA] Tipo de cuenta: CUENTA DE AHORROS
...
```

### Opción 2: Ejecutar Servidor API REST

#### Windows:
```bash
.\mvnw.cmd spring-boot:run
```

#### Linux/Mac:
```bash
./mvnw spring-boot:run
```

La API estará disponible en: http://localhost:8080

### Opción 3: Ejecutar con Java compilado

Después de compilar con Maven:

```bash
java -cp target/classes co.edu.umanizales.cajero_automatico.Demo
```

## 🧪 Ejecutar Pruebas Unitarias

### Con Maven Wrapper:

#### Windows:
```bash
.\mvnw.cmd test
```

#### Linux/Mac:
```bash
./mvnw test
```

### Con Maven local:
```bash
mvn test
```

## 📦 Generar JAR Ejecutable

```bash
.\mvnw.cmd clean package
```

Esto genera:
- `target/cajero_automatico-0.0.1-SNAPSHOT.jar`

Ejecutar el JAR:
```bash
java -jar target/cajero_automatico-0.0.1-SNAPSHOT.jar
```

## 🔍 Verificar Compilación

Para verificar que todo compiló correctamente:

```bash
.\mvnw.cmd clean compile
```

**Salida esperada:** `BUILD SUCCESS`

```
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time: XX.XXX s
[INFO] Finished at: YYYY-MM-DDTHH:MM:SS
[INFO] ------------------------------------------------------------------------
```

## 📂 Estructura de Archivos Compilados

Después de compilar, la estructura será:

```
target/
├── classes/
│   └── co/
│       └── edu/
│           └── umanizales/
│               └── cajero_automatico/
│                   ├── Demo.class
│                   ├── CajeroAutomaticoApplication.class
│                   ├── model/
│                   │   ├── ATM.class
│                   │   ├── Card.class
│                   │   ├── BankDatabase.class
│                   │   ├── account/
│                   │   │   ├── Account.class
│                   │   │   ├── CheckingAccount.class
│                   │   │   └── SavingsAccount.class
│                   │   ├── person/
│                   │   │   ├── Person.class
│                   │   │   ├── Customer.class
│                   │   │   └── BankEmployee.class
│                   │   ├── device/
│                   │   │   ├── Device.class
│                   │   │   ├── CardReader.class
│                   │   │   ├── CashDispenser.class
│                   │   │   ├── Screen.class
│                   │   │   └── Printer.class
│                   │   └── transaction/
│                   │       ├── Transaction.class
│                   │       ├── WithdrawalTransaction.class
│                   │       ├── DepositTransaction.class
│                   │       ├── TransferTransaction.class
│                   │       └── BalanceInquiryTransaction.class
│                   ├── validator/
│                   │   ├── Validator.class
│                   │   ├── PinValidator.class
│                   │   └── AmountValidator.class
│                   ├── controller/
│                   ├── service/
│                   └── dto/
└── test-classes/
```

## ❗ Solución de Problemas

### Error: JAVA_HOME no está configurado

**Windows:**
```bash
# PowerShell
$env:JAVA_HOME="C:\Program Files\Java\jdk-17"

# CMD
set JAVA_HOME=C:\Program Files\Java\jdk-17
```

**Linux/Mac:**
```bash
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk
```

### Error: mvnw no tiene permisos de ejecución (Linux/Mac)

```bash
chmod +x mvnw
```

### Error: No se encuentra la clase principal

Asegúrese de compilar primero:
```bash
.\mvnw.cmd clean compile
```

### Error de dependencias de Maven

Limpiar caché de Maven y recompilar:
```bash
.\mvnw.cmd clean
.\mvnw.cmd dependency:purge-local-repository
.\mvnw.cmd compile
```

## 📝 Notas Importantes

1. **Primera ejecución**: La primera vez que ejecute Maven Wrapper, descargará Maven automáticamente. Esto puede tomar unos minutos.

2. **Lombok**: El proyecto usa Lombok para reducir boilerplate. Maven lo maneja automáticamente.

3. **Spring Boot**: Si solo quiere ver el Demo POO sin el servidor web, use la Opción 1 (Demo de consola).

4. **Puerto 8080**: Si ejecuta el servidor REST y el puerto 8080 está ocupado, puede cambiarlo en `src/main/resources/application.properties`:
   ```properties
   server.port=8081
   ```

## 📚 Archivos de Ayuda

- **README.md** - Documentación general del proyecto
- **ARQUITECTURA_POO.md** - Documentación detallada de clases POO
- **API_EXAMPLES.md** - Ejemplos de uso de la API REST
- **INSTRUCCIONES_COMPILACION.md** - Este archivo

## ✅ Checklist de Verificación

- [ ] Java 17+ instalado
- [ ] JAVA_HOME configurado
- [ ] Proyecto clonado/descargado
- [ ] Compilación exitosa (`mvnw compile`)
- [ ] Demo ejecutado (`mvnw exec:java`)
- [ ] Pruebas ejecutadas (`mvnw test`)
- [ ] API REST opcional (`mvnw spring-boot:run`)

---

**¿Listo para evaluar?** Ejecute:
```bash
.\mvnw.cmd clean compile exec:java -Dexec.mainClass="co.edu.umanizales.cajero_automatico.Demo"
```

Esto mostrará todos los casos de uso y principios POO en acción. ✨
