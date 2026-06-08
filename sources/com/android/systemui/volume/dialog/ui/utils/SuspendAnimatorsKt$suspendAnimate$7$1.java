package com.android.systemui.volume.dialog.ui.utils;

import androidx.dynamicanimation.animation.SpringAnimation;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SuspendAnimatorsKt$suspendAnimate$7$1 implements Function1 {
    public /* synthetic */ SuspendAnimatorsKt$suspendAnimate$7$endListener$1 $endListener;
    public /* synthetic */ SpringAnimation $this_suspendAnimate;
    public /* synthetic */ SuspendAnimatorsKt$suspendAnimate$7$updateListener$1 $updateListener;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SpringAnimation springAnimation = this.$this_suspendAnimate;
        SuspendAnimatorsKt$suspendAnimate$7$updateListener$1 suspendAnimatorsKt$suspendAnimate$7$updateListener$1 = this.$updateListener;
        ArrayList arrayList = springAnimation.mUpdateListeners;
        int iIndexOf = arrayList.indexOf(suspendAnimatorsKt$suspendAnimate$7$updateListener$1);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
        springAnimation.removeEndListener(this.$endListener);
        springAnimation.cancel();
        return Unit.INSTANCE;
    }
}
