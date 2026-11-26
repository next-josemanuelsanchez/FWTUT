package es.iam.fwtut.wbc.oauth.impl;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Random;

import javax.cache.annotation.CacheKey;
import javax.cache.annotation.CacheResult;
import javax.enterprise.context.ApplicationScoped;

import es.iam.fwtut.wbc.oauth.TestCacheI;


@ApplicationScoped
public class TestCacheImpl implements TestCacheI {
	@Override
	@CacheResult(cacheName = "TEST")
	public Integer testCache(@CacheKey Integer entrada) throws NoSuchAlgorithmException {
		Random rnd = SecureRandom.getInstanceStrong();
		return rnd.nextInt();
	}

}
