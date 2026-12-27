package com.example.ct_001;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class PronunciationSimilarityTest {
    @Test
    public void sameWordIsOneHundred() {
        assertEquals(100, PronunciationSimilarity.percent("사과", "사과"));
    }

    @Test
    public void oneWrongSyllableOutOfTwoIsFifty() {
        assertEquals(50, PronunciationSimilarity.percent("사과", "사자"));
    }

    @Test
    public void completelyDifferentWordIsZero() {
        assertEquals(0, PronunciationSimilarity.percent("사과", "포도"));
    }

    @Test
    public void extraSyllableLowersTheScore() {
        assertEquals(66, PronunciationSimilarity.percent("사과", "사과요"));
    }

    @Test
    public void missingSyllableCostsTheSameAsAnExtraOne() {
        assertEquals(66, PronunciationSimilarity.percent("바나나", "바나"));
    }

    @Test
    public void nothingRecognizedIsZero() {
        assertEquals(0, PronunciationSimilarity.percent("사과", ""));
    }

    @Test
    public void twoEmptyTextsAreOneHundred() {
        assertEquals(100, PronunciationSimilarity.percent("", ""));
    }

    @Test
    public void aSpaceCountsAsOneExtraCharacter() {
        assertEquals(83, PronunciationSimilarity.percent("안녕하세요", "안녕 하세요"));
    }
}
