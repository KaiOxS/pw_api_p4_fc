package uce.edu.web.api.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.web.api.domain.Vehiculo;
import uce.edu.web.api.infraestructure.VehiculoRepository;

@ApplicationScoped
public class VehiculoService {

    @Inject
    private VehiculoRepository vehiculoRepository;

    public void crear(Vehiculo vehiculo) {
        this.vehiculoRepository.persist(vehiculo);
    }

}
