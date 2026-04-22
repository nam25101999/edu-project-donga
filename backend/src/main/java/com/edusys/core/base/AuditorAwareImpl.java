package com.edusys.core.base;

import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class AuditorAwareImpl implements AuditorAware<UUID> {

    @Override
    public Optional<UUID> getCurrentAuditor() {
        // This will be linked to JWT implementation later
        // For now, return a placeholder or null
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() || authentication.getPrincipal().equals("anonymousUser")) {
            return Optional.empty();
        }
        
        // Assuming your Principal stores the UUID
        // This cast depends on your UserDetails implementation
        // For start, we return empty so JPA sets it to null or we can return a default system ID
        return Optional.empty(); 
    }
}
