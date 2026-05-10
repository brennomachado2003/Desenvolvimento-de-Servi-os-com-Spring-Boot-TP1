package com.Tp1.calculadora.Controller;
import com.Tp1.calculadora.DTO.OperacaoDTO;
import com.Tp1.calculadora.DTO.ResultadoDTO;
import com.Tp1.calculadora.Interface.ICalculadora;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calculadora")
public class ControllerCalculadora {

    @Autowired
    @Qualifier("calculadoraService")
    private ICalculadora calculadora;
    @GetMapping("/soma")
    public ResponseEntity<ResultadoDTO> soma(@RequestParam double a, @RequestParam double b) {
        return ResponseEntity.ok(new ResultadoDTO(calculadora.soma(a, b)));
    }
    @PostMapping("/soma")
    public ResponseEntity<ResultadoDTO> somaPost(@RequestBody OperacaoDTO dados) {

        return ResponseEntity.ok(
                new ResultadoDTO(
                        calculadora.soma(
                                dados.getA(),
                                dados.getB()
                        )
                )
        );
    }
    @GetMapping("/subtracao")
    public ResponseEntity<ResultadoDTO> subtracao(@RequestParam double a, @RequestParam double b) {
        return ResponseEntity.ok(new ResultadoDTO(calculadora.subtracao(a, b)));
    }
    @PostMapping("/subtracao")
    public ResponseEntity<ResultadoDTO> subtracaoPost(@RequestBody OperacaoDTO dados) {
        return ResponseEntity.ok(
                new ResultadoDTO(
                        calculadora.subtracao(
                                dados.getA(),
                                dados.getB()
                        )
                )
        );
    }
    @GetMapping("/multiplicacao")
    public ResponseEntity<ResultadoDTO> multiplicacao(@RequestParam double a, @RequestParam double b) {
        return ResponseEntity.ok(new ResultadoDTO(calculadora.multiplicacao(a, b)));
    }
    @PostMapping("/multiplicacao")
    public ResponseEntity<ResultadoDTO> multiplicacaoPost(@RequestBody OperacaoDTO dados) {
        return ResponseEntity.ok(
                new ResultadoDTO(
                        calculadora.multiplicacao(
                                dados.getA(),
                                dados.getB()
                        )
                )
        );
    }
    @GetMapping("/divisao")
    public ResponseEntity<ResultadoDTO> divisao(@RequestParam double a, @RequestParam double b) {
        return ResponseEntity.ok(new ResultadoDTO(calculadora.divisao(a, b)));
    }
    @PostMapping("/divisao")
    public ResponseEntity<ResultadoDTO> divisaoPost(@RequestBody OperacaoDTO dados) {
        return ResponseEntity.ok(
                new ResultadoDTO(
                        calculadora.divisao(
                                dados.getA(),
                                dados.getB()
                        )
                )
        );
    }
    @GetMapping("/exponenciacao")
    public ResponseEntity<ResultadoDTO> exponenciacao(@RequestParam double a, @RequestParam double b) {
        return ResponseEntity.ok(new ResultadoDTO(calculadora.exponenciacao(a, b)));
    }
    @PostMapping("/exponenciacao")
    public ResponseEntity<ResultadoDTO> exponenciacaoPost(@RequestBody OperacaoDTO dados) {
        return ResponseEntity.ok(
                new ResultadoDTO(
                        calculadora.exponenciacao(
                                dados.getA(),
                                dados.getB()
                        )
                )
        );
    }

}
