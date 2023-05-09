package com.codenjoy.dojo.vacuum.services;

/*-
 * #%L
 * Codenjoy - it's a dojo-like platform from developers to developers.
 * %%
 * Copyright (C) 2012 - 2022 Codenjoy
 * %%
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as
 * published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public
 * License along with this program.  If not, see
 * <http://www.gnu.org/licenses/gpl-3.0.html>.
 * #L%
 */


import com.codenjoy.dojo.services.PlayerScores;
import com.codenjoy.dojo.services.event.Calculator;
import com.codenjoy.dojo.services.event.ScoresImpl;
import com.codenjoy.dojo.vacuum.TestGameSettings;
import org.junit.Before;
import org.junit.Test;

import static com.codenjoy.dojo.vacuum.services.GameSettings.Keys.CLEANING_ONE_CELL_SCORE;
import static com.codenjoy.dojo.vacuum.services.GameSettings.Keys.WASTE_OF_TIME_PENALTY;
import static org.junit.Assert.assertEquals;

public class ScoresTest {

    private PlayerScores scores;
    private GameSettings settings;

    public void allClear() {
        scores.event(Event.ALL_CLEAR);
    }

    public void dustCleaned() {
        scores.event(Event.DUST_CLEANED);
    }

    public void timeWasted() {
        scores.event(Event.TIME_WASTED);
    }

    @Before
    public void setup() {
        settings = new TestGameSettings();
    }

    @Test
    public void shouldCollectScores() {
        // given
        givenScores(140);

        // when
        dustCleaned();
        dustCleaned();
        dustCleaned();
        dustCleaned();

        timeWasted();
        timeWasted();
        timeWasted();

        allClear();
        allClear();

        // then
        assertEquals(140
                    + 4 * settings.integer(CLEANING_ONE_CELL_SCORE)
                    + 3 * settings.integer(WASTE_OF_TIME_PENALTY),
                scores.getScore());
    }

    private void givenScores(int score) {
        scores = new ScoresImpl<>(score, new Calculator<>(new Scores(settings)));
    }

    @Test
    public void shouldNotLessThanZero() {
        // given
        givenScores(0);

        // when
        timeWasted();

        // then
        assertEquals(0, scores.getScore());
    }

    @Test
    public void shouldCleanScore() {
        // given
        givenScores(0);
        dustCleaned();

        // when
        scores.clear();

        // then
        assertEquals(0, scores.getScore());
    }

    @Test
    public void shouldCollectScores_whenDustCleaned() {
        // given
        givenScores(140);

        // when
        dustCleaned();
        dustCleaned();

        // then
        assertEquals(140
                    + 2 * settings.integer(CLEANING_ONE_CELL_SCORE),
                scores.getScore());
    }

    @Test
    public void shouldCollectScores_whenTimeWated() {
        // given
        givenScores(140);

        // when
        timeWasted();
        timeWasted();

        // then
        assertEquals(140
                    + 2 * settings.integer(WASTE_OF_TIME_PENALTY),
                scores.getScore());
    }

    @Test
    public void shouldCollectScores_whenAllClear() {
        // given
        givenScores(140);

        // when
        allClear();
        allClear();

        // then
        assertEquals(140,
                scores.getScore());
    }
}