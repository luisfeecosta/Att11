package service;
public class AssinaturaBase implements StreamService {

    @Override
    public String getDescricao() {
        return "Assinatura Base (1 dispositivo)";
    }

    @Override
    public double getPreco() {
        return 9.99;
    }
}