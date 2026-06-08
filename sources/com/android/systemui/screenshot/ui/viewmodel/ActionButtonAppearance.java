package com.android.systemui.screenshot.ui.viewmodel;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActionButtonAppearance {
    public final CharSequence description;
    public final Drawable icon;
    public final CharSequence label;
    public final boolean tint;

    public ActionButtonAppearance(Drawable drawable, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this(drawable, charSequence, charSequence2, z, 16);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionButtonAppearance)) {
            return false;
        }
        ActionButtonAppearance actionButtonAppearance = (ActionButtonAppearance) obj;
        return Intrinsics.areEqual(this.icon, actionButtonAppearance.icon) && Intrinsics.areEqual(this.label, actionButtonAppearance.label) && Intrinsics.areEqual(this.description, actionButtonAppearance.description) && this.tint == actionButtonAppearance.tint;
    }

    public final int hashCode() {
        Drawable drawable = this.icon;
        int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
        CharSequence charSequence = this.label;
        return TransitionData$$ExternalSyntheticOutline0.m((this.description.hashCode() + ((iHashCode + (charSequence != null ? charSequence.hashCode() : 0)) * 31)) * 31, 31, this.tint);
    }

    public final String toString() {
        return "ActionButtonAppearance(icon=" + this.icon + ", label=" + ((Object) this.label) + ", description=" + ((Object) this.description) + ", tint=" + this.tint + ", customBackground=null)";
    }

    public ActionButtonAppearance(Drawable drawable, CharSequence charSequence, CharSequence charSequence2, boolean z, int i) {
        z = (i & 8) != 0 ? true : z;
        this.icon = drawable;
        this.label = charSequence;
        this.description = charSequence2;
        this.tint = z;
    }
}
