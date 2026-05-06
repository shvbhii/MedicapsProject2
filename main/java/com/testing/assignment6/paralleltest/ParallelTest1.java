package com.testing.assignment6.paralleltest;

import org.testng.annotations.Test;

public class ParallelTest1 {

    @Test
    public void testMethod1() {

        long threadId = Thread.currentThread().getId();

        System.out.println("ParallelTest1 running on Thread ID: " + threadId);

    }
}