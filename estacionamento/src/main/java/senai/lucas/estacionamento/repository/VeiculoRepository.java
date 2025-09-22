package senai.lucas.estacionamento.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import senai.lucas.estacionamento.entity.Veiculo;

@Repository
public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {
    Veiculo findByPlacaAndEstacionado(String placa, Boolean estacionado);
    List<Veiculo> findAllByEstacionado(Boolean estacionado);
    List<Veiculo> findAllByPlaca(String placa);
}
