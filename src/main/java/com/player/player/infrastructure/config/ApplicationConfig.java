package com.player.player.infrastructure.config;

import com.player.player.application.usecase.PlayerUseCase;
import com.player.player.application.usecase.TeamUseCase;
import com.player.player.application.port.in.PlayerUseCasePort;
import com.player.player.application.port.in.TeamUseCasePort;
import com.player.player.application.port.out.PlayerRepository;
import com.player.player.application.port.out.TeamRepository;
import com.player.player.infrastructure.adapter.persistence.PlayerRepositoryAdapter;
import com.player.player.infrastructure.adapter.persistence.TeamRepositoryAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public PlayerUseCasePort playerUseCasePort(PlayerRepositoryAdapter playerRepository, TeamRepositoryAdapter teamRepository) {
        return new PlayerUseCase(playerRepository, teamRepository, 
            new com.player.player.domain.service.PlayerDomainService(),
            new com.player.player.domain.service.PlayerTeamService());
    }

    @Bean
    public TeamUseCasePort teamUseCasePort(TeamRepositoryAdapter teamRepository) {
        return new TeamUseCase(teamRepository, new com.player.player.domain.service.TeamDomainService());
    }
}