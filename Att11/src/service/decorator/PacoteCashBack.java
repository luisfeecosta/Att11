package service.decorator;
import service.StreamService;

public class PacoteCashBack extends PacoteDecorator {

    public PacoteCashBack(StreamService service) {
        super(service);
    }

    @Override
    public String getDescricao() {
        return service.getDescricao() + "\n  + Pacote Cash Back";
    }

    @Override
    public double getPreco() {
        return service.getPreco() + 19.99;
    }
}