package com.android.systemui.log.echo;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogLevel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LogcatEchoOverride {
    public final LogLevel level;
    public final String name;
    public final EchoOverrideType type;

    public LogcatEchoOverride(EchoOverrideType echoOverrideType, String str, LogLevel logLevel) {
        this.type = echoOverrideType;
        this.name = str;
        this.level = logLevel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogcatEchoOverride)) {
            return false;
        }
        LogcatEchoOverride logcatEchoOverride = (LogcatEchoOverride) obj;
        return this.type == logcatEchoOverride.type && Intrinsics.areEqual(this.name, logcatEchoOverride.name) && this.level == logcatEchoOverride.level;
    }

    public final int hashCode() {
        return this.level.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, this.name, 31);
    }

    public final String toString() {
        return "LogcatEchoOverride(type=" + this.type + ", name=" + this.name + ", level=" + this.level + ")";
    }
}
