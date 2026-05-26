package service.decorator;
import service.StreamService;

public class PacoteFrete extends PacoteDecorator {

    public PacoteFrete(StreamService service) {
        super(service);
    }

    @Override
    public String getDescricao() {
        return service.getDescricao() + "\n  + Pacote Frete Grátis";
    }

    @Override
    public double getPreco() {
        return service.getPreco() + 9.99;
    }
}