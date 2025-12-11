package com.skillnet.service;

import com.skillnet.entity.Estudiante;
import com.skillnet.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class EstudianteService {
    
    @Autowired
    private EstudianteRepository estudianteRepository;
    
    public void crearEstudiante(Estudiante estudiante) {
        estudianteRepository.insertarEstudiante(estudiante);
    }
    
    public List<Estudiante> obtenerTodosLosEstudiantes() {
        return estudianteRepository.obtenerEstudiantes();
    }
    
    public Estudiante obtenerEstudiantePorId(Long id) {
        return estudianteRepository.obtenerEstudiantePorId(id);
    }
    
    public void actualizarEstudiante(Estudiante estudiante) {
        estudianteRepository.actualizarEstudiante(estudiante);
    }
    
    public void eliminarEstudiante(Long id) {
        estudianteRepository.eliminarEstudiante(id);
    }
    
    public void actualizarTelefono(Long id, String nuevoTelefono) {
        estudianteRepository.actualizarTelefono(id, nuevoTelefono);
    }
    
    public String obtenerNombreCompleto(Long id) {
        return estudianteRepository.obtenerNombreCompleto(id);
    }
    
    public Double obtenerPromedioEstudiante(Long id) {
        return estudianteRepository.obtenerPromedioEstudiante(id);
    }
    
    public List<String> obtenerEstudiantesSinCertificacion() {
        return estudianteRepository.obtenerEstudiantesSinCertificacion();
    }
}