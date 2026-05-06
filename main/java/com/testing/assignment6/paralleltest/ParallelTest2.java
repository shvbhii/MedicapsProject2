package com.testing.assignment6.paralleltest;

import org.testng.annotations.Test;

public class ParallelTest2 {

    @Test
    public void testMethod2() {

        long threadId = Thread.currentThread().getId();

        System.out.println("ParallelTest2 running on Thread ID: " + threadId);

    }
}