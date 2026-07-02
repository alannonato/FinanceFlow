package com.financeflow.clearing.application.service;

import com.financeflow.clearing.domain.repository.ContaDomainRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

public class ClearingEngine {
    private static final Logger log = LoggerFactory.getLogger(ClearingEngine.class);
    private final LinkedBlockingQueue<Object> queue = new LinkedBlockingQueue<>(50000);
    private final ExecutorService executor = Executors.newSingleThreadExecutor(r -> new Thread(r,"ClearingWorker-Thread"));
    private final ContaDomainRepository accountRepository;

    public ClearingEngine(ContaDomainRepository accountRepository) {
        this.accountRepository = accountRepository;
    }
}
