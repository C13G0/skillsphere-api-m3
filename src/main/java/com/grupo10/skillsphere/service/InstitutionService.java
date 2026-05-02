package com.grupo10.skillsphere.service;

import com.grupo10.skillsphere.model.dto.InstitutionDTO;
import com.grupo10.skillsphere.config.SupabaseClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class InstitutionService {

    @Autowired
    private SupabaseClient supabaseClient;

    // Obtener todas las instituciones
    public List<InstitutionDTO> findAll() {
        InstitutionDTO[] institutions = supabaseClient.get("institutions", null, InstitutionDTO[].class);
        return Arrays.asList(institutions);
    }

    // Buscar una institución por ID
    public Optional<InstitutionDTO> findById(Long id) {
        InstitutionDTO[] institutions = supabaseClient.get("institutions", "id=eq." + id, InstitutionDTO[].class);
        return institutions.length > 0 ? Optional.of(institutions[0]) : Optional.empty();
    }

    // Crear o guardar una institución
    public InstitutionDTO save(InstitutionDTO institution) {
        return supabaseClient.post("institutions", institution, InstitutionDTO.class);
    }

    // Actualizar una institución existente
    public InstitutionDTO update(Long id, InstitutionDTO institutionDetails) {
        return supabaseClient.patch("institutions", "id=eq." + id, institutionDetails, InstitutionDTO.class);
    }

    // Eliminar una institución por ID
    public void deleteById(Long id) {
        supabaseClient.delete("institutions", "id=eq." + id);
    }
}
