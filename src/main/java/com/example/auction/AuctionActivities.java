package com.example.auction;

import io.temporal.activity.ActivityInterface;

@ActivityInterface
public interface AuctionActivities {

    void validateAuction(String auctionId);

    String findWinner(String auctionId);

    void chargeWinner(String auctionId, String winnerId);

    void refundLosers(String auctionId);

    void notifyUsers(String auctionId, String winnerId);
}
