package dados;

import modelo.Motorista;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MotoristaDAO {

    public void inserir(Motorista motorista) throws SQLException {

        String sql = """
                INSERT INTO motorista (nome, fone)
                VALUES (?, ?)
                RETURNING id
                """;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, motorista.getNome());
            ps.setString(2, motorista.getFone());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                motorista.setId(rs.getInt("id"));
            }
        }
    }

    public void alterar(Motorista motorista) throws SQLException {

        String sql = """
                UPDATE motorista
                   SET nome = ?,
                       fone = ?
                 WHERE id = ?
                """;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, motorista.getNome());
            ps.setString(2, motorista.getFone());
            ps.setInt(3, motorista.getId());

            ps.executeUpdate();
        }
    }

    public void excluir(Integer id) throws SQLException {

        String sql = """
                DELETE FROM motorista
                 WHERE id = ?
                """;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();
        }
    }

    public Motorista buscar(Integer id) throws SQLException {

        String sql = """
                SELECT *
                  FROM motorista
                 WHERE id = ?
                """;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return criarMotorista(rs);
            }

            return null;
        }
    }

    public List<Motorista> listar() throws SQLException {

        List<Motorista> lista = new ArrayList<>();

        String sql = """
                SELECT *
                  FROM motorista
              ORDER BY nome
                """;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Motorista novo = criarMotorista(rs);
                lista.add(novo);
            }
        }

        return lista;
    }

    private Motorista criarMotorista(ResultSet rs) throws SQLException {

        Motorista motorista = new Motorista();

        motorista.setId(rs.getInt("id"));
        motorista.setNome(rs.getString("nome"));
        motorista.setFone(rs.getString("fone"));

        return motorista;
    }

}