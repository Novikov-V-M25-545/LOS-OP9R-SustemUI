package com.android.wm.shell.freeform;

import android.animation.Animator;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FreeformTaskTransitionHandler$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ArrayList f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ FreeformTaskTransitionHandler$$ExternalSyntheticLambda1 f$2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ArrayList arrayList = this.f$0;
                Animator animator = (Animator) this.f$1;
                FreeformTaskTransitionHandler$$ExternalSyntheticLambda1 freeformTaskTransitionHandler$$ExternalSyntheticLambda1 = this.f$2;
                arrayList.remove(animator);
                freeformTaskTransitionHandler$$ExternalSyntheticLambda1.run();
                break;
            default:
                ArrayList arrayList2 = this.f$0;
                ValueAnimator valueAnimator = (ValueAnimator) this.f$1;
                FreeformTaskTransitionHandler$$ExternalSyntheticLambda1 freeformTaskTransitionHandler$$ExternalSyntheticLambda12 = this.f$2;
                arrayList2.remove(valueAnimator);
                freeformTaskTransitionHandler$$ExternalSyntheticLambda12.run();
                break;
        }
    }
}
