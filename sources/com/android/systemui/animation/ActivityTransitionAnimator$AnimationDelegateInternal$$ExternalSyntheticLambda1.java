package com.android.systemui.animation;

import android.util.Log;
import android.view.SurfaceControl;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ActivityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ActivityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IllegalAccessException, IOException, InvocationTargetException {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return (TransitionAnimator.State) obj;
            default:
                ActivityTransitionAnimator.AnimatedWindow animatedWindow = (ActivityTransitionAnimator.AnimatedWindow) obj;
                try {
                    SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                    try {
                        transaction.reparent(animatedWindow.leash, null);
                        transaction.apply(false);
                        transaction.close();
                    } finally {
                    }
                } catch (IllegalStateException unused) {
                    Log.e("ActivityTransitionAnimator", "Failed to clean up transition leash: already released");
                }
                return Unit.INSTANCE;
        }
    }
}
