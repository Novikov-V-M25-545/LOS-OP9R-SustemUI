package com.android.wm.shell.transition;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultSurfaceAnimator$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ TransactionPool f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ ShellExecutor f$2;
    public /* synthetic */ ArrayList f$3;
    public /* synthetic */ Runnable f$4;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        TransactionPool transactionPool = this.f$0;
        SurfaceControl.Transaction transaction = this.f$1;
        ShellExecutor shellExecutor = this.f$2;
        ArrayList arrayList = this.f$3;
        Runnable runnable = this.f$4;
        transactionPool.release(transaction);
        DefaultSurfaceAnimator$$ExternalSyntheticLambda1 defaultSurfaceAnimator$$ExternalSyntheticLambda1 = new DefaultSurfaceAnimator$$ExternalSyntheticLambda1();
        defaultSurfaceAnimator$$ExternalSyntheticLambda1.f$0 = arrayList;
        defaultSurfaceAnimator$$ExternalSyntheticLambda1.f$1 = (ValueAnimator) obj;
        defaultSurfaceAnimator$$ExternalSyntheticLambda1.f$2 = runnable;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(defaultSurfaceAnimator$$ExternalSyntheticLambda1);
    }
}
