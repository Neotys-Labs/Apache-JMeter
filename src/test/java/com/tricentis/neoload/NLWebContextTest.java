package com.tricentis.neoload;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class NLWebContextTest {

	private static final String LONG_TOKEN = "abcd1234efgh5678ijkl";
	private static final String SHORT_TOKEN = "short";
	private static final String PROXY_PASSWORD = "proxy-secret-password";

	@Test
	void toString_whenLongToken_shouldNotContainFullToken() {
		// Given
		final NLWebContext context = contextBuilder(LONG_TOKEN).build();

		// When
		final String text = context.toString();

		// Then
		assertThat(text).doesNotContain(LONG_TOKEN).contains("API Token=abcd***");
	}

	@Test
	void toString_whenShortToken_shouldNotRevealAnyCharacter() {
		// Given
		final NLWebContext context = contextBuilder(SHORT_TOKEN).build();

		// When
		final String text = context.toString();

		// Then
		assertThat(text).doesNotContain(SHORT_TOKEN).contains("API Token=***");
	}

	@Test
	void toString_whenProxyPassword_shouldNotContainPassword() {
		// Given
		final NLWebContext context = contextBuilder(LONG_TOKEN)
				.proxyInfo(ImmutableNLWebProxyInfo.builder().host("proxyHost").port(8080).login("proxyLogin").password(PROXY_PASSWORD).build())
				.build();

		// When
		final String text = context.toString();

		// Then
		assertThat(text).doesNotContain(PROXY_PASSWORD).doesNotContain(LONG_TOKEN).contains("Proxy Login=proxyLogin");
	}

	private static ImmutableNLWebContext.Builder contextBuilder(final String token) {
		return ImmutableNLWebContext.builder()
				.apiUrl("https://api-url.com")
				.apiToken(token)
				.workspaceId("workspaceId")
				.testId("testId")
				.benchId("benchId")
				.startedByNlw(false);
	}
}
