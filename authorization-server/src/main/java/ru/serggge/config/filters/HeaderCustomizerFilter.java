package ru.serggge.config.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import ru.serggge.repositories.CsrfTokenRepositoryImpl;
import ru.serggge.entity.User;
import ru.serggge.repositories.UserRepository;
import java.io.IOException;
import java.util.Objects;

@Component
@Profile("dev")
@RequiredArgsConstructor
public class HeaderCustomizerFilter extends OncePerRequestFilter {

    private final CsrfTokenRepositoryImpl tokenRepository;
    private final UserRepository userRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        setCsrfHeader(request, response);
        setUserIdentifierHeader(response);
        filterChain.doFilter(request, response);
    }

    private void setCsrfHeader(HttpServletRequest request, HttpServletResponse response) {
        CsrfToken csrfToken = (CsrfToken) request.getAttribute(tokenRepository.getCsrfAttributeName());
        response.setHeader(tokenRepository.getCsrfHeaderName(), csrfToken.getToken());
    }

    private void setUserIdentifierHeader(HttpServletResponse response) {
        String authorizedUserName = SecurityContextHolder.getContext()
                                           .getAuthentication()
                                           .getName();
        User authorizedUser = userRepository.findByUsername(authorizedUserName).get();
        response.setHeader(tokenRepository.getUserIdentifierHeaderName(), authorizedUser.getIdentifier().toString());
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return Objects.isNull(authentication)
                || !authentication.getClass().isAssignableFrom(UsernamePasswordAuthenticationToken.class);
    }
}
