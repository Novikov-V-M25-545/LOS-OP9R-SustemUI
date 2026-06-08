package com.android.systemui.shared.plugins;

import android.os.Build;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BuildInfo {
    public static final BuildInfo CURRENT;
    public boolean isEng;
    public BuildVariant variant;

    static {
        BuildVariant.Companion.getClass();
        BuildVariant buildVariant = BuildVariant.CURRENT;
        boolean z = Build.IS_DEBUGGABLE;
        BuildInfo buildInfo = new BuildInfo();
        buildInfo.variant = buildVariant;
        buildInfo.isEng = buildVariant == BuildVariant.Eng;
        VarHandle.storeStoreFence();
        CURRENT = buildInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BuildInfo) || this.variant != ((BuildInfo) obj).variant) {
            return false;
        }
        boolean z = Build.IS_DEBUGGABLE;
        return true;
    }

    public final int hashCode() {
        return Boolean.hashCode(Build.IS_DEBUGGABLE) + (this.variant.hashCode() * 31);
    }

    public final String toString() {
        return "BuildInfo(variant=" + this.variant + ", isDebuggable=" + Build.IS_DEBUGGABLE + ")";
    }
}
