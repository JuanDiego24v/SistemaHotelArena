package com.proyecto.sistema_hotel.tourvirtual.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proyecto.sistema_hotel.tourvirtual.dto.HotspotTourRequest;
import com.proyecto.sistema_hotel.tourvirtual.dto.HotspotTourResponse;
import com.proyecto.sistema_hotel.tourvirtual.entity.EscenaTourEntity;
import com.proyecto.sistema_hotel.tourvirtual.entity.HotspotTourEntity;
import com.proyecto.sistema_hotel.tourvirtual.mapper.HotspotTourMapper;
import com.proyecto.sistema_hotel.tourvirtual.repository.EscenaTourRepository;
import com.proyecto.sistema_hotel.tourvirtual.repository.HotspotTourRepository;

@Service
@Transactional
public class HotspotTourService {

        private final HotspotTourRepository hotspotRepository;
        private final EscenaTourRepository escenaRepository;
        private final HotspotTourMapper mapper;

        public HotspotTourService(
                        HotspotTourRepository hotspotRepository,
                        EscenaTourRepository escenaRepository,
                        HotspotTourMapper mapper) {

                this.hotspotRepository = hotspotRepository;
                this.escenaRepository = escenaRepository;
                this.mapper = mapper;
        }

        public HotspotTourResponse crear(
                        HotspotTourRequest request) {

                EscenaTourEntity origen = escenaRepository.findById(
                                request.getIdEscenaOrigen())
                                .orElseThrow(() -> new RuntimeException(
                                                "Escena origen no encontrada"));

                EscenaTourEntity destino = escenaRepository.findById(
                                request.getIdEscenaDestino())
                                .orElseThrow(() -> new RuntimeException(
                                                "Escena destino no encontrada"));

                HotspotTourEntity hotspot = mapper.toEntity(request);

                hotspot.setEscena(origen);
                hotspot.setEscenaDestino(destino);

                return mapper.toResponse(
                                hotspotRepository.save(hotspot));
        }

        public void eliminar(Long id) {

                HotspotTourEntity hotspot = hotspotRepository.findById(id)
                                .orElseThrow(() -> new RuntimeException(
                                                "Hotspot no encontrado"));

                hotspotRepository.delete(hotspot);
        }

        @Transactional(readOnly = true)
        public List<HotspotTourResponse> listarPorEscena(
                        Long idEscena) {

                return mapper.toResponseList(
                                hotspotRepository
                                                .findByEscenaIdEscena(idEscena));
        }
}