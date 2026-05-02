package com.grupo10.skillsphere.service;

import com.grupo10.skillsphere.model.dto.StudentDTO;
import com.grupo10.skillsphere.config.SupabaseClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private SupabaseClient supabaseClient;

    // Obtener todos los estudiantes
    public List<StudentDTO> findAll() {
        StudentDTO[] students = supabaseClient.get("students", null, StudentDTO[].class);
        return Arrays.asList(students);
    }

    // Buscar un estudiante por ID
    public Optional<StudentDTO> findById(Long id) {
        StudentDTO[] students = supabaseClient.get("students", "id=eq." + id, StudentDTO[].class);
        return students.length > 0 ? Optional.of(students[0]) : Optional.empty();
    }

    // Crear o guardar un estudiante
    public StudentDTO save(StudentDTO student) {
        return supabaseClient.post("students", student, StudentDTO.class);
    }

    // Actualizar un estudiante existente
    public StudentDTO update(Long id, StudentDTO studentDetails) {
        return supabaseClient.patch("students", "id=eq." + id, studentDetails, StudentDTO.class);
    }

    // Eliminar un estudiante por ID
    public void deleteById(Long id) {
        supabaseClient.delete("students", "id=eq." + id);
    }
}
