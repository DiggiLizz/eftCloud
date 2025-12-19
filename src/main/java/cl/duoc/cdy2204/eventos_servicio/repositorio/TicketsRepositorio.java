package cl.duoc.cdy2204.eventos_servicio.repositorio;

import cl.duoc.cdy2204.eventos_servicio.dominio.Ticket;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketsRepositorio extends JpaRepository<Ticket, Long> {}