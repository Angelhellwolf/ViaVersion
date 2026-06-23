/*
 * This file is part of ViaVersion - https://github.com/ViaVersion/ViaVersion
 * Copyright (C) 2016-2026 ViaVersion and contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.viaversion.viaversion.commands.defaultsubs;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.command.ViaCommandSender;
import com.viaversion.viaversion.api.command.ViaSubCommand;
import com.viaversion.viaversion.util.Config;

public class AutoTeamSubCmd implements ViaSubCommand {
    @Override
    public String name() {
        return "autoteam";
    }

    @Override
    public String description() {
        return "切换自动分队，以防止玩家碰撞。";
    }

    @Override
    public boolean execute(ViaCommandSender sender, String[] args) {
        boolean newValue = !Via.getConfig().isAutoTeam();

        final Config config = (Config) Via.getConfig();
        config.set("auto-team", newValue);
        config.save();
        sendMessage(sender, "&6现在将%s", (newValue ? "&a自动为玩家分队" : "&c不再自动为玩家分队"));
        sendMessage(sender, "&6所有玩家需要重新登录后此更改才会生效。");

        return true;
    }
}
