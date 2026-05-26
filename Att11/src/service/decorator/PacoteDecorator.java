package service.decorator;
import service.StreamService;

public abstract class PacoteDecorator implements StreamService {

    protected StreamService service;

    public PacoteDecorator(StreamService service) {
        this.service = service;
    }

    @Override
    public String getDescricao() {
        return service.getDescricao();
    }

    @Override
    public double getPreco() {
        return service.getPreco();
    }
}