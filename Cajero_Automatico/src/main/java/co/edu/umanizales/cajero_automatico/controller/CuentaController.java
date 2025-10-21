package co.edu.umanizales.cajero_automatico.controller;

import co.edu.umanizales.cajero_automatico.dto.ApiResponse;
import co.edu.umanizales.cajero_automatico.model.Cuenta;
import co.edu.umanizales.cajero_automatico.service.CuentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cuentas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CuentaController {
    
    private final CuentaService cuentaService;
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<Cuenta>>> obtenerTodasLasCuentas() {
        try {
            List<Cuenta> cuentas = cuentaService.obtenerTodasLasCuentas();
            return ResponseEntity.ok(new ApiResponse<>(true, "Cuentas obtenidas exitosamente", cuentas));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Error al obtener cuentas", null));
        }
    }
    
    @GetMapping("/{numeroCuenta}")
    public ResponseEntity<ApiResponse<Cuenta>> obtenerCuenta(@PathVariable String numeroCuenta) {
        try {
            Cuenta cuenta = cuentaService.obtenerCuenta(numeroCuenta);
            if (cuenta == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ApiResponse<>(false, "Cuenta no encontrada", null));
            }
            return ResponseEntity.ok(new ApiResponse<>(true, "Cuenta encontrada", cuenta));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Error al obtener cuenta", null));
        }
    }
    
    @PostMapping
    public ResponseEntity<ApiResponse<Cuenta>> crearCuenta(@RequestBody Cuenta cuenta) {
        try {
            Cuenta nuevaCuenta = cuentaService.crearCuenta(cuenta);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(true, "Cuenta creada exitosamente", nuevaCuenta));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Error al crear cuenta", null));
        }
    }
}
