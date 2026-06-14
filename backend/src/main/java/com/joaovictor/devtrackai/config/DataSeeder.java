package com.joaovictor.devtrackai.config;

import com.joaovictor.devtrackai.model.ProjectEntity;
import com.joaovictor.devtrackai.model.StudyGoalEntity;
import com.joaovictor.devtrackai.model.TaskEntity;
import com.joaovictor.devtrackai.model.UserAccount;
import com.joaovictor.devtrackai.repository.ProjectRepository;
import com.joaovictor.devtrackai.repository.StudyGoalRepository;
import com.joaovictor.devtrackai.repository.TaskRepository;
import com.joaovictor.devtrackai.repository.UserAccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seed(UserAccountRepository userRepository,
                           ProjectRepository projectRepository,
                           TaskRepository taskRepository,
                           StudyGoalRepository studyGoalRepository,
                           PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("devtrack.admin").isEmpty()) {
                userRepository.save(new UserAccount("devtrack.admin", passwordEncoder.encode("devtrack@123"), "DevTrack Admin", "ADMIN"));
            }

            if (projectRepository.count() == 0) {
                projectRepository.save(new ProjectEntity("DevTrack AI", "Productivity platform", "Active", 82));
                projectRepository.save(new ProjectEntity("TaskFlow Dev", "Portfolio backend", "Active", 67));
                projectRepository.save(new ProjectEntity("Study Rhythm", "Study consistency", "Planning", 41));
            }

            if (taskRepository.count() == 0) {
                taskRepository.save(new TaskEntity("Implement dashboard metrics", "DevTrack AI", "High", LocalDate.now().plusDays(1), "In Progress"));
                taskRepository.save(new TaskEntity("Write unit tests for summaries", "DevTrack AI", "High", LocalDate.now().plusDays(2), "Open"));
                taskRepository.save(new TaskEntity("Refactor backend services", "TaskFlow Dev", "Medium", LocalDate.now().plusDays(4), "Open"));
                taskRepository.save(new TaskEntity("Review study backlog", "Study Rhythm", "Low", LocalDate.now().minusDays(1), "Overdue"));
            }

            if (studyGoalRepository.count() == 0) {
                studyGoalRepository.save(new StudyGoalEntity("Spring Security JWT", 70, "In Progress"));
                studyGoalRepository.save(new StudyGoalEntity("PostgreSQL indexing", 35, "In Progress"));
                studyGoalRepository.save(new StudyGoalEntity("React component design", 90, "Nearly Done"));
            }
        };
    }
}
