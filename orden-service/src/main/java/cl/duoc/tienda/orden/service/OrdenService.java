package cl.duoc.tienda.orden.service;

import cl.duoc.tienda.orden.model.Orden;
import cl.duoc.tienda.orden.repository.OrdenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrdenService {
    @Autowired
    private OrdenRepository ordenRepository;

    public List<Orden> listarTodas() {
        return ordenRepository.findAll();
    }

    public Orden guardar(Orden orden) {
        return ordenRepository.save(orden);
    }

    public void eliminar(Long id) {
        ordenRepository.deleteById(id);
    }
}