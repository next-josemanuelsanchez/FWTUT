package es.iam.fwtut.rsp.health;

import static org.junit.Assert.assertNotNull;

import org.eclipse.microprofile.health.HealthCheckResponse;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.junit.MockitoJUnitRunner;



@RunWith(MockitoJUnitRunner.class)
public class HealthTest {


	@InjectMocks
	private MemoryHealthCheck memoryHealthCheck;
	
	@InjectMocks
	private DiskSpaceHealthCheck diskSpaceHealthCheck;
	
	@InjectMocks
	private ApplicationChecks applicationChecks;
	
	
	@Test
	public void memoryHealthTest()  {
		HealthCheckResponse health = memoryHealthCheck.call();
		assertNotNull(health);
	}
	
	@Test
	public void diskSpaceHealthTest() {
		HealthCheckResponse health = diskSpaceHealthCheck.call();
		assertNotNull(health);
	}
	
	@Test
	public void diskSpaceHealthNoSpaceTest()  {
		HealthCheckResponse health = diskSpaceHealthCheck.call();
		assertNotNull(health);
	}
	
	@Test
	public void applicationHealthTest() {
		HealthCheckResponse health = applicationChecks.call();
		assertNotNull(health);
	}

}
