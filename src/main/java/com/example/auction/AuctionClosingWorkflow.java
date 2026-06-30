package com.example.auction;

import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface AuctionClosingWorkflow {

    @WorkflowMethod
    String closeAuction(String auctionId);
}
