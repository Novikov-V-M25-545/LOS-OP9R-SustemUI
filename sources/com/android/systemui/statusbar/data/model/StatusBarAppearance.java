package com.android.systemui.statusbar.data.model;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.layout.BoundsPair;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarAppearance {
    public List appearanceRegions;
    public BoundsPair bounds;
    public StatusBarMode mode;
    public boolean navbarColorManagedByIme;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StatusBarAppearance)) {
            return false;
        }
        StatusBarAppearance statusBarAppearance = (StatusBarAppearance) obj;
        return this.mode == statusBarAppearance.mode && Intrinsics.areEqual(this.bounds, statusBarAppearance.bounds) && Intrinsics.areEqual(this.appearanceRegions, statusBarAppearance.appearanceRegions) && this.navbarColorManagedByIme == statusBarAppearance.navbarColorManagedByIme;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.navbarColorManagedByIme) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.appearanceRegions, (this.bounds.hashCode() + (this.mode.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "StatusBarAppearance(mode=" + this.mode + ", bounds=" + this.bounds + ", appearanceRegions=" + this.appearanceRegions + ", navbarColorManagedByIme=" + this.navbarColorManagedByIme + ")";
    }
}
