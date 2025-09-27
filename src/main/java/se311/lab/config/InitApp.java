package se311.lab.config;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;
import se311.lab.entity.Event;
import se311.lab.entity.Organizer;
import se311.lab.entity.Participant;
import se311.lab.repository.EventRepository;
import se311.lab.repository.OrganizeRepository;
import se311.lab.repository.ParticipantRepository;

@Component
@RequiredArgsConstructor

public class InitApp implements ApplicationListener<ApplicationReadyEvent> {
    @Autowired
    final EventRepository eventRepository;
    final OrganizeRepository organizerRepository;
    final ParticipantRepository participantRepository;
    @Override
    @Transactional
    public void onApplicationEvent(ApplicationReadyEvent event) {
        Participant parti1, parti2, parti3, parti4, parti5;
        parti1 = participantRepository.save(Participant.builder()
                .name("John Smith")
                .telNo("081-234-5678")
                .build());

        parti2 = participantRepository.save(Participant.builder()
                .name("Sarah Johnson")
                .telNo("082-345-6789")
                .build());

        parti3 = participantRepository.save(Participant.builder()
                .name("Michael Chen")
                .telNo("083-456-7890")
                .build());

        parti4 = participantRepository.save(Participant.builder()
                .name("Emma Wilson")
                .telNo("084-567-8901")
                .build());

        parti5 = participantRepository.save(Participant.builder()
                .name("David Brown")
                .telNo("085-678-9012")
                .build());
        Organizer org1, org2, org3;
        org1 = organizerRepository.save(Organizer.builder()
                .name("CAMT").build());
        org2 = organizerRepository.save(Organizer.builder()
                .name("CMU").build());
        org3 = organizerRepository.save(Organizer.builder()
                .name("Chiang Mai").build());
        Event tempEvent;
        tempEvent = eventRepository.save(Event.builder()
                .category("Academic")
                .title("Midterm Exam")
                .description("A time for taking the exam")
                .location("CAMT Building")
                .date("3rd Sept")
                .time("3.00-4.00 pm.")
                .petAllowed(false)
                .build());
        tempEvent.setOrganizer(org1);
        org1.getOwnEvents().add(tempEvent);
        parti1.getEventHistory().add(tempEvent);
        parti4.getEventHistory().add(tempEvent);
        parti3.getEventHistory().add(tempEvent);
        tempEvent = eventRepository.save(Event.builder()
                .category("Academic")
                .title("Commencement Day")
                .description("A time for celebration")
                .location("CMU Convention hall")
                .date("21th Jan")
                .time("8.00am-4.00 pm.")
                .petAllowed(false)
                .build());
        tempEvent.setOrganizer(org2);
        org2.getOwnEvents().add(tempEvent);
        parti2.getEventHistory().add(tempEvent);
        parti1.getEventHistory().add(tempEvent);
        parti5.getEventHistory().add(tempEvent);
        parti4.getEventHistory().add(tempEvent);
        tempEvent = eventRepository.save(Event.builder()
                .category("Cultural")
                .title("Loy Krathong")
                .description("A time for Krathong")
                .location("Ping River")
                .date("21th Nov")
                .time("8.00-10.00 pm.")
                .petAllowed(false)
                .build());
        tempEvent.setOrganizer(org3);
        org3.getOwnEvents().add(tempEvent);
        parti3.getEventHistory().add(tempEvent);
        parti1.getEventHistory().add(tempEvent);
        parti4.getEventHistory().add(tempEvent);
        tempEvent = eventRepository.save(Event.builder()
                .category("Cultural")
                .title("Songkran")
                .description("Let's Play Water")
                .location("Chiang Mai Moat")
                .date("13th April")
                .time("10.00 am - 6.00 pm.")
                .petAllowed(true)
                .build());
        tempEvent.setOrganizer(org1);
        org1.getOwnEvents().add(tempEvent);
        parti2.getEventHistory().add(tempEvent);
        parti3.getEventHistory().add(tempEvent);
        parti5.getEventHistory().add(tempEvent);
    }
}
