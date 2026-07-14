package hollowknight.matinkhorasani.github.io.utils;

import hollowknight.matinkhorasani.github.io.model.GameSaveData;
import java.sql.*;
import java.time.LocalDateTime;

public class SaveManager {
    private static final String DB_URL = "jdbc:sqlite:saves.db";
    public static final int SAVE_SLOT_COUNT = 4;

    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("SQLite JDBC driver not found", e);
        }
        createTableIfNotExists();
    }

    private static Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    private static void createTableIfNotExists() {
        String sql = "CREATE TABLE IF NOT EXISTS save_slots (" +
            "slot_id INTEGER PRIMARY KEY," +
            "masks INTEGER NOT NULL," +
            "soul INTEGER NOT NULL," +
            "room_type TEXT NOT NULL," +
            "knight_x REAL NOT NULL," +
            "knight_y REAL NOT NULL," +
            "death_count INTEGER NOT NULL," +
            "enemies_killed INTEGER NOT NULL," +
            "play_time REAL NOT NULL," +
            "boss_defeated INTEGER NOT NULL," +
            "equipped_charms TEXT," +
            "saved_at TEXT NOT NULL)";
        try (Connection conn = connect(); Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to init save database", e);
        }
    }

    public static void save(int slotId, GameSaveData data) {
        String sql = "INSERT OR REPLACE INTO save_slots " +
            "(slot_id, masks, soul, room_type, knight_x, knight_y, death_count, " +
            "enemies_killed, play_time, boss_defeated, equipped_charms, saved_at) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = connect(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, slotId);
            ps.setInt(2, data.masks);
            ps.setInt(3, data.soul);
            ps.setString(4, data.roomType);
            ps.setFloat(5, data.knightX);
            ps.setFloat(6, data.knightY);
            ps.setInt(7, data.deathCount);
            ps.setInt(8, data.totalEnemiesKilled);
            ps.setFloat(9, data.playTime);
            ps.setInt(10, data.bossDefeated ? 1 : 0);
            ps.setString(11, data.equippedCharms);
            ps.setString(12, LocalDateTime.now().toString());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to save game", e);
        }
    }

    public static GameSaveData load(int slotId) {
        String sql = "SELECT * FROM save_slots WHERE slot_id = ?";
        try (Connection conn = connect(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, slotId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                GameSaveData data = new GameSaveData();
                data.slotId = rs.getInt("slot_id");
                data.masks = rs.getInt("masks");
                data.soul = rs.getInt("soul");
                data.roomType = rs.getString("room_type");
                data.knightX = rs.getFloat("knight_x");
                data.knightY = rs.getFloat("knight_y");
                data.deathCount = rs.getInt("death_count");
                data.totalEnemiesKilled = rs.getInt("enemies_killed");
                data.playTime = rs.getFloat("play_time");
                data.bossDefeated = rs.getInt("boss_defeated") == 1;
                data.equippedCharms = rs.getString("equipped_charms");
                data.savedAt = rs.getString("saved_at");
                return data;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to load game", e);
        }
    }

    public static boolean isSlotUsed(int slotId) {
        return load(slotId) != null;
    }
}
