package com.example.auction;

import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.workflow.Workflow;

import java.time.Duration;

public class AuctionClosingWorkflowImpl implements AuctionClosingWorkflow {

    private final AuctionActivities activities =
            Workflow.newActivityStub(
                    AuctionActivities.class,
                    ActivityOptions.newBuilder()
                            .setStartToCloseTimeout(Duration.ofSeconds(10))
                            .setRetryOptions(
                                    RetryOptions.newBuilder()
                                            .setMaximumAttempts(3)
                                            .build())
                            .build());

    @Override
    public String closeAuction(String auctionId) {
        activities.validateAuction(auctionId);

        String winnerId = activities.findWinner(auctionId);

        activities.chargeWinner(auctionId, winnerId);

        activities.refundLosers(auctionId);
        activities.notifyUsers(auctionId, winnerId);

        return "Auction closed. Winner = " + winnerId;
    }
}
