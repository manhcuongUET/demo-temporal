package com.example.auction;

import io.temporal.client.WorkflowClient;
import io.temporal.serviceclient.WorkflowServiceStubs;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;

public class WorkerApp {

    public static final String TASK_QUEUE = "auction-task-queue";

    public static void main(String[] args) {
        WorkflowServiceStubs service = WorkflowServiceStubs.newLocalServiceStubs();
        WorkflowClient client = WorkflowClient.newInstance(service);
        WorkerFactory factory = WorkerFactory.newInstance(client);

        Worker worker = factory.newWorker(TASK_QUEUE);
        worker.registerWorkflowImplementationTypes(AuctionClosingWorkflowImpl.class);
        worker.registerActivitiesImplementations(new AuctionActivitiesImpl());

        factory.start();

        System.out.println("Temporal worker started. TaskQueue = " + TASK_QUEUE);
    }
}
