package com.grupo10.skillsphere.service;

import com.grupo10.skillsphere.config.SupabaseClient;
import com.grupo10.skillsphere.model.dto.CertificateDTO;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class CertificateService {

    private final SupabaseClient supabaseClient;

    public CertificateService(SupabaseClient supabaseClient) {
        this.supabaseClient = supabaseClient;
    }

    // Obtener todos los certificados desde Supabase REST
    public List<CertificateDTO> findAll() {
        CertificateDTO[] response = supabaseClient.get("certificates", null, CertificateDTO[].class);
        return response == null ? Collections.emptyList() : Arrays.asList(response);
    }

    // Buscar un certificado por ID
    public Optional<CertificateDTO> findById(Long id) {
        CertificateDTO[] response = supabaseClient.get("certificates", "id=eq." + id, CertificateDTO[].class);
        return response == null || response.length == 0 ? Optional.empty() : Optional.of(response[0]);
    }

    // Crear o guardar un certificado
    public CertificateDTO save(CertificateDTO certificate) {
        CertificateDTO[] response = supabaseClient.post("certificates", certificate, CertificateDTO[].class);
        return response != null && response.length > 0 ? response[0] : null;
    }

    // Actualizar un certificado existente
    public CertificateDTO update(Long id, CertificateDTO certificateDetails) {
        CertificateDTO[] response = supabaseClient.patch("certificates", "id=eq." + id, certificateDetails, CertificateDTO[].class);
        if (response == null || response.length == 0) {
            throw new RuntimeException("Certificado no encontrado con id: " + id);
        }
        return response[0];
    }

    // Eliminar un certificado por ID
    public void deleteById(Long id) {
        supabaseClient.delete("certificates", "id=eq." + id);
    }
}
