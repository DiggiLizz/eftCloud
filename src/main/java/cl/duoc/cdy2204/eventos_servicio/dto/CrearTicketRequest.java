package cl.duoc.cdy2204.eventos_servicio.dto;

import java.math.BigDecimal;

public record CrearTicketRequest(Long eventoId, String usuarioId, int cantidad, BigDecimal precioUnitario) {}
