package es.iam.fwtut.wbo.oauth.impl;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.fail;

import java.security.NoSuchAlgorithmException;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;

import es.iam.fwtut.wbo.oauth.TestCacheI;


@RunWith(MockitoJUnitRunner.class)
public class TestCacheImplTest {
    TestCacheI testCacheImpl = new TestCacheImpl();

    @Test
	public void saludosTest() {
		try {
			assertNotNull(testCacheImpl.testCache(1));
		} catch (NoSuchAlgorithmException e) {
			fail();
		}
	}
}
