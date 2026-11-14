package com.jcaa.udec;

import java.util.Scanner;

import com.jcaa.udec.collections.adapter.persistence.memory.EliminarVehiculoAdapter;
import com.jcaa.udec.collections.adapter.persistence.memory.GuardarUsuarioAdapter;
import com.jcaa.udec.collections.adapter.persistence.memory.GuardarVehiculoAdapter;
import com.jcaa.udec.collections.adapter.persistence.memory.ObtenerUsuariosAdapter;
import com.jcaa.udec.collections.adapter.persistence.memory.ObtenerVehiculosAdapter;
import com.jcaa.udec.collections.application.service.AgregarUsuarioService;
import com.jcaa.udec.collections.application.service.EliminarVehiculoService;
import com.jcaa.udec.collections.application.service.ObtenerUsuariosService;
import com.jcaa.udec.collections.application.service.ObtenerVehiculosService;
import com.jcaa.udec.collections.application.service.RegistrarVehiculoService;
import com.jcaa.udec.collections.application.service.ports.in.AgregarUsuarioUseCase;
import com.jcaa.udec.collections.application.service.ports.in.ObtenerUsuarioUseCase;
import com.jcaa.udec.collections.domain.port.out.GuardarUsuarioPort;
import com.jcaa.udec.collections.domain.port.out.ObtenerUsuariosPort;
import com.jcaa.udec.collections.entrypoint.cli.GuiCli;
import com.jcaa.udec.collections.entrypoint.controller.UsuarioControlador;
import com.jcaa.udec.collections.entrypoint.controller.UsuarioControladorImpl;
import com.jcaa.udec.collections.entrypoint.controller.VehiculoControlador;

public class Main {
    public static void main(String[] args) {
        GuardarUsuarioPort guardarUsuarioPort = new GuardarUsuarioAdapter();
        ObtenerUsuariosPort obtenerUsuariosPort = new ObtenerUsuariosAdapter();
        AgregarUsuarioUseCase agregarUsuarioUseCase = new AgregarUsuarioService(guardarUsuarioPort);
        ObtenerUsuarioUseCase obtenerUsuarioUseCase = new ObtenerUsuariosService(obtenerUsuariosPort);
        UsuarioControlador usuarioControlador =
                new UsuarioControladorImpl(agregarUsuarioUseCase, obtenerUsuarioUseCase);

        GuardarVehiculoAdapter guardarVehiculoAdapter = new GuardarVehiculoAdapter();
        RegistrarVehiculoService registrarVehiculoService = new RegistrarVehiculoService(guardarVehiculoAdapter);
        ObtenerVehiculosService obtenerVehiculosService =
        new ObtenerVehiculosService(guardarVehiculoAdapter, new ObtenerVehiculosAdapter());
        EliminarVehiculoService eliminarVehiculoService =
        new EliminarVehiculoService(new EliminarVehiculoAdapter());
        
        VehiculoControlador vehiculoControlador =
        new VehiculoControlador(registrarVehiculoService, obtenerVehiculosService, eliminarVehiculoService);

        GuiCli guiCli = new GuiCli(usuarioControlador,vehiculoControlador, new Scanner(System.in));
        guiCli.ejecutarAccion();
    }
}
