package com.hotel.sistema.repository;

import com.hotel.sistema.entity.Pago;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Integer> {

    // Trae pago, metodo de pago, reservacion, usuario, rol, habitacion y oferta
    // en UNA sola consulta
    @Override
    @EntityGraph(attributePaths = {"metodoPago", "reservacion", "reservacion.usuario",
                                   "reservacion.usuario.rol", "reservacion.habitacion",
                                   "reservacion.oferta"})
    List<Pago> findAll();

    @EntityGraph(attributePaths = {"metodoPago", "reservacion", "reservacion.usuario",
                                   "reservacion.usuario.rol", "reservacion.habitacion",
                                   "reservacion.oferta"})
    List<Pago> findByReservacion_IdReservacion(Integer idReservacion);

    // Pagos de un usuario a través de sus reservaciones
    @EntityGraph(attributePaths = {"metodoPago", "reservacion", "reservacion.usuario",
                                   "reservacion.usuario.rol", "reservacion.habitacion",
                                   "reservacion.oferta"})
    @Query("SELECT p FROM Pago p WHERE p.reservacion.usuario.idUsuario = :idUsuario")
    List<Pago> findByUsuarioId(Integer idUsuario);
}package com.hotel.sistema.repository;

import com.hotel.sistema.entity.Pago;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Integer> {

    // Trae pago, metodo de pago, reservacion, usuario, rol, habitacion y oferta
    // en UNA sola consulta
    @Override
    @EntityGraph(attributePaths = {"metodoPago", "reservacion", "reservacion.usuario",
                                   "reservacion.usuario.rol", "reservacion.habitacion",
                                   "reservacion.oferta"})
    List<Pago> findAll();

    @EntityGraph(attributePaths = {"metodoPago", "reservacion", "reservacion.usuario",
                                   "reservacion.usuario.rol", "reservacion.habitacion",
                                   "reservacion.oferta"})
    List<Pago> findByReservacion_IdReservacion(Integer idReservacion);

    // Pagos de un usuario a través de sus reservaciones
    @EntityGraph(attributePaths = {"metodoPago", "reservacion", "reservacion.usuario",
                                   "reservacion.usuario.rol", "reservacion.habitacion",
                                   "reservacion.oferta"})
    @Query("SELECT p FROM Pago p WHERE p.reservacion.usuario.idUsuario = :idUsuario")
    List<Pago> findByUsuarioId(Integer idUsuario);
}