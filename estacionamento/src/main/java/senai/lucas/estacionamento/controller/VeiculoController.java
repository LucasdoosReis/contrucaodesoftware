package senai.lucas.estacionamento.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import senai.lucas.estacionamento.dto.EntradaDto;
import senai.lucas.estacionamento.entity.Veiculo;
import senai.lucas.estacionamento.service.VeiculoService;

@RestController
@RequestMapping("/api/veiculos")
public class VeiculoController {
    
    @Autowired
    private VeiculoService veiculoService;

    @PostMapping("/entrada")
    public ResponseEntity<?> registrarEntrada(@RequestBody EntradaDto dto) {
        Long id;
        try {
            id = this.veiculoService.registrarEntrada(dto);
            return ResponseEntity.ok(id);
        } catch (IllegalAccessException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/saida/{veiculoId}")
    public ResponseEntity<?> registrarSaida(@RequestParam Long veiculoId) {
        Double precoSaida;
        try {
            precoSaida = this.veiculoService.registrarSaida(veiculoId);
            return ResponseEntity.ok(precoSaida);
        } catch (IllegalAccessException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @GetMapping("")
    public ResponseEntity<List<Veiculo>> getAll() {
        return ResponseEntity.ok(this.veiculoService.getAll());
    }

    @GetMapping("/ativos")
    public ResponseEntity<List<Veiculo>> getAllAtivo() {
        return ResponseEntity.ok(this.veiculoService.getAllAtivos());
    }

    @GetMapping("/{placa}")
    public ResponseEntity<List<Veiculo>> getAllByPlaca(@RequestParam String placa) {
        return ResponseEntity.ok(this.veiculoService.getAllByPlaca(placa));
    }


}
