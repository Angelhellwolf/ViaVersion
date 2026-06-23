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
package com.viaversion.viaversion.unsupported;

import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.platform.UnsupportedSoftware;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.checkerframework.checker.nullness.qual.Nullable;

public final class UnsupportedServerSoftware implements UnsupportedSoftware {

    private final String name;
    private final List<String> classNames;
    private final List<UnsupportedMethods> methods;
    private final String reason;

    public UnsupportedServerSoftware(String name, List<String> classNames, List<UnsupportedMethods> methods, String reason) {
        Preconditions.checkNotNull(name);
        Preconditions.checkNotNull(reason);
        Preconditions.checkArgument(!classNames.isEmpty() || !methods.isEmpty());
        this.name = name;
        this.classNames = Collections.unmodifiableList(classNames);
        this.methods = Collections.unmodifiableList(methods);
        this.reason = reason;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getReason() {
        return reason;
    }

    @Override
    public final @Nullable String match() {
        for (String className : classNames) {
            try {
                Class.forName(className);
                return name;
            } catch (ClassNotFoundException ignored) {
            }
        }
        for (UnsupportedMethods method : methods) {
            if (method.findMatch()) {
                return name;
            }
        }
        return null;
    }

    public static final class Builder {

        private final List<String> classNames = new ArrayList<>();
        private final List<UnsupportedMethods> methods = new ArrayList<>();
        private String name;
        private String reason;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        public Builder addMethod(String className, String methodName) {
            methods.add(new UnsupportedMethods(className, Collections.singleton(methodName)));
            return this;
        }

        public Builder addMethods(String className, String... methodNames) {
            methods.add(new UnsupportedMethods(className, new HashSet<>(Arrays.asList(methodNames))));
            return this;
        }

        public Builder addClassName(String className) {
            classNames.add(className);
            return this;
        }

        public UnsupportedSoftware build() {
            return new UnsupportedServerSoftware(name, classNames, methods, reason);
        }
    }

    public static final class Reason {

        public static final String DANGEROUS_SERVER_SOFTWARE = "你正在使用可能破坏 ViaVersion 的服务器软件，并且它还可能严重损害整个服务器的完整性。";
        public static final String BREAKING_PROXY_SOFTWARE = "你正在使用会故意破坏 ViaVersion 的代理软件。请改用其他代理软件，或将 ViaVersion 移动到每个后端服务器，而不是安装在代理端。";
    }
}
