package com.veterinaria.dao;

import com.veterinaria.DAO.Class.EmpleadoDAOImpl;
import com.veterinaria.DAO.DBInitializer;
import com.veterinaria.model.Empleado;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class EmpleadoDAOTest {

    private EmpleadoDAOImpl empleadoDAO;

    @BeforeAll
    static void inicializarBD() {
        DBInitializer.inicializar(); // Crea las tablas
    }

    @BeforeEach
    void setUp() {
        empleadoDAO = new EmpleadoDAOImpl();
    }

    @Test
    @DisplayName("Registrar empleado nuevo")
    void testRegistrarEmpleado() {
        Empleado empleado = new Empleado(0, "Juan Test", "juan_test", "1234");

        boolean resultado = empleadoDAO.registrarEmpleado(empleado);

        assertTrue(resultado, "El empleado debería registrarse correctamente");
    }

    @Test
    @DisplayName("No permitir usuario duplicado")
    void testUsuarioDuplicado() {
        Empleado empleado1 = new Empleado(0, "Maria", "maria_test", "abcd");
        Empleado empleado2 = new Empleado(0, "Maria Clon", "maria_test", "xxxx");

        empleadoDAO.registrarEmpleado(empleado1);
        boolean resultado = empleadoDAO.registrarEmpleado(empleado2);

        assertFalse(resultado, "NO se debe permitir registrar un username duplicado");
    }

    @Test
    @DisplayName("Buscar empleado por username")
    void testBuscarPorUsername() {
        Empleado empleado = new Empleado(0, "Carlos", "carlos_test", "pass");
        empleadoDAO.registrarEmpleado(empleado);

        Empleado encontrado = empleadoDAO.buscarPorUsername("carlos_test");

        assertNotNull(encontrado, "Debería encontrar el empleado registrado");
        assertEquals("carlos_test", encontrado.getUsername());
    }
}
