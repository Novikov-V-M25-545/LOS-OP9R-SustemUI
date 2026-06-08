package com.android.systemui.statusbar.policy.domain.model;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ZenModeInfo {
    public Icon.Loaded icon;
    public String id;
    public String name;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZenModeInfo)) {
            return false;
        }
        ZenModeInfo zenModeInfo = (ZenModeInfo) obj;
        return Intrinsics.areEqual(this.id, zenModeInfo.id) && Intrinsics.areEqual(this.name, zenModeInfo.name) && Intrinsics.areEqual(this.icon, zenModeInfo.icon);
    }

    public final int hashCode() {
        return this.icon.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, this.name, 31);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.name;
        Icon.Loaded loaded = this.icon;
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("ZenModeInfo(id=", str, ", name=", str2, ", icon=");
        sbM.append(loaded);
        sbM.append(")");
        return sbM.toString();
    }
}
