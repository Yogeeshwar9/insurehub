package com.insurehub.common.security;

import jakarta.servlet.FilterChain;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class InternalApiKeyFilterTest {

    @Test
    void validKeyAllowsInternalRequest() throws Exception {
        InternalApiKeyFilter filter = new InternalApiKeyFilter("secret");
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setServletPath("/internal/policies");
        request.addHeader("X-Internal-Api-Key", "secret");
        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain chain = mock(FilterChain.class);

        filter.doFilter(request, response, chain);

        verify(chain).doFilter(request, response);
    }

    @Test
    void missingOrInvalidKeyReturnsUnauthorized() throws Exception {
        InternalApiKeyFilter filter = new InternalApiKeyFilter("secret");
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setServletPath("/internal/policies");
        MockHttpServletResponse response = new MockHttpServletResponse();

        filter.doFilter(request, response, mock(FilterChain.class));

        assertEquals(401, response.getStatus());
    }

    @Test
    void nonInternalRequestDoesNotRequireKey() throws Exception {
        InternalApiKeyFilter filter = new InternalApiKeyFilter("secret");
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setServletPath("/api/v1/policies");
        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain chain = mock(FilterChain.class);

        filter.doFilter(request, response, chain);

        verify(chain).doFilter(request, response);
        assertEquals(200, response.getStatus());
    }
}
