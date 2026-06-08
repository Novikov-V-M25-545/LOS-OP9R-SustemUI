package com.android.systemui.keyguard;

import android.animation.ValueAnimator;
import android.app.trust.TrustManager;
import com.android.systemui.keyguard.KeyguardViewMediator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((TrustManager) obj).reportKeyguardShowingChanged();
                break;
            case 1:
                ValueAnimator valueAnimator = ((KeyguardViewMediator.AnonymousClass10) obj).mUnoccludeAnimator;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                break;
            default:
                ValueAnimator valueAnimator2 = (ValueAnimator) ((KeyguardViewMediator.AnonymousClass9) obj).mOccludeByDreamAnimator;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                break;
        }
    }
}
