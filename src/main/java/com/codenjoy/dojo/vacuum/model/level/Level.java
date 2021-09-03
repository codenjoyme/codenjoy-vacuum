package com.codenjoy.dojo.vacuum.model.level;

/*-
 * #%L
 * Codenjoy - it's a dojo-like platform from developers to developers.
 * %%
 * Copyright (C) 2018 - 2021 Codenjoy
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

import com.codenjoy.dojo.services.field.AbstractLevel;
import com.codenjoy.dojo.vacuum.model.items.*;

import java.util.List;

import static com.codenjoy.dojo.games.vacuum.Element.*;

public class Level extends AbstractLevel {

    public Level(String map) {
        super(map);
    }

    public List<Roundabout> roundabouts() {
        return find(Roundabout::new,
                ROUNDABOUT_LEFT_UP,
                ROUNDABOUT_UP_RIGHT,
                ROUNDABOUT_RIGHT_DOWN,
                ROUNDABOUT_DOWN_LEFT);
    }

    public List<EntryLimiter> limiters() {
        return find(EntryLimiter::new,
                LIMITER_LEFT,
                LIMITER_UP,
                LIMITER_RIGHT,
                LIMITER_DOWN,
                LIMITER_HORIZONTAL,
                LIMITER_VERTICAL);
    }

    public List<DirectionSwitcher> switchers() {
        return find(DirectionSwitcher::new,
                SWITCH_LEFT,
                SWITCH_UP,
                SWITCH_RIGHT,
                SWITCH_DOWN);
    }

    public List<Dust> dust() {
        return find(Dust::new,
                DUST);
    }

    public List<Barrier> barriers() {
        return find(Barrier::new,
                BARRIER);
    }

    public Start start() {
        return find(Start::new,
                START).get(0);
    }
}