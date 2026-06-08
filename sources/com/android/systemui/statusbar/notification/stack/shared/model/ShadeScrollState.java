package com.android.systemui.statusbar.notification.stack.shared.model;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeScrollState {
    public final boolean isScrolledToTop = true;
    public final int scrollPosition = 0;
    public final int maxScrollPosition = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShadeScrollState)) {
            return false;
        }
        ShadeScrollState shadeScrollState = (ShadeScrollState) obj;
        return this.isScrolledToTop == shadeScrollState.isScrolledToTop && this.scrollPosition == shadeScrollState.scrollPosition && this.maxScrollPosition == shadeScrollState.maxScrollPosition;
    }

    public final int hashCode() {
        return Integer.hashCode(this.maxScrollPosition) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.scrollPosition, Boolean.hashCode(this.isScrolledToTop) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShadeScrollState(isScrolledToTop=");
        sb.append(this.isScrolledToTop);
        sb.append(", scrollPosition=");
        sb.append(this.scrollPosition);
        sb.append(", maxScrollPosition=");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, this.maxScrollPosition, ")");
    }
}
