package com.alison.spacesim;

import static org.assertj.core.api.Assertions.assertThat;

import java.sql.Connection;
import java.sql.SQLException;
import javax.sql.DataSource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/** Checks that the "test" profile uses in-memory H2, so tests never need Docker. */
@SpringBootTest
@ActiveProfiles("test")
class TestProfileTests {

  @Autowired private DataSource dataSource;

  @Test
  void testProfileUsesH2() throws SQLException {
    try (Connection connection = dataSource.getConnection()) {
      assertThat(connection.getMetaData().getDatabaseProductName()).isEqualTo("H2");
    }
  }
}
