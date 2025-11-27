package pe.edu.cibertec.tareas_api.service;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import pe.edu.cibertec.tareas_api.model.Proyecto;
import pe.edu.cibertec.tareas_api.model.Tarea;
import pe.edu.cibertec.tareas_api.repository.ProyectoRepository;
import pe.edu.cibertec.tareas_api.repository.TareaRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TareaServiceTest {

    @Mock
    private TareaRepository tareaRepository;

    @Mock
    private ProyectoRepository proyectoRepository;

    @InjectMocks
    private TareaService tareaService;

    public TareaServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void listarTodos() {
        Tarea tarea = new Tarea();
        tarea.setId(1L);

        when(tareaRepository.findAll()).thenReturn(List.of(tarea));

        List<Tarea> resultado = tareaService.listarTodos();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
    }

    @Test
    void crear_Exitoso() {
        Proyecto p = new Proyecto();
        p.setId(1L);
        p.setActivo(true);

        Tarea t = new Tarea();
        t.setEstado("PENDIENTE");
        t.setPrioridad("ALTA");
        t.setProyecto(p);

        when(proyectoRepository.findById(1L)).thenReturn(Optional.of(p));
        when(tareaRepository.save(t)).thenReturn(t);

        Tarea resultado = tareaService.crear(t);

        assertNotNull(resultado);
        verify(tareaRepository).save(t);
    }

    @Test
    void crear_EstadoInvalido() {
        Tarea t = new Tarea();
        t.setEstado("INVALIDO");
        t.setPrioridad("MEDIA");
        t.setProyecto(new Proyecto());

        assertThrows(RuntimeException.class, () -> tareaService.crear(t));
    }
}
