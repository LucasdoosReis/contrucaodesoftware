/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package senai.lucas.estacionamento.service;
import org.springframework.stereotype.Service;
import senai.lucas.estacionamento.entity.Veiculo;

/**
 *
 * @author lucas
 */
@Service("notificacaoPorSms")
public class NotificacaoPorSms implements NotificacaoService {

    @Override
    public void notificarEntrada(Veiculo veiculo) {
        System.out.printf(
            "[SMS] Entrada: %s às %s%n",
            veiculo.getPlaca(), veiculo.getHorarioEntrada()
        );
    }

    @Override
    public void notificarSaida(Veiculo veiculo) {
        System.out.printf(
            "[SMS] Saída: %s total=R$ %.2f às %s%n",
            veiculo.getPlaca(), veiculo.getValorPago(),
            veiculo.getHroarioSaida() // ajuste se necessário
        );
    }
}