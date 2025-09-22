/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package senai.lucas.estacionamento.service;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import senai.lucas.estacionamento.entity.Veiculo;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import senai.lucas.estacionamento.entity.Veiculo;

@Service("notificacaoPorEmail")
@Primary
public class NotificacaoPorEmail implements NotificacaoService {

    @Override
    public void notificarEntrada(Veiculo veiculo) {
        System.out.printf(
            "[EMAIL] Entrada: placa=%s, modelo=%s, cor=%s, horarioEntrada=%s%n",
            veiculo.getPlaca(), veiculo.getModelo(), veiculo.getCor(), veiculo.getHorarioEntrada()
        );
    }

    @Override
    public void notificarSaida(Veiculo veiculo) {
        System.out.printf(
            "[EMAIL] Saída: placa=%s, valorPago=R$ %.2f, horarioSaida=%s%n",
            veiculo.getPlaca(), veiculo.getValorPago(),
            veiculo.getHroarioSaida() // se na entidade for getHorarioSaida(), ajuste aqui também
        );
    }
}