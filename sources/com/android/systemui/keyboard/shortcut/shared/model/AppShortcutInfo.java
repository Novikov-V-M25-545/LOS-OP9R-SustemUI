package com.android.systemui.keyboard.shortcut.shared.model;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AppShortcutInfo {
    public String className;
    public String label;
    public String packageName;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppShortcutInfo)) {
            return false;
        }
        AppShortcutInfo appShortcutInfo = (AppShortcutInfo) obj;
        return Intrinsics.areEqual(this.label, appShortcutInfo.label) && Intrinsics.areEqual(this.packageName, appShortcutInfo.packageName) && Intrinsics.areEqual(this.className, appShortcutInfo.className);
    }

    public final int hashCode() {
        return this.className.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.label.hashCode() * 31, this.packageName, 31);
    }

    public final String toString() {
        String str = this.label;
        String str2 = this.packageName;
        return MediaType$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("AppShortcutInfo(label=", str, ", packageName=", str2, ", className="), this.className, ")");
    }
}
