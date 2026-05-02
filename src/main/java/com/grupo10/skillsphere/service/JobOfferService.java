package com.grupo10.skillsphere.service;

import com.grupo10.skillsphere.config.SupabaseClient;
import com.grupo10.skillsphere.model.dto.JobOfferDTO;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class JobOfferService {

    private final SupabaseClient supabaseClient;

    public JobOfferService(SupabaseClient supabaseClient) {
        this.supabaseClient = supabaseClient;
    }

    // Obtener todas las ofertas laborales desde Supabase REST
    public List<JobOfferDTO> findAll() {
        JobOfferDTO[] response = supabaseClient.get("job_offers", null, JobOfferDTO[].class);
        return response == null ? Collections.emptyList() : Arrays.asList(response);
    }

    // Buscar una oferta laboral por ID
    public Optional<JobOfferDTO> findById(Long id) {
        JobOfferDTO[] response = supabaseClient.get("job_offers", "id=eq." + id, JobOfferDTO[].class);
        return response == null || response.length == 0 ? Optional.empty() : Optional.of(response[0]);
    }

    // Crear o guardar una oferta laboral
    public JobOfferDTO save(JobOfferDTO jobOffer) {
        JobOfferDTO[] response = supabaseClient.post("job_offers", jobOffer, JobOfferDTO[].class);
        return response != null && response.length > 0 ? response[0] : null;
    }

    // Actualizar una oferta laboral existente
    public JobOfferDTO update(Long id, JobOfferDTO jobOfferDetails) {
        JobOfferDTO[] response = supabaseClient.patch("job_offers", "id=eq." + id, jobOfferDetails, JobOfferDTO[].class);
        if (response == null || response.length == 0) {
            throw new RuntimeException("Oferta laboral no encontrada con id: " + id);
        }
        return response[0];
    }

    // Eliminar una oferta laboral por ID
    public void deleteById(Long id) {
        supabaseClient.delete("job_offers", "id=eq." + id);
    }
}
