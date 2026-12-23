package com.unal.cash.Database.datos;

import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class ConexionTest {

    @Test
    void closeMethodsIgnoreNullResources() {
        assertDoesNotThrow(() -> Conexion.close((ResultSet) null));
        assertDoesNotThrow(() -> Conexion.close((PreparedStatement) null));
        assertDoesNotThrow(() -> Conexion.close((Connection) null));
        assertDoesNotThrow(() -> Conexion.close((Statement) null));
    }
}
