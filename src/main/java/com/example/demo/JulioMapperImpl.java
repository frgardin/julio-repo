package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class JulioMapperImpl implements JulioMapper {

    @Override
    public JulioDTO toDTO(Julio source) {
        if (source == null) {
            return null;
        }
        return new JulioDTO(source.getId(), source.getName(), source.getLastName());
    }

    @Override
    public Julio toEntity(JulioDTO source) {
        if (source == null) {
            return null;
        }
        Julio entity = new Julio();
        updateFields(source, entity);

        return entity;
    }

    @Override
    public Julio updateEntity(JulioDTO source, Julio saved) {
        if (source == null || saved == null) {
            return saved;
        }
        updateFields(source, saved);
        return saved;
    }

    private static void updateFields(JulioDTO source, Julio entity) {
        entity.setName(source.name());
        entity.setLastName(source.lastName());
    }
}
