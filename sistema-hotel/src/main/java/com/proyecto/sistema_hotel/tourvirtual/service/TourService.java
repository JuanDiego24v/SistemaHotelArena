package com.proyecto.sistema_hotel.tourvirtual.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proyecto.sistema_hotel.tourvirtual.dto.EscenaTourResponse;
import com.proyecto.sistema_hotel.tourvirtual.entity.EscenaTourEntity;
import com.proyecto.sistema_hotel.tourvirtual.mapper.EscenaTourMapper;
import com.proyecto.sistema_hotel.tourvirtual.repository.EscenaTourRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class TourService {

    private final EscenaTourRepository escenaRepository;
    private final EscenaTourMapper escenaMapper;

    public TourService(
            EscenaTourRepository escenaRepository,
            EscenaTourMapper escenaMapper) {

        this.escenaRepository = escenaRepository;
        this.escenaMapper = escenaMapper;
    }

    public List<EscenaTourResponse> obtenerRecorridoCompleto() {

        List<EscenaTourEntity> escenas = escenaRepository.findByActivaTrueOrderByPisoAsc();

        return escenaMapper.toResponseList(
                escenas);
    }
}
