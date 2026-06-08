package com.android.systemui.accessibility.keygesture.shared.model;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyGestureConfirmInfo {
    public CharSequence contentText;
    public int displayId;
    public int keyGestureType;
    public String targetName;
    public String title;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyGestureConfirmInfo)) {
            return false;
        }
        KeyGestureConfirmInfo keyGestureConfirmInfo = (KeyGestureConfirmInfo) obj;
        return this.keyGestureType == keyGestureConfirmInfo.keyGestureType && Intrinsics.areEqual(this.title, keyGestureConfirmInfo.title) && Intrinsics.areEqual(this.contentText, keyGestureConfirmInfo.contentText) && Intrinsics.areEqual(this.targetName, keyGestureConfirmInfo.targetName) && this.displayId == keyGestureConfirmInfo.displayId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.displayId) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(R.drawable.ic_ksh_key_meta, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.contentText.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.keyGestureType) * 31, this.title, 31)) * 31, this.targetName, 31), 31);
    }

    public final String toString() {
        int i = this.keyGestureType;
        String str = this.title;
        CharSequence charSequence = this.contentText;
        String str2 = this.targetName;
        int i2 = this.displayId;
        StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(i, "KeyGestureConfirmInfo(keyGestureType=", ", title=", str, ", contentText=");
        sbM.append((Object) charSequence);
        sbM.append(", targetName=");
        sbM.append(str2);
        sbM.append(", actionKeyIconResId=");
        return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(sbM, R.drawable.ic_ksh_key_meta, ", displayId=", i2, ")");
    }
}
