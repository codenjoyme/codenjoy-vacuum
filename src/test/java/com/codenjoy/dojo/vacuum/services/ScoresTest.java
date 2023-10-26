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


import com.codenjoy.dojo.services.event.ScoresMap;
import com.codenjoy.dojo.utils.scorestest.AbstractScoresTest;
import com.codenjoy.dojo.vacuum.TestGameSettings;
import org.junit.Test;

import static com.codenjoy.dojo.vacuum.services.GameSettings.Keys.*;

public class ScoresTest extends AbstractScoresTest {

    @Override
    public GameSettings settings() {
        return new TestGameSettings()
                .integer(CLEANING_ONE_CELL_SCORE, 1)
                .integer(WASTE_OF_TIME_PENALTY, -1)
                .integer(ALL_CLEAR_SCORE, 10);
    }

    @Override
    protected Class<? extends ScoresMap> scores() {
        return Scores.class;
    }

    @Override
    protected Class<? extends Enum> eventTypes() {
        return Event.class;
    }

    @Test
    public void shouldCollectScores() {
        assertEvents("100:\n" +
                "DUST_CLEANED > +1 = 101\n" +
                "DUST_CLEANED > +1 = 102\n" +
                "DUST_CLEANED > +1 = 103\n" +
                "DUST_CLEANED > +1 = 104\n" +
                "TIME_WASTED > -1 = 103\n" +
                "TIME_WASTED > -1 = 102\n" +
                "TIME_WASTED > -1 = 101\n" +
                "ALL_CLEAR > +10 = 111\n" +
                "ALL_CLEAR > +10 = 121");
    }

    @Test
    public void shouldNotLessThanZero() {
        assertEvents("2:\n" +
                "TIME_WASTED > -1 = 1\n" +
                "TIME_WASTED > -1 = 0\n" +
                "TIME_WASTED > +0 = 0");
    }

    @Test
    public void shouldCleanScore() {
        assertEvents("100:\n" +
                "DUST_CLEANED > +1 = 101\n" +
                "(CLEAN) > -101 = 0\n" +
                "DUST_CLEANED > +1 = 1");
    }

    @Test
    public void shouldCollectScores_whenDustCleaned() {
        // given
        settings.integer(CLEANING_ONE_CELL_SCORE, 1);

        // when then
        assertEvents("100:\n" +
                "DUST_CLEANED > +1 = 101\n" +
                "DUST_CLEANED > +1 = 102");
    }

    @Test
    public void shouldCollectScores_whenTimeWasted() {
        // given
        settings.integer(WASTE_OF_TIME_PENALTY, -1);

        // when then
        assertEvents("100:\n" +
                "TIME_WASTED > -1 = 99\n" +
                "TIME_WASTED > -1 = 98");
    }

    @Test
    public void shouldCollectScores_whenAllClear() {
        // given
        settings.integer(ALL_CLEAR_SCORE, 10);

        // when then
        assertEvents("100:\n" +
                "ALL_CLEAR > +10 = 110\n" +
                "ALL_CLEAR > +10 = 120");
    }

}