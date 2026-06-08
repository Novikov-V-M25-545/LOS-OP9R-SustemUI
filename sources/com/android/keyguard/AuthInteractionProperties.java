package com.android.keyguard;

import android.os.VibrationAttributes;
import com.google.android.msdl.domain.InteractionProperties;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthInteractionProperties implements InteractionProperties {
    public final VibrationAttributes vibrationAttributes = VibrationAttributes.createForUsage(50);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AuthInteractionProperties) && Intrinsics.areEqual(this.vibrationAttributes, ((AuthInteractionProperties) obj).vibrationAttributes);
    }

    @Override // com.google.android.msdl.domain.InteractionProperties
    public final VibrationAttributes getVibrationAttributes() {
        return this.vibrationAttributes;
    }

    public final int hashCode() {
        return this.vibrationAttributes.hashCode();
    }

    public final String toString() {
        return "AuthInteractionProperties(vibrationAttributes=" + this.vibrationAttributes + ")";
    }
}
