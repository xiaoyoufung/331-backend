package se311.lab.util;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import se311.lab.entity.Event;
import se311.lab.entity.EventDTO;

import java.util.List;

@Mapper
public interface LabMapper {
    LabMapper INSTANCE = Mappers.getMapper(LabMapper.class);
    EventDTO getEventDto(Event event);
    List<EventDTO> getEventDTOList(List<Event> events);
}
