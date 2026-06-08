package com.android.systemui.statusbar.notification.icon.ui.viewmodel;

import android.graphics.drawable.Icon;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IconGroupInfo {
    public String groupKey;
    public Icon sourceIcon;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!IconGroupInfo.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        IconGroupInfo iconGroupInfo = (IconGroupInfo) obj;
        if (Intrinsics.areEqual(this.groupKey, iconGroupInfo.groupKey)) {
            return this.sourceIcon.sameAs(iconGroupInfo.sourceIcon);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.sourceIcon.getType()) + (this.groupKey.hashCode() * 31);
        switch (this.sourceIcon.getType()) {
            case 1:
            case 5:
                return this.sourceIcon.getBitmap().hashCode() + (iHashCode * 31);
            case 2:
                int iHashCode2 = Integer.hashCode(this.sourceIcon.getResId());
                return this.sourceIcon.getResPackage().hashCode() + ((iHashCode2 + (iHashCode * 31)) * 31);
            case 3:
                int iHashCode3 = Integer.hashCode(this.sourceIcon.getDataLength());
                return Integer.hashCode(this.sourceIcon.getDataOffset()) + ((iHashCode3 + (iHashCode * 31)) * 31);
            case 4:
            case 6:
                return this.sourceIcon.getUriString().hashCode() + (iHashCode * 31);
            default:
                return iHashCode;
        }
    }

    public final String toString() {
        return "IconGroupInfo(sourceIcon=" + this.sourceIcon + ", groupKey=" + this.groupKey + ")";
    }
}
