package com.android.systemui.statusbar.notification.row.ui.viewmodel;

import android.graphics.drawable.Drawable;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FacePile extends ConversationAvatar {
    public int bottomBackgroundColor;
    public Drawable bottomIconDrawable;
    public Drawable topIconDrawable;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FacePile)) {
            return false;
        }
        FacePile facePile = (FacePile) obj;
        return Intrinsics.areEqual(this.topIconDrawable, facePile.topIconDrawable) && Intrinsics.areEqual(this.bottomIconDrawable, facePile.bottomIconDrawable) && this.bottomBackgroundColor == facePile.bottomBackgroundColor;
    }

    public final int hashCode() {
        Drawable drawable = this.topIconDrawable;
        int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
        Drawable drawable2 = this.bottomIconDrawable;
        return Integer.hashCode(this.bottomBackgroundColor) + ((iHashCode + (drawable2 != null ? drawable2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        Drawable drawable = this.topIconDrawable;
        Drawable drawable2 = this.bottomIconDrawable;
        int i = this.bottomBackgroundColor;
        StringBuilder sb = new StringBuilder("FacePile(topIconDrawable=");
        sb.append(drawable);
        sb.append(", bottomIconDrawable=");
        sb.append(drawable2);
        sb.append(", bottomBackgroundColor=");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, i, ")");
    }
}
