package com.android.keyguard;

import android.view.MotionEvent;
import com.android.systemui.Gefingerpoken;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSecurityContainer$$ExternalSyntheticLambda0 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MotionEvent f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        MotionEvent motionEvent = this.f$0;
        Gefingerpoken gefingerpoken = (Gefingerpoken) obj;
        switch (i) {
            case 0:
                float f = KeyguardSecurityContainer.MIN_BACK_SCALE;
                return gefingerpoken.onTouchEvent(motionEvent);
            default:
                float f2 = KeyguardSecurityContainer.MIN_BACK_SCALE;
                return gefingerpoken.onInterceptTouchEvent(motionEvent);
        }
    }
}
