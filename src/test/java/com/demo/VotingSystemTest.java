package com.demo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VotingSystemTest {
    private VotingSystem vs;

    @BeforeEach
    void setUp() { vs = new VotingSystem(); }

    @Test
    void testValidVote() {
        assertTrue(vs.castVote("V001", "Alice"));
    }

    @Test
    void testDuplicateVotePrevented() {
        vs.castVote("V001", "Alice");
        assertFalse(vs.castVote("V001", "Bob"));
    }

    @Test
    void testVoteCountCorrect() {
        vs.castVote("V001", "Alice");
        vs.castVote("V002", "Alice");
        assertEquals(2, vs.getVoteCount("Alice"));
    }

    @Test
    void testDuplicateDoesNotIncreaseCount() {
        vs.castVote("V001", "Alice");
        vs.castVote("V001", "Alice");
        assertEquals(1, vs.getVoteCount("Alice"));
    }

    @Test
    void testHasVoted() {
        vs.castVote("V001", "Alice");
        assertTrue(vs.hasVoted("V001"));
        assertFalse(vs.hasVoted("V999"));
    }

    @Test
    void testMultipleCandidates() {
        vs.castVote("V001", "Alice");
        vs.castVote("V002", "Bob");
        vs.castVote("V003", "Alice");
        assertEquals(2, vs.getVoteCount("Alice"));
        assertEquals(1, vs.getVoteCount("Bob"));
    }
}