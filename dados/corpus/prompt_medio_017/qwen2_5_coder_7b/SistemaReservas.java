import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class SistemaReservas {
    private Map<Integer, Quarto> quartos;
    private Map<Integer, Reserva> reservas;

    public SistemaReservas() {
        quartos = new HashMap<>();
        reservas = new HashMap<>();
    }

    public void adicionarQuarto(Quarto quarto) {
        quartos.put(quarto.getNumero(), quarto);
    }

    public void realizarReserva(Quarto quarto, Hospede hospede, LocalDate dataEntrada, LocalDate dataSaida) throws Exception {
        if (!quarto.isDisponivel()) {
            throw new Exception("Quarto " + quarto.getNumero() + " já está ocupado.");
        }
        Reserva reserva = new Reserva(quarto, hospede, dataEntrada, dataSaida);
        reservas.put(reserva.hashCode(), reserva);
        quarto.setDisponivel(false);
    }

    public void cancelarReserva(int reservaId) throws Exception {
        Reserva reserva = reservas.get(reservaId);
        if (reserva == null) {
            throw new Exception("Reserva com ID " + reservaId + " não encontrada.");
        }
        reserva.getQuarto().setDisponivel(true);
        reservas.remove(reservaId);
    }

}
