package com.android.systemui.keyguard;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.KeyguardIndicationController$$ExternalSyntheticLambda9;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardIndication {
    public Drawable mBackground;
    public boolean mForceAccessibilityLiveRegionAssertive;
    public CharSequence mMessage;
    public Long mMinVisibilityMillis;
    public KeyguardIndicationController$$ExternalSyntheticLambda9 mOnClickListener;
    public ColorStateList mTextColor;

    public final String toString() {
        String strConcat;
        KeyguardIndicationController$$ExternalSyntheticLambda9 keyguardIndicationController$$ExternalSyntheticLambda9 = this.mOnClickListener;
        Long l = this.mMinVisibilityMillis;
        if (TextUtils.isEmpty(this.mMessage)) {
            strConcat = "KeyguardIndication{";
        } else {
            strConcat = "KeyguardIndication{mMessage=" + ((Object) this.mMessage);
        }
        if (keyguardIndicationController$$ExternalSyntheticLambda9 != null) {
            strConcat = strConcat + " mOnClickListener=" + keyguardIndicationController$$ExternalSyntheticLambda9;
        }
        if (this.mBackground != null) {
            StringBuilder sbM = PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0.m(strConcat, " mBackground=");
            sbM.append(this.mBackground);
            strConcat = sbM.toString();
        }
        if (l != null) {
            strConcat = strConcat + " mMinVisibilityMillis=" + l;
        }
        if (this.mForceAccessibilityLiveRegionAssertive) {
            strConcat = strConcat.concat("mForceAccessibilityLiveRegionAssertive");
        }
        return strConcat.concat("}");
    }
}
