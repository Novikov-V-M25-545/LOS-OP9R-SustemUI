package com.android.wm.shell.splitscreen;

import android.animation.ValueAnimator;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenTransitions$$ExternalSyntheticLambda4 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitScreenTransitions f$0;
    public /* synthetic */ ValueAnimator f$1;

    public /* synthetic */ SplitScreenTransitions$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                SplitScreenTransitions splitScreenTransitions = this.f$0;
                splitScreenTransitions.mAnimations.remove(this.f$1);
                if (((Boolean) obj).booleanValue()) {
                    ShellExecutor shellExecutor = splitScreenTransitions.mTransitions.mMainExecutor;
                    SplitScreenTransitions$$ExternalSyntheticLambda0 splitScreenTransitions$$ExternalSyntheticLambda0 = new SplitScreenTransitions$$ExternalSyntheticLambda0(2);
                    splitScreenTransitions$$ExternalSyntheticLambda0.f$0 = splitScreenTransitions;
                    VarHandle.storeStoreFence();
                    ((HandlerExecutor) shellExecutor).execute(splitScreenTransitions$$ExternalSyntheticLambda0);
                }
                break;
            default:
                SplitScreenTransitions splitScreenTransitions2 = this.f$0;
                splitScreenTransitions2.mAnimations.remove(this.f$1);
                if (((Boolean) obj).booleanValue()) {
                    ShellExecutor shellExecutor2 = splitScreenTransitions2.mTransitions.mMainExecutor;
                    SplitScreenTransitions$$ExternalSyntheticLambda0 splitScreenTransitions$$ExternalSyntheticLambda02 = new SplitScreenTransitions$$ExternalSyntheticLambda0(1);
                    splitScreenTransitions$$ExternalSyntheticLambda02.f$0 = splitScreenTransitions2;
                    VarHandle.storeStoreFence();
                    ((HandlerExecutor) shellExecutor2).execute(splitScreenTransitions$$ExternalSyntheticLambda02);
                }
                break;
        }
    }
}
