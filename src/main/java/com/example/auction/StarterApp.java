package com.example.auction;

import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.serviceclient.WorkflowServiceStubs;

public class StarterApp {

    public static void main(String[] args) {
        WorkflowServiceStubs service = WorkflowServiceStubs.newLocalServiceStubs();
        WorkflowClient client = WorkflowClient.newInstance(service);

        AuctionClosingWorkflow workflow =
                client.newWorkflowStub(
                        AuctionClosingWorkflow.class,
                        WorkflowOptions.newBuilder()
                                .setTaskQueue(WorkerApp.TASK_QUEUE)
                                .setWorkflowId("auction-closing-001")
                                .build());

        String result = workflow.closeAuction("auction-001");

        System.out.println("Workflow result: " + result);
    }
}
