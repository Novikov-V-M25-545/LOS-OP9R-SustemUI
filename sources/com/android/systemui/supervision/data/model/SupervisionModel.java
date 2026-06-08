package com.android.systemui.supervision.data.model;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SupervisionModel {
    public final CharSequence disclaimerText;
    public final CharSequence footerText;
    public final Drawable icon;
    public final boolean isSupervisionEnabled;
    public final CharSequence label;

    public SupervisionModel(boolean z, CharSequence charSequence, Drawable drawable, CharSequence charSequence2, CharSequence charSequence3) {
        this.isSupervisionEnabled = z;
        this.label = charSequence;
        this.icon = drawable;
        this.footerText = charSequence2;
        this.disclaimerText = charSequence3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupervisionModel)) {
            return false;
        }
        SupervisionModel supervisionModel = (SupervisionModel) obj;
        return this.isSupervisionEnabled == supervisionModel.isSupervisionEnabled && Intrinsics.areEqual(this.label, supervisionModel.label) && Intrinsics.areEqual(this.icon, supervisionModel.icon) && Intrinsics.areEqual(this.footerText, supervisionModel.footerText) && Intrinsics.areEqual(this.disclaimerText, supervisionModel.disclaimerText);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isSupervisionEnabled) * 31;
        CharSequence charSequence = this.label;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        Drawable drawable = this.icon;
        int iHashCode3 = (iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        CharSequence charSequence2 = this.footerText;
        int iHashCode4 = (iHashCode3 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        CharSequence charSequence3 = this.disclaimerText;
        return iHashCode4 + (charSequence3 != null ? charSequence3.hashCode() : 0);
    }

    public final String toString() {
        CharSequence charSequence = this.label;
        return "SupervisionModel(isSupervisionEnabled=" + this.isSupervisionEnabled + ", label=" + ((Object) charSequence) + ", icon=" + this.icon + ", footerText=" + ((Object) this.footerText) + ", disclaimerText=" + ((Object) this.disclaimerText) + ")";
    }
}
