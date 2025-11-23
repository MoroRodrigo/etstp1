package org.example;

public class IMCServiceWithRepo {

    private final MeasurementRepository repo;

    public IMCServiceWithRepo(MeasurementRepository repo) {
        this.repo = repo;
    }

    public double calcularParaUsuario(String userId) {
        double peso = repo.getPesoByUserId(userId);
        double altura = repo.getAlturaByUserId(userId);

        IMCService service = new IMCService();
        return service.calcularIMC(peso, altura);
    }
}
