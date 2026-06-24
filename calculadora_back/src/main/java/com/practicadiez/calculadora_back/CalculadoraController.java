package com.practicadiez.calculadora_back;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class CalculadoraController {

    private static final Logger logger = LoggerFactory.getLogger(CalculadoraController.class);

    @PostMapping("/calcular")
    public double calcular(@RequestBody CalculadoraRequest request) {
        logger.info("--- NUEVA PETICIÓN POST RECIBIDA ---");
        
        double a = request.getA();
        double b = request.getB();
        String operador = request.getOperador();
        
        logger.info("Operación solicitada: {} {} {}", a, operador, b);

        double resultado;
        switch (operador) {
            case "+":
                resultado = a + b;
                break;
            case "-":
                resultado = a - b;
                break;
            case "*":
                resultado = a * b;
                break;
            case "/":
                if (b == 0) {
                    logger.error("Error 400 Bad Request: Intento de división por cero");
                    throw new ArithmeticException("No se puede dividir por cero");
                }
                resultado = a / b;
                break;
            default:
                logger.error("Error 400 Bad Request: Operador no válido: {}", operador);
                throw new IllegalArgumentException("Operador no válido: " + operador);
        }
        
        logger.info("Resultado a devolver: {}", resultado);
        return resultado;
    }
}
