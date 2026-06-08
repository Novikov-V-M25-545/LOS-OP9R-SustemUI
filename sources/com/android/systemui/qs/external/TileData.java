package com.android.systemui.qs.external;

import android.graphics.drawable.Icon;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileData {
    public CharSequence appName;
    public int callingUid;
    public Icon icon;
    public CharSequence label;
    public String packageName;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TileData)) {
            return false;
        }
        TileData tileData = (TileData) obj;
        return this.callingUid == tileData.callingUid && Intrinsics.areEqual(this.appName, tileData.appName) && Intrinsics.areEqual(this.label, tileData.label) && Intrinsics.areEqual(this.icon, tileData.icon) && Intrinsics.areEqual(this.packageName, tileData.packageName);
    }

    public final int hashCode() {
        int iHashCode = (this.label.hashCode() + ((this.appName.hashCode() + (Integer.hashCode(this.callingUid) * 31)) * 31)) * 31;
        Icon icon = this.icon;
        return this.packageName.hashCode() + ((iHashCode + (icon == null ? 0 : icon.hashCode())) * 31);
    }

    public final String toString() {
        int i = this.callingUid;
        CharSequence charSequence = this.appName;
        CharSequence charSequence2 = this.label;
        Icon icon = this.icon;
        String str = this.packageName;
        StringBuilder sb = new StringBuilder("TileData(callingUid=");
        sb.append(i);
        sb.append(", appName=");
        sb.append((Object) charSequence);
        sb.append(", label=");
        sb.append((Object) charSequence2);
        sb.append(", icon=");
        sb.append(icon);
        sb.append(", packageName=");
        return MediaType$$ExternalSyntheticOutline0.m(sb, str, ")");
    }
}
