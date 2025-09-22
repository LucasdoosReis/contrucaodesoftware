package senai.lucas.estacionamento.service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import senai.lucas.estacionamento.dto.EntradaDto;
import senai.lucas.estacionamento.entity.Veiculo;
import senai.lucas.estacionamento.repository.VeiculoRepository;

@Service
public class VeiculoService {

    private final VeiculoRepository veiculoRepository;
    private final List<NotificacaoService> notificacoes; // Email (@Primary) + SMS

    public VeiculoService(VeiculoRepository veiculoRepository, List<NotificacaoService> notificacoes) {
        this.veiculoRepository = veiculoRepository;
        this.notificacoes = notificacoes;
    }

    @Transactional
    public Long registrarEntrada(EntradaDto dto) throws IllegalAccessException {
        // normaliza a placa para evitar duplicidade por maiúsculas/minúsculas
          if (dto.getPlaca() == null || dto.getPlaca().isBlank()) {
        throw new IllegalArgumentException("Placa não pode ser vazia");
    }
    if (dto.getModelo() == null || dto.getModelo().isBlank()) {
        throw new IllegalArgumentException("Modelo não pode ser vazio");
    }
    if (dto.getCor() == null || dto.getCor().isBlank()) {
        throw new IllegalArgumentException("Cor não pode ser vazia");
    }
        String placa = dto.getPlaca().trim().toUpperCase();

        Veiculo jaAtivo = veiculoRepository.findByPlacaAndEstacionado(placa, true);
        if (jaAtivo != null) {
            throw new IllegalAccessException("Esse carro já está estacionado no momento");
        }

        Veiculo veiculo = new Veiculo();
        veiculo.setPlaca(placa);
        veiculo.setModelo(dto.getModelo());
        veiculo.setCor(dto.getCor());
        veiculo.setHorarioEntrada(LocalDateTime.now());
        veiculo.setEstacionado(true);

        Veiculo salvo = veiculoRepository.save(veiculo);


        notificacoes.forEach(n -> n.notificarEntrada(salvo));

        return salvo.getId();
    }

    @Transactional
    public Double registrarSaida(Long veiculoId) throws IllegalAccessException {
        Optional<Veiculo> veiculoOpt = veiculoRepository.findById(veiculoId);
        if (veiculoOpt.isEmpty() || Boolean.FALSE.equals(veiculoOpt.get().getEstacionado())) {
            throw new IllegalAccessException("Esse carro não está estacionado");
        }

        Veiculo veiculo = veiculoOpt.get();


        veiculo.setHroarioSaida(LocalDateTime.now());

        long minutos = Duration.between(veiculo.getHorarioEntrada(),
                                        veiculo.getHroarioSaida()).toMinutes();

        double aPagar = 5.0; // até 30 min
        if (minutos > 30) {
            long extras = minutos - 30;
            aPagar += 0.25 * extras;
        }

        veiculo.setValorPago(aPagar);
        veiculo.setEstacionado(false);

        Veiculo salvo = veiculoRepository.save(veiculo);

     
        notificacoes.forEach(n -> n.notificarSaida(salvo));

        return aPagar;
    }

    // Leitura
    public List<Veiculo> getAll() {
        return veiculoRepository.findAll();
    }

    public List<Veiculo> getAllAtivos() {
        return veiculoRepository.findAllByEstacionado(true);
    }

    public List<Veiculo> getAllByPlaca(String placa) {
        return veiculoRepository.findAllByPlaca(placa);
    }
}
