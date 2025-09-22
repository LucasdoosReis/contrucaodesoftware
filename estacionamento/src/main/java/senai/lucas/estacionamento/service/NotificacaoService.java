/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package senai.lucas.estacionamento.service;

/**
 *
 * @author lucas
 */
import senai.lucas.estacionamento.entity.Veiculo;
public interface NotificacaoService {
    void notificarEntrada(Veiculo veiculo);
    void notificarSaida(Veiculo veiculo);
}
