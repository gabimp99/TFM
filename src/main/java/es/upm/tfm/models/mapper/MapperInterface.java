package es.upm.tfm.models.mapper;

import es.upm.tfm.models.dto.AbstractDTO;
import es.upm.tfm.models.model.BaseEntity;

public interface MapperInterface<E extends BaseEntity, D extends AbstractDTO> {
    D convertToDto(E entity);

    E convertToEntity(D dto);
}
