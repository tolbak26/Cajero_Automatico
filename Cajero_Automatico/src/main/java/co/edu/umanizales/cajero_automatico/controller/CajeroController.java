package co.edu.umanizales.cajero_automatico.controller;

import co.edu.umanizales.cajero_automatico.dto.*;
import co.edu.umanizales.cajero_automatico.model.Transaccion;
import co.edu.umanizales.cajero_automatico.service.CuentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cajero")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CajeroController {
    
    private final CuentaService cuentaService;
    
    @PostMapping("/consultar-saldo")
    public ResponseEntity<ApiResponse<Double>> consultarSaldo(@RequestBody ConsultaSaldoRequest request) {
        try {
            double saldo = cuentaService.consultarSaldo(request.getNumeroCuenta(), request.getPin());
            return ResponseEntity.ok(new ApiResponse<>(true, "Saldo consultado exitosamente", saldo));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Error al consultar saldo", null));
        }
    }
    
    @PostMapping("/retiro")
    public ResponseEntity<ApiResponse<Transaccion>> realizarRetiro(@RequestBody RetiroRequest request) {
        try {
            Transaccion transaccion = cuentaService.realizarRetiro(
                    request.getNumeroCuenta(),
                    request.getPin(),
                    request.getMonto()
            );
            return ResponseEntity.ok(new ApiResponse<>(true, "Retiro realizado exitosamente", transaccion));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Error al realizar retiro", null));
        }
    }
    
    @PostMapping("/deposito")
    public ResponseEntity<ApiResponse<Transaccion>> realizarDeposito(@RequestBody DepositoRequest request) {
        try {
            Transaccion transaccion = cuentaService.realizarDeposito(
                    request.getNumeroCuenta(),
                    request.getMonto()
            );
            return ResponseEntity.ok(new ApiResponse<>(true, "Depósito realizado exitosamente", transaccion));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Error al realizar depósito", null));
        }
    }
    
    @PostMapping("/transferencia")
    public ResponseEntity<ApiResponse<Transaccion>> realizarTransferencia(@RequestBody TransferenciaRequest request) {
        try {
            Transaccion transaccion = cuentaService.realizarTransferencia(
                    request.getNumeroCuentaOrigen(),
                    request.getNumeroCuentaDestino(),
                    request.getPin(),
                    request.getMonto()
            );
            return ResponseEntity.ok(new ApiResponse<>(true, "Transferencia realizada exitosamente", transaccion));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Error al realizar transferencia", null));
        }
    }
    
    @PostMapping("/historial")
    public ResponseEntity<ApiResponse<List<Transaccion>>> obtenerHistorial(@RequestBody ConsultaSaldoRequest request) {
        try {
            List<Transaccion> transacciones = cuentaService.obtenerHistorialTransacciones(
                    request.getNumeroCuenta(),
                    request.getPin()
            );
            return ResponseEntity.ok(new ApiResponse<>(true, "Historial obtenido exitosamente", transacciones));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Error al obtener historial", null));
        }
    }
}
