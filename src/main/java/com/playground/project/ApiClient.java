package com.playground.project;

import org.springframework.web.client.RestTemplate;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpHeaders;
import java.io.IOException;
import org.springframework.http.client.ClientHttpResponse;

public class ApiClient {
	private RestTemplate restTemplate;
	private String accessToken;
  
	public ApiClient(String accessToken) {
		this.accessToken = accessToken;
		this.restTemplate = new RestTemplate();
		this.restTemplate.getInterceptors().add(new ClientHttpRequestInterceptor() {
			@Override
			public ClientHttpResponse intercept(HttpRequest request, byte[] body, ClientHttpRequestExecution execution) throws IOException {
				request.getHeaders().add(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken);
				return execution.execute(request, body);
			}
		});
	}
  
	// Other methods...
  }
