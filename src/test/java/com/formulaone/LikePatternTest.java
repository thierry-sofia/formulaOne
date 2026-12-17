package com.formulaone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LikePatternTest {

    @Test
    void sansJokerContient() {
        assertEquals("%toto%", FormuleRepository.likePattern("toto"));
    }

    @Test
    void jokersSqlUtilisesTelsQuels() {
        assertEquals("toto%", FormuleRepository.likePattern("toto%"));
        assertEquals("%toto", FormuleRepository.likePattern("%toto"));
        assertEquals("t_to", FormuleRepository.likePattern("t_to"));
    }

    @Test
    void dollarFinDeTexte() {
        assertEquals("%toto", FormuleRepository.likePattern("toto$"));
    }

    @Test
    void accentDebutDeTexte() {
        assertEquals("toto%", FormuleRepository.likePattern("^toto"));
    }

    @Test
    void exact() {
        assertEquals("toto", FormuleRepository.likePattern("^toto$"));
    }

    @Test
    void ancresAvecJokers() {
        assertEquals("t%o", FormuleRepository.likePattern("t%o$"));
        assertEquals("t_to", FormuleRepository.likePattern("^t_to$"));
    }

    @Test
    void ancresSeules() {
        assertEquals("%", FormuleRepository.likePattern("^"));
        assertEquals("%", FormuleRepository.likePattern("$"));
        assertEquals("", FormuleRepository.likePattern("^$"));
    }

    @Test
    void crochetEtAntislashRestentLitteraux() {
        assertEquals("%a\\[b\\\\c", FormuleRepository.likePattern("a[b\\c$"));
    }
}
