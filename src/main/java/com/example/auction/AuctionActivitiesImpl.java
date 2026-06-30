package com.example.auction;

public class AuctionActivitiesImpl implements AuctionActivities {

    @Override
    public void validateAuction(String auctionId) {
        System.out.println("Validate auction: " + auctionId);
    }

    @Override
    public String findWinner(String auctionId) {
        System.out.println("Find winner for auction: " + auctionId);
        return "user-001";
    }

    @Override
    public void chargeWinner(String auctionId, String winnerId) {
        System.out.println("Charge winner: " + winnerId + " for auction: " + auctionId);

        throw new RuntimeException("Payment gateway timeout");
    }

    @Override
    public void refundLosers(String auctionId) {
        System.out.println("Refund losers for auction: " + auctionId);
    }

    @Override
    public void notifyUsers(String auctionId, String winnerId) {
        System.out.println("Notify users for auction: " + auctionId + ", winner: " + winnerId);
    }
}
