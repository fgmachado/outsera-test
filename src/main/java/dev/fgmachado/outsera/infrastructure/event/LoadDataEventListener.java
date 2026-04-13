package dev.fgmachado.outsera.infrastructure.event;

import dev.fgmachado.outsera.infrastructure.service.LoadDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoadDataEventListener {

    private final LoadDataService loadDataService;

    @EventListener(ApplicationReadyEvent.class)
    public void loadData() {
        loadDataService.loadDataFromFile();
    }
}
