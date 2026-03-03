package vn.edu.fpt.bdbp.dogservice.mapping;

import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleResponseDto;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;

/**
 * Map giữa Couple entity và Couple DTO (create, response). Dùng trong CoupleService.
 */
@Component
public class CoupleMapper {

    /** Entity → CoupleResponseDto (dùng cho GET, POST response). */
    public CoupleResponseDto entityToResponseDto(Couple entity) {
        if (entity == null) return null;
        return new CoupleResponseDto(
                entity.getId(),
                entity.getDadDogCode(),
                entity.getMomDogCode(),
                entity.getMatingDate(),
                entity.getStatus()
        );
    }

    /** CoupleCreateDto → Couple entity mới (dùng cho create cặp đôi). */
    public Couple createDtoToNewEntity(CoupleCreateDto dto) {
        if (dto == null) return null;
        Couple entity = new Couple();
        entity.setDadDogCode(dto.getDadDogCode());
        entity.setMomDogCode(dto.getMomDogCode());
        entity.setMatingDate(dto.getMatingDate());
        entity.setStatus(dto.getStatus());
        return entity;
    }
}
