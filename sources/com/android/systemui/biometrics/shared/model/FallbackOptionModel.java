package com.android.systemui.biometrics.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FallbackOptionModel {
    public IconType iconType;
    public CharSequence text;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FallbackOptionModel)) {
            return false;
        }
        FallbackOptionModel fallbackOptionModel = (FallbackOptionModel) obj;
        return Intrinsics.areEqual(this.text, fallbackOptionModel.text) && this.iconType == fallbackOptionModel.iconType;
    }

    public final int hashCode() {
        return this.iconType.hashCode() + (this.text.hashCode() * 31);
    }

    public final String toString() {
        CharSequence charSequence = this.text;
        return "FallbackOptionModel(text=" + ((Object) charSequence) + ", iconType=" + this.iconType + ")";
    }
}
