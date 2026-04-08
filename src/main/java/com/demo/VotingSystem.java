package com.demo;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Set;
import java.util.Map;

public class VotingSystem {
    private Set<String> votedVoters = new HashSet<>();
    private Map<String, Integer> votes = new HashMap<>();

    public boolean castVote(String voterId, String candidate) {
        if (votedVoters.contains(voterId)) return false;
        votedVoters.add(voterId);
        votes.merge(candidate, 1, Integer::sum);
        return true;
    }

    public int getVoteCount(String candidate) {
        return votes.getOrDefault(candidate, 0);
    }

    public boolean hasVoted(String voterId) {
        return votedVoters.contains(voterId);
    }

    public static void main(String[] args) {
        VotingSystem vs = new VotingSystem();
        System.out.println("===== Simple Voting System =====");
        System.out.println("V001 votes Alice: " + vs.castVote("V001", "Alice"));
        System.out.println("V002 votes Alice: " + vs.castVote("V002", "Alice"));
        System.out.println("V001 duplicate:   " + vs.castVote("V001", "Bob"));
        System.out.println("V003 votes Bob:   " + vs.castVote("V003", "Bob"));
        System.out.println("Alice total: " + vs.getVoteCount("Alice"));
        System.out.println("Bob total:   " + vs.getVoteCount("Bob"));
        System.out.println("================================");
        
        try {
            Thread.sleep(Long.MAX_VALUE); // Keeps the pod running infinitely for Viva evaluation
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}