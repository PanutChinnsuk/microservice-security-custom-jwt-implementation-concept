package com.panut.proj.userservice.integration.user;

import com.panut.proj.userservice.api.request.UserAddRequest;
import com.panut.proj.userservice.api.responsebody.UserResponseBody;
import com.panut.proj.userservice.application.backend.user.service.UserCreateService;
import com.panut.proj.userservice.infrastructure.repository.UserRepository;
import com.panut.proj.userservice.infrastructure.repository.UserRoleRepository;
import com.panut.proj.userservice.integration.SpringIntegrationDevProfile;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.test.StepVerifier;

import java.util.concurrent.atomic.AtomicReference;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class UserCreateServiceTest implements SpringIntegrationDevProfile{
    @Autowired
    private UserCreateService userCreateService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserRoleRepository userRoleRepository;

    private WebTestClient webTestClient;

    private AtomicReference<UserResponseBody> body = new AtomicReference<>();

    @LocalServerPort
    private int port;




    @BeforeEach
    public void setUp() {
        webTestClient = WebTestClient.bindToServer()
                .baseUrl("http://localhost:" + port)
                .build();
    }


    @AfterAll
    public void cleanUp() {
        String userId = body.get().getUserId();
        userRoleRepository.deleteByUserId(userId).block();
        userRepository.deleteById(userId).block();
    }


    @Test
    void shouldCreateUser() {
        UserAddRequest userAddRequest = new UserAddRequest();
        userAddRequest.setUsername("username");
        userAddRequest.setUserPassword("password");

        UserResponseBody after = webTestClient
                .post()
                .uri("/user/admin/add")
                .bodyValue(userAddRequest)
                .exchange()
                .expectStatus().isOk()
                .expectBody(UserResponseBody.class)
                .returnResult()
                .getResponseBody();
        body.set(after);

        StepVerifier.create(userRoleRepository.findByUserId(after.getUserId()))
                .assertNext(a -> Assertions.assertEquals(after.getUserId(),
                        a.getUserId()))
                .verifyComplete();


    }


}
