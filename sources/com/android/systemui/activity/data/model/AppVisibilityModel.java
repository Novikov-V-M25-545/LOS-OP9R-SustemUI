package com.android.systemui.activity.data.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AppVisibilityModel {
    public final boolean isAppCurrentlyVisible;
    public final Long lastAppVisibleTime;

    public AppVisibilityModel(boolean z, Long l) {
        this.isAppCurrentlyVisible = z;
        this.lastAppVisibleTime = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppVisibilityModel)) {
            return false;
        }
        AppVisibilityModel appVisibilityModel = (AppVisibilityModel) obj;
        return this.isAppCurrentlyVisible == appVisibilityModel.isAppCurrentlyVisible && Intrinsics.areEqual(this.lastAppVisibleTime, appVisibilityModel.lastAppVisibleTime);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isAppCurrentlyVisible) * 31;
        Long l = this.lastAppVisibleTime;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "AppVisibilityModel(isAppCurrentlyVisible=" + this.isAppCurrentlyVisible + ", lastAppVisibleTime=" + this.lastAppVisibleTime + ")";
    }
}
