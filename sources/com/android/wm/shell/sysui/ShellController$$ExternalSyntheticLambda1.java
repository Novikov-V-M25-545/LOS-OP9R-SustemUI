package com.android.wm.shell.sysui;

import android.graphics.Rect;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShellController$$ExternalSyntheticLambda1 implements BiConsumer {
    public /* synthetic */ ShellController f$0;
    public /* synthetic */ Rect f$1;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        ShellController shellController = this.f$0;
        if (obj != null) {
            throw new ClassCastException();
        }
        ShellController$$ExternalSyntheticLambda2 shellController$$ExternalSyntheticLambda2 = new ShellController$$ExternalSyntheticLambda2(1);
        shellController$$ExternalSyntheticLambda2.f$0 = shellController;
        VarHandle.storeStoreFence();
        ((Executor) obj2).execute(shellController$$ExternalSyntheticLambda2);
    }
}
