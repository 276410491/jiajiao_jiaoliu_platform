package com.jiajiao.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ScheduleInfoListTypeHandler extends BaseTypeHandler<List<com.jiajiao.entity.dto.ScheduleInfo>> {

    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    static {
        JavaTimeModule javaTimeModule = new JavaTimeModule();
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("H:mm");
        javaTimeModule.addSerializer(LocalTime.class, new LocalTimeSerializer(timeFormatter));
        javaTimeModule.addDeserializer(LocalTime.class, new LocalTimeDeserializer(timeFormatter));
        objectMapper.registerModule(javaTimeModule);
    }

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, List<com.jiajiao.entity.dto.ScheduleInfo> parameter, JdbcType jdbcType) throws SQLException {
        try {
            ps.setString(i, objectMapper.writeValueAsString(parameter));
        } catch (Exception e) {
            throw new SQLException("Error converting ScheduleInfo List to JSON", e);
        }
    }

    @Override
    public List<com.jiajiao.entity.dto.ScheduleInfo> getNullableResult(ResultSet rs, String columnName) throws SQLException {
        return parseJson(rs.getString(columnName));
    }

    @Override
    public List<com.jiajiao.entity.dto.ScheduleInfo> getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        return parseJson(rs.getString(columnIndex));
    }

    @Override
    public List<com.jiajiao.entity.dto.ScheduleInfo> getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        return parseJson(cs.getString(columnIndex));
    }

    private List<com.jiajiao.entity.dto.ScheduleInfo> parseJson(String json) {
        if (json == null || json.trim().isEmpty()) {
            return null;
        }
        try {
            return objectMapper.readValue(json, new TypeReference<List<com.jiajiao.entity.dto.ScheduleInfo>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Error parsing JSON to List<ScheduleInfo>: " + e.getMessage(), e);
        }
    }
}
