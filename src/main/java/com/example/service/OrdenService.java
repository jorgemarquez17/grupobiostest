package com.example.service;

import com.example.dto.OrdenDTO;
import com.example.model.Orden;
import com.example.repository.OrdenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class OrdenService {
    
    @Autowired
    private OrdenRepository ordenRepository;
    
    // CREATE
    public OrdenDTO crearOrden(OrdenDTO ordenDTO) {
        Orden orden = convertirDTOaEntidad(ordenDTO);
        Orden ordenGuardada = ordenRepository.save(orden);
        return convertirEntidadaDTO(ordenGuardada);
    }
    
    // READ - Obtener todas
    @Transactional(readOnly = true)
    public List<OrdenDTO> obtenerTodasLasOrdenes() {
        return ordenRepository.findAll()
                .stream()
                .map(this::convertirEntidadaDTO)
                .collect(Collectors.toList());
    }
    
    // READ - Obtener por ID
    @Transactional(readOnly = true)
    public Optional<OrdenDTO> obtenerOrdenPorId(Long id) {
        return ordenRepository.findById(id)
                .map(this::convertirEntidadaDTO);
    }
    
    // UPDATE
    public OrdenDTO actualizarOrden(Long id, OrdenDTO ordenDTO) {
        return ordenRepository.findById(id)
                .map(ordenExistente -> {
                    ordenExistente.setFechaOrden(ordenDTO.getFechaOrden());
                    ordenExistente.setNombre(ordenDTO.getNombre());
                    ordenExistente.setNumeroOrden(ordenDTO.getNumeroOrden());
                    ordenExistente.setPacienteId(ordenDTO.getPacienteId());
                    Orden ordenActualizada = ordenRepository.save(ordenExistente);
                    return convertirEntidadaDTO(ordenActualizada);
                })
                .orElseThrow(() -> new RuntimeException("Orden no encontrada con id: " + id));
    }
    
    // DELETE
    public void eliminarOrden(Long id) {
        if (!ordenRepository.existsById(id)) {
            throw new RuntimeException("Orden no encontrada con id: " + id);
        }
        ordenRepository.deleteById(id);
    }
    
    // BÚSQUEDAS ADICIONALES
    
    @Transactional(readOnly = true)
    public List<OrdenDTO> buscarPorPacienteId(Integer pacienteId) {
        return ordenRepository.findByPacienteId(pacienteId)
                .stream()
                .map(this::convertirEntidadaDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public Optional<OrdenDTO> buscarPorNumeroOrden(String numeroOrden) {
        return ordenRepository.findByNumeroOrden(numeroOrden)
                .map(this::convertirEntidadaDTO);
    }
    
    @Transactional(readOnly = true)
    public List<OrdenDTO> buscarPorFecha(LocalDate fecha) {
        return ordenRepository.findByFechaOrden(fecha)
                .stream()
                .map(this::convertirEntidadaDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<OrdenDTO> buscarEntreFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        return ordenRepository.findByFechaOrdenBetween(fechaInicio, fechaFin)
                .stream()
                .map(this::convertirEntidadaDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<OrdenDTO> buscarPorNombre(String nombre) {
        return ordenRepository.findByNombreContainingIgnoreCase(nombre)
                .stream()
                .map(this::convertirEntidadaDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public boolean existeNumeroOrden(String numeroOrden) {
        return ordenRepository.existsByNumeroOrden(numeroOrden);
    }
    
    @Transactional(readOnly = true)
    public long contarOrdenesPorPaciente(Integer pacienteId) {
        return ordenRepository.countByPacienteId(pacienteId);
    }
    
    // Métodos de conversión
    
    private OrdenDTO convertirEntidadaDTO(Orden orden) {
        return new OrdenDTO(
            orden.getId(),
            orden.getFechaOrden(),
            orden.getNombre(),
            orden.getNumeroOrden(),
            orden.getPacienteId()
        );
    }
    
    private Orden convertirDTOaEntidad(OrdenDTO dto) {
        Orden orden = new Orden();
        orden.setId(dto.getId());
        orden.setFechaOrden(dto.getFechaOrden());
        orden.setNombre(dto.getNombre());
        orden.setNumeroOrden(dto.getNumeroOrden());
        orden.setPacienteId(dto.getPacienteId());
        return orden;
    }
}
