/*
 * Copyright (C) 2026 The MegaMek Team. All Rights Reserved.
 *
 * This file is part of MegaMekLab.
 *
 * MegaMekLab is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License (GPL),
 * version 3 or (at your option) any later version,
 * as published by the Free Software Foundation.
 *
 * MegaMekLab is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * A copy of the GPL should have been included with this project;
 * if not, see <https://www.gnu.org/licenses/>.
 */
package megameklab.printing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import megamek.common.battleArmor.BattleArmor;
import megamek.common.options.IOption;
import megamek.common.options.OptionsConstants;
import megameklab.testing.util.InitializeTypes;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(InitializeTypes.class)
class SVGMassPrinterTest {

    @Test
    void exportsOnlyApplicableQuirksWithoutChangingAssignments() {
        BattleArmor armor = new BattleArmor();
        IOption distracting = armor.getQuirks().getOption(OptionsConstants.QUIRK_POS_DISTRACTING);
        IOption fastReload = armor.getQuirks().getOption(OptionsConstants.QUIRK_POS_FAST_RELOAD);
        distracting.setValue(true);
        fastReload.setValue(true);

        assertEquals(List.of(fastReload.getDisplayableNameWithValue()), SVGMassPrinter.UnitData.getQuirks(armor));
        assertTrue(distracting.booleanValue());
    }
}
