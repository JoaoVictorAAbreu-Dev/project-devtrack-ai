package com.joaovictor.devtrackai.service;

import com.joaovictor.devtrackai.dto.WeeklySummaryResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WeeklySummaryService {
    public WeeklySummaryResponse buildWeeklySummary() {
        return new WeeklySummaryResponse(
                18,
                13,
                72,
                List.of("Entrega do painel principal concluída", "Backlog priorizado por impacto"),
                List.of("Fechar a tarefa crítica vencida", "Bloquear tempo de estudo para Spring Security", "Reduzir o WIP da próxima semana")
        );
    }
}
