package service.decorator;
import service.StreamService;

public class PacoteMultiTela extends PacoteDecorator {

    public PacoteMultiTela(StreamService service) {
        super(service);
    }

    @Override
    public String getDescricao() {
        return service.getDescricao() + "\n  + Pacote Multi-Tela (vários dispositivos)";
    }

    @Override
    public double getPreco() {
        return service.getPreco() + 19.99;
    }
}