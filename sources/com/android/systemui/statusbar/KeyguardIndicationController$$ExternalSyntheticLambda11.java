package com.android.systemui.statusbar;

import android.content.res.ColorStateList;
import android.text.TextUtils;
import com.android.systemui.keyguard.KeyguardIndication;
import com.android.systemui.keyguard.KeyguardIndicationRotateTextViewController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardIndicationController$$ExternalSyntheticLambda11 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardIndicationController f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ KeyguardIndicationController$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                KeyguardIndicationController keyguardIndicationController = this.f$0;
                CharSequence charSequence = (CharSequence) this.f$1;
                if (((KeyguardStateControllerImpl) keyguardIndicationController.mKeyguardStateController).mShowing) {
                    KeyguardIndicationRotateTextViewController keyguardIndicationRotateTextViewController = keyguardIndicationController.mRotateTextViewController;
                    ColorStateList colorStateList = keyguardIndicationController.mInitialTextColorState;
                    if (TextUtils.isEmpty(charSequence)) {
                        throw new IllegalStateException("message or icon must be set");
                    }
                    if (colorStateList == null) {
                        throw new IllegalStateException("text color must be set");
                    }
                    KeyguardIndication keyguardIndication = new KeyguardIndication();
                    keyguardIndication.mMessage = charSequence;
                    keyguardIndication.mTextColor = colorStateList;
                    keyguardIndication.mOnClickListener = null;
                    keyguardIndication.mBackground = null;
                    keyguardIndication.mMinVisibilityMillis = null;
                    keyguardIndication.mForceAccessibilityLiveRegionAssertive = false;
                    VarHandle.storeStoreFence();
                    keyguardIndicationRotateTextViewController.updateIndication(1, keyguardIndication, false);
                    return;
                }
                return;
            default:
                KeyguardIndicationController keyguardIndicationController2 = this.f$0;
                String str = (String) this.f$1;
                if (TextUtils.isEmpty(str) || !((KeyguardStateControllerImpl) keyguardIndicationController2.mKeyguardStateController).mShowing) {
                    keyguardIndicationController2.mRotateTextViewController.hideIndication(0);
                    return;
                }
                KeyguardIndicationRotateTextViewController keyguardIndicationRotateTextViewController2 = keyguardIndicationController2.mRotateTextViewController;
                ColorStateList colorStateList2 = keyguardIndicationController2.mInitialTextColorState;
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalStateException("message or icon must be set");
                }
                if (colorStateList2 == null) {
                    throw new IllegalStateException("text color must be set");
                }
                KeyguardIndication keyguardIndication2 = new KeyguardIndication();
                keyguardIndication2.mMessage = str;
                keyguardIndication2.mTextColor = colorStateList2;
                keyguardIndication2.mOnClickListener = null;
                keyguardIndication2.mBackground = null;
                keyguardIndication2.mMinVisibilityMillis = null;
                keyguardIndication2.mForceAccessibilityLiveRegionAssertive = false;
                VarHandle.storeStoreFence();
                keyguardIndicationRotateTextViewController2.updateIndication(0, keyguardIndication2, false);
                return;
        }
    }
}
