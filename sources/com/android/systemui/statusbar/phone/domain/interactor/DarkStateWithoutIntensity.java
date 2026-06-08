package com.android.systemui.statusbar.phone.domain.interactor;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DarkStateWithoutIntensity {
    public Collection darkIconAreas;
    public boolean isDarkTheme;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DarkStateWithoutIntensity)) {
            return false;
        }
        DarkStateWithoutIntensity darkStateWithoutIntensity = (DarkStateWithoutIntensity) obj;
        return Intrinsics.areEqual(this.darkIconAreas, darkStateWithoutIntensity.darkIconAreas) && this.isDarkTheme == darkStateWithoutIntensity.isDarkTheme;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isDarkTheme) + (this.darkIconAreas.hashCode() * 31);
    }

    public final String toString() {
        return "DarkStateWithoutIntensity(darkIconAreas=" + this.darkIconAreas + ", isDarkTheme=" + this.isDarkTheme + ")";
    }
}
