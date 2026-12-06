package com.hotel.sistema.repository;

import com.hotel.sistema.entity.Reservacion;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReservacionRepository extends JpaRepository<Reservacion, Integer> {

    // Trae reservacion, usuario, rol, habitacion y oferta en UNA sola consulta
    @Override
    @EntityGraph(attributePaths = {"usuario", "usuario.rol", "habitacion", "oferta"})
    List<Reservacion> findAll();

    @EntityGraph(attributePaths = {"usuario", "usuario.rol", "habitacion", "oferta"})
    List<Reservacion> findByUsuario_IdUsuario(Integer idUsuario);

    @EntityGraph(attributePaths = {"usuario", "usuario.rol", "habitacion", "oferta"})
    List<Reservacion> findByEstado(String estado);

    @EntityGraph(attributePaths = {"usuario", "usuario.rol", "habitacion", "oferta"})
    List<Reservacion> findByHabitacion_IdHabitacion(Integer idHabitacion);
}