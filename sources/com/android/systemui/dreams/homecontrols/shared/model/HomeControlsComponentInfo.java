package com.android.systemui.dreams.homecontrols.shared.model;

import android.content.ComponentName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HomeControlsComponentInfo {
    public final boolean allowTrivialControlsOnLockscreen;
    public final ComponentName componentName;

    public HomeControlsComponentInfo(ComponentName componentName, boolean z) {
        this.componentName = componentName;
        this.allowTrivialControlsOnLockscreen = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeControlsComponentInfo)) {
            return false;
        }
        HomeControlsComponentInfo homeControlsComponentInfo = (HomeControlsComponentInfo) obj;
        return Intrinsics.areEqual(this.componentName, homeControlsComponentInfo.componentName) && this.allowTrivialControlsOnLockscreen == homeControlsComponentInfo.allowTrivialControlsOnLockscreen;
    }

    public final int hashCode() {
        ComponentName componentName = this.componentName;
        return Boolean.hashCode(this.allowTrivialControlsOnLockscreen) + ((componentName == null ? 0 : componentName.hashCode()) * 31);
    }

    public final String toString() {
        return "HomeControlsComponentInfo(componentName=" + this.componentName + ", allowTrivialControlsOnLockscreen=" + this.allowTrivialControlsOnLockscreen + ")";
    }
}
