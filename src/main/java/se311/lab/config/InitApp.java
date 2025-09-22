package se311.lab.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;
import se311.lab.entity.Event;
import se311.lab.entity.Organizer;
import se311.lab.repository.EventRepository;
import se311.lab.repository.OrganizeRepository;

@Component
@RequiredArgsConstructor

public class InitApp implements ApplicationListener<ApplicationReadyEvent> {
    final EventRepository eventRepository;
    final OrganizeRepository organizerRepository;
    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        eventRepository.save(Event.builder()
                .category("Academic")
                .title("Midterm Exam")
                .description("A time for taking the exam")
                .location("CAMT Building")
                .date("3rd Sept")
                .time("3.00-4.00 pm.")
                .petAllowed(false)
                .organizer("CAMT").build());
        eventRepository.save(Event.builder()
                .category("Academic")
                .title("Commencement Day")
                .description("A time for celebration")
                .location("CMU Convention hall")
                .date("21th Jan")
                .time("8.00am-4.00 pm.")
                .petAllowed(false)
                .organizer("CMU").build());
        eventRepository.save(Event.builder()
                .category("Cultural")
                .title("Loy Krathong")
                .description("A time for Krathong")
                .location("Ping River")
                .date("21th Nov")
                .time("8.00-10.00 pm.")
                .petAllowed(false)
                .organizer("Chiang Mai").build());
        eventRepository.save(Event.builder()
                .category("Cultural")
                .title("Songkran")
                .description("Let's Play Water")
                .location("Chiang Mai Moat")
                .date("13th April")
                .time("10.00 am - 6.00 pm.")
                .petAllowed(true)
                .organizer("Chiang Mai Municipality").build());
        organizerRepository.save(Organizer.builder()
                .address("Meow Town")
                .name("Kat Laydee")
                .build());
        organizerRepository.save(Organizer.builder()
                .address("Flora City")
                .name("Fern Pollin")
                .build());

        organizerRepository.save(Organizer.builder()
                .address("Flora City")
                .name("Fern Pollin")
                .build());

        organizerRepository.save(Organizer.builder()
                .address("Playa Del Carmen")
                .name("Carey Wales")
                .build());

        organizerRepository.save(Organizer.builder()
                .address("Green Park Central")
                .name("EcoFuture Group")
                .build());

        organizerRepository.save(Organizer.builder()
                .address("Nature Reserve Trail")
                .name("Camera Club Collective")
                .build());
    }
}
