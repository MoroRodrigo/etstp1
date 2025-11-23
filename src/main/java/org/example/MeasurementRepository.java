package org.example;

public interface MeasurementRepository {
    double getPesoByUserId(String userId);
    double getAlturaByUserId(String userId);
}
