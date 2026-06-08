package com.android.wm.shell.windowdecor;

import android.view.ViewGroup;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HandleMenuAnimator$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HandleMenuAnimator f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        HandleMenuAnimator handleMenuAnimator = this.f$0;
        switch (i) {
            case 0:
                ViewGroup viewGroup = handleMenuAnimator.appInfoPill;
                HandleMenuAnimator$animateCaptionHandleExpandToOpen$animationCallback$1$1 handleMenuAnimator$animateCaptionHandleExpandToOpen$animationCallback$1$1 = new HandleMenuAnimator$animateCaptionHandleExpandToOpen$animationCallback$1$1(1);
                handleMenuAnimator$animateCaptionHandleExpandToOpen$animationCallback$1$1.this$0 = handleMenuAnimator;
                VarHandle.storeStoreFence();
                viewGroup.post(handleMenuAnimator$animateCaptionHandleExpandToOpen$animationCallback$1$1);
                break;
            default:
                ViewGroup viewGroup2 = handleMenuAnimator.appInfoPill;
                HandleMenuAnimator$animateCaptionHandleExpandToOpen$animationCallback$1$1 handleMenuAnimator$animateCaptionHandleExpandToOpen$animationCallback$1$12 = new HandleMenuAnimator$animateCaptionHandleExpandToOpen$animationCallback$1$1(0);
                handleMenuAnimator$animateCaptionHandleExpandToOpen$animationCallback$1$12.this$0 = handleMenuAnimator;
                VarHandle.storeStoreFence();
                viewGroup2.post(handleMenuAnimator$animateCaptionHandleExpandToOpen$animationCallback$1$12);
                break;
        }
        return unit;
    }
}
