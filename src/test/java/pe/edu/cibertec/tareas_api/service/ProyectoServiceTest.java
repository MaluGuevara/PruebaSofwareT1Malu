package pe.edu.cibertec.tareas_api.service;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import pe.edu.cibertec.tareas_api.model.Proyecto;
import pe.edu.cibertec.tareas_api.model.Usuario;
import pe.edu.cibertec.tareas_api.repository.ProyectoRepository;
import pe.edu.cibertec.tareas_api.repository.UsuarioRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProyectoServiceTest {

    @Mock
    private ProyectoRepository proyectoRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private ProyectoService proyectoService;

    public ProyectoServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void listarTodos() {
        Proyecto p = new Proyecto();
        p.setId(1L);

        when(proyectoRepository.findAll()).thenReturn(List.of(p));

        List<Proyecto> resultado = proyectoService.listarTodos();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
    }

    @Test
    void buscarPorId_Exitoso() {
        Proyecto p = new Proyecto();
        p.setId(1L);
        p.setNombre("Proyecto Demo");

        when(proyectoRepository.findById(1L)).thenReturn(Optional.of(p));

        Optional<Proyecto> resultado = proyectoService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Proyecto Demo", resultado.get().getNombre());
    }

    @Test
    void crear_Exitoso() {
        Usuario u = new Usuario();
        u.setId(1L);
        u.setActivo(true);

        Proyecto p = new Proyecto();
        p.setFechaInicio(LocalDate.now());
        p.setFechaFin(LocalDate.now().plusDays(10));
        p.setUsuario(u);

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(u));
        when(proyectoRepository.save(p)).thenReturn(p);

        Proyecto resultado = proyectoService.crear(p);

        assertNotNull(resultado);
        verify(proyectoRepository).save(p);
    }

    @Test
    void crear_FechaInvalida() {
        Proyecto p = new Proyecto();
        p.setFechaInicio(LocalDate.now());
        p.setFechaFin(LocalDate.now().minusDays(1));

        assertThrows(RuntimeException.class, () -> proyectoService.crear(p));
    }
}
