package service.decorator;

import service.StreamService;

public class PacoteCartaoPlat extends PacoteDecorator {

    public PacoteCartaoPlat(StreamService service) {
        super(service);
    }

    @Override
    public String getDescricao() {
        return service.getDescricao() + "\n  + Pacote Cartão Platinum";
    }

    @Override
    public double getPreco() {
        return service.getPreco() + 49.99;
    }
}