package service.decorator;
import service.StreamService;

public class PacoteCaixaSurpresa extends PacoteDecorator {

    public PacoteCaixaSurpresa(StreamService service) {
        super(service);
    }

    @Override
    public String getDescricao() {
        return service.getDescricao() + "\n  + Pacote Caixa Surpresa";
    }

    @Override
    public double getPreco() {
        return service.getPreco() + 29.99;
    }
}