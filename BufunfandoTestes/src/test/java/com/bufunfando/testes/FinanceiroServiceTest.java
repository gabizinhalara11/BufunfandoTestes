package com.bufunfando.testes;

import com.bufunfando.model.Planejamento;
import com.bufunfando.service.FinanceiroService;
import java.util.Arrays;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FinanceiroServiceTest {

    private final FinanceiroService service = new FinanceiroService();

    @Test
    public void deveCalcularSaldoDisponivelCorretamente() {
        double renda = 4500.00;
        double gastosFixos = 1800.00;
        double totalSaidas = 700.00;

        double saldo = service.calcularSaldo(renda, gastosFixos, totalSaidas);

        assertEquals(2000.00, saldo, 0.001, "O saldo disponível deve ser R$ 2.000,00");
    }

    @Test
    public void deveCalcularSaldoNegativoQuandoDespesasSuperamRenda() {
        double saldo = service.calcularSaldo(2000.00, 1500.00, 800.00);

        assertEquals(-300.00, saldo, 0.001, "O saldo deve refletir déficit de R$ -300,00");
    }

    @Test
    public void deveCalcularMediaRendaCorretamente() {
        double media = service.calcularMediaValores(Arrays.asList(4000.0, 5000.0, 4500.0));

        assertEquals(4500.00, media, 0.001);
    }

    @Test
    public void deveRetornarZeroQuandoListaDeRendasEstiverVazia() {
        double media = service.calcularMediaValores(Collections.emptyList());

        assertEquals(0.0, media, 0.001);
    }

    @Test
    public void deveVerificarLimiteDeGastosPercentual() {
        // Renda de 5000 com limite de 60% -> teto de 3000
        assertFalse(service.ultrapassouLimiteGasto(5000.0, 60.0, 2800.0), "Não deveria ultrapassar o limite");
        assertTrue(service.ultrapassouLimiteGasto(5000.0, 60.0, 3200.0), "Deveria indicar limite ultrapassado");
    }

    @Test
    public void deveCalcularProgressoDaMetaCorretamente() {
        Planejamento meta = new Planejamento(1, "Reserva de Emergência", 10000.0, 12);
        meta.setValorAtual(2500.0);

        assertEquals(25.0, meta.calcularProgressoPercentual(), 0.001, "O progresso da meta deve ser 25%");
    }
}