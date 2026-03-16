package com.evidencia2.iac.service;

import com.evidencia2.iac.model.RegistroIAC;
import com.evidencia2.iac.repository.IACRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class IACService {

    @Autowired
    private IACRepository repository;

    public List<RegistroIAC> listarTodos() {
        return repository.findAll();
    }

    public RegistroIAC guardar(RegistroIAC registro) {
        registro.calcularIAC(); // Asegurar cálculo antes de guardar
        return repository.save(registro);
    }

    public Optional<RegistroIAC> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    public Optional<RegistroIAC> actualizar(Long id, RegistroIAC registroActualizado) {
        return repository.findById(id).map(registroExistente -> {
            registroExistente.setNombre(registroActualizado.getNombre());
            registroExistente.setEdad(registroActualizado.getEdad());
            registroExistente.setSexo(registroActualizado.getSexo());
            registroExistente.setEstatura(registroActualizado.getEstatura());
            registroExistente.setCadera(registroActualizado.getCadera());
            registroExistente.calcularIAC();
            return repository.save(registroExistente);
        });
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
