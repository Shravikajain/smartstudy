package com.smartstudy.backend;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.cors.CorsConfigurationSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@ActiveProfiles("test")
class BackendApplicationTests {

	@Autowired
	private CorsConfigurationSource corsConfigurationSource;

	@Test
	void contextLoads() {
	}

	@Test
	void corsAllowsConfiguredFrontendOrigin() throws Exception {
		MockHttpServletRequest request = new MockHttpServletRequest("OPTIONS", "/api/auth/login");
		assertEquals("http://localhost:3000",
				corsConfigurationSource.getCorsConfiguration(request).checkOrigin("http://localhost:3000"));
	}

}
