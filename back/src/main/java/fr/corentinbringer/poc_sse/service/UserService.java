package fr.corentinbringer.poc_sse.service;

import fr.corentinbringer.poc_sse.model.User;
import fr.corentinbringer.poc_sse.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.stereotype.Service;
import reactor.core.publisher.*;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final UserRepository userRepository;

    private final Sinks.Many<User> sink = Sinks.many().multicast().onBackpressureBuffer();

    public User updateUser(Long id, User updated) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setFirstName(updated.getFirstName());
        user.setLastName(updated.getLastName());
        user.setEmail(updated.getEmail());

        User saved = userRepository.save(user);
        notifyClients(saved);
        return saved;
    }

    public User createUser(User user) {
        User saved = userRepository.save(user);
        notifyClients(saved);
        return saved;
    }

    public Flux<ServerSentEvent<User>> getUserStream() {
        log.info("[SSE] New subscriber to stream");
        return sink.asFlux()
                .doOnSubscribe(sub -> log.info("[SSE] Subscription started"))
                .map(user -> ServerSentEvent.builder(user).event("user-updated").build());
    }

    public void notifyClients(User user) {
        sink.tryEmitNext(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
