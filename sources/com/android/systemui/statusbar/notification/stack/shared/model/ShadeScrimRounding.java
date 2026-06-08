package com.android.systemui.statusbar.notification.stack.shared.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeScrimRounding {
    public final boolean isBottomRounded;
    public final boolean isTopRounded;

    public ShadeScrimRounding(boolean z, boolean z2) {
        this.isTopRounded = z;
        this.isBottomRounded = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShadeScrimRounding)) {
            return false;
        }
        ShadeScrimRounding shadeScrimRounding = (ShadeScrimRounding) obj;
        return this.isTopRounded == shadeScrimRounding.isTopRounded && this.isBottomRounded == shadeScrimRounding.isBottomRounded;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isBottomRounded) + (Boolean.hashCode(this.isTopRounded) * 31);
    }

    public final String toString() {
        return "ShadeScrimRounding(isTopRounded=" + this.isTopRounded + ", isBottomRounded=" + this.isBottomRounded + ")";
    }
}
