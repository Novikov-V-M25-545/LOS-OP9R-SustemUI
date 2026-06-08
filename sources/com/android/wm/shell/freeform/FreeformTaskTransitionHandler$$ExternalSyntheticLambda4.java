package com.android.wm.shell.freeform;

import android.animation.Animator;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FreeformTaskTransitionHandler$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ FreeformTaskTransitionHandler f$0;
    public /* synthetic */ ArrayList f$1;
    public /* synthetic */ FreeformTaskTransitionHandler$$ExternalSyntheticLambda1 f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FreeformTaskTransitionHandler freeformTaskTransitionHandler = this.f$0;
        ArrayList arrayList = this.f$1;
        FreeformTaskTransitionHandler$$ExternalSyntheticLambda1 freeformTaskTransitionHandler$$ExternalSyntheticLambda1 = this.f$2;
        ShellExecutor shellExecutor = freeformTaskTransitionHandler.mMainExecutor;
        FreeformTaskTransitionHandler$$ExternalSyntheticLambda6 freeformTaskTransitionHandler$$ExternalSyntheticLambda6 = new FreeformTaskTransitionHandler$$ExternalSyntheticLambda6(0);
        freeformTaskTransitionHandler$$ExternalSyntheticLambda6.f$0 = arrayList;
        freeformTaskTransitionHandler$$ExternalSyntheticLambda6.f$1 = (Animator) obj;
        freeformTaskTransitionHandler$$ExternalSyntheticLambda6.f$2 = freeformTaskTransitionHandler$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(freeformTaskTransitionHandler$$ExternalSyntheticLambda6);
        return null;
    }
}
