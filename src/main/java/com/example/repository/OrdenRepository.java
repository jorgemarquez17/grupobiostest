package com.example.repository;

import com.example.model.Orden;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrdenRepository extends JpaRepository<Orden, Long> {
    
    // Métodos de consulta derivados (Query Methods)
    
    // Buscar por nombre (exacto)
    Optional<Orden> findByNombre(String nombre);
    
    // Buscar por número de orden
    Optional<Orden> findByNumeroOrden(String numeroOrden);
    
    // Buscar por paciente ID
    List<Orden> findByPacienteId(Integer pacienteId);
    
    // Buscar por fecha
    List<Orden> findByFechaOrden(LocalDate fechaOrden);
    
    // Buscar órdenes entre fechas
    List<Orden> findByFechaOrdenBetween(LocalDate fechaInicio, LocalDate fechaFin);
    
    // Buscar por nombre que contenga (LIKE)
    List<Orden> findByNombreContainingIgnoreCase(String nombre);
    
    // Buscar órdenes después de una fecha
    List<Orden> findByFechaOrdenAfter(LocalDate fecha);
    
    // Buscar órdenes antes de una fecha
    List<Orden> findByFechaOrdenBefore(LocalDate fecha);
    
    // Verificar si existe por número de orden
    boolean existsByNumeroOrden(String numeroOrden);
    
    // Contar órdenes por paciente
    long countByPacienteId(Integer pacienteId);
    
    // Consultas personalizadas con @Query
    
    @Query("SELECT o FROM Orden o WHERE o.pacienteId = :pacienteId ORDER BY o.fechaOrden DESC")
    List<Orden> findOrdenesByPacienteOrderByFechaDesc(@Param("pacienteId") Integer pacienteId);
    
    @Query("SELECT o FROM Orden o WHERE YEAR(o.fechaOrden) = :year")
    List<Orden> findOrdenesByYear(@Param("year") int year);
    
    @Query("SELECT o FROM Orden o WHERE MONTH(o.fechaOrden) = :month AND YEAR(o.fechaOrden) = :year")
    List<Orden> findOrdenesByMonthAndYear(@Param("month") int month, @Param("year") int year);
    
    // Query nativa
    @Query(value = "SELECT * FROM orden WHERE paciente_id = ?1 LIMIT 10", nativeQuery = true)
    List<Orden> findTop10ByPacienteIdNative(Integer pacienteId);
}
