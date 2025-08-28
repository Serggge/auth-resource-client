package ru.serggge.repositories;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.security.web.csrf.CsrfTokenRepository;
import org.springframework.security.web.csrf.DefaultCsrfToken;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.serggge.entity.UserCsrfToken;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CsrfTokenRepositoryImpl implements CsrfTokenRepository {

    private static final String USER_IDENTIFIER_HEADER = "X-USER-IDENTIFIER";
    private static final String CSRF_HEADER = "X-CSRF-TOKEN";
    private static final String CSRF_ATTRIBUTE = "_csrf";
    private final UserCsrfTokenRepository tokenRepository;

    @Override
    public CsrfToken generateToken(HttpServletRequest request) {
        String generatedToken = UUID.randomUUID()
                                    .toString();
        return new DefaultCsrfToken(CSRF_HEADER, CSRF_ATTRIBUTE, generatedToken);
    }

    @Override
    @Transactional()
    public void saveToken(CsrfToken token, HttpServletRequest request, HttpServletResponse response) {
        String userIdentifier = request.getHeader(USER_IDENTIFIER_HEADER);
        UserCsrfToken existingToken = tokenRepository.findByUser_Identifier(UUID.fromString(userIdentifier))
                                                     .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        UserCsrfToken newToken = new UserCsrfToken(existingToken.getId(), existingToken.getUser(), token.getToken());
        tokenRepository.save(newToken);
    }

    @Override
    @Transactional(readOnly = true)
    public CsrfToken loadToken(HttpServletRequest request) {
        String userIdentifier = request.getHeader(USER_IDENTIFIER_HEADER);
        return tokenRepository.findByUser_Identifier(UUID.fromString(userIdentifier))
                              .map(csrfToken ->
                                      new DefaultCsrfToken(CSRF_HEADER, CSRF_ATTRIBUTE, csrfToken.getToken()))
                              .orElse(null);
    }

    public String getCsrfHeaderName() {
        return CSRF_HEADER;
    }

    public String getCsrfAttributeName() {
        return CSRF_ATTRIBUTE;
    }

    public String getUserIdentifierHeaderName() {
        return USER_IDENTIFIER_HEADER;
    }
}
