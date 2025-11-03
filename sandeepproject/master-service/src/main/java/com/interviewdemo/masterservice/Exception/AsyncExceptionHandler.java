package com.interviewdemo.masterservice.Exception;

import java.lang.reflect.Method;

import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler;

public class AsyncExceptionHandler implements AsyncUncaughtExceptionHandler {

	@Override
	public void handleUncaughtException(Throwable ex, Method method, Object... params) {
		// TODO Auto-generated method stub
		System.out.printf("Unexpected asynchronous exception at : " + method.getDeclaringClass().getName() + "." + method.getName(), ex);
	}
	}
