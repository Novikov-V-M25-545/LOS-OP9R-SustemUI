package com.android.systemui.scene.data.repository;

import android.os.RemoteException;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowRootViewVisibilityRepository$executeServiceCallOnUiBg$1 implements Runnable {
    public /* synthetic */ Function0 $runnable;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.$runnable.invoke();
        } catch (RemoteException unused) {
        }
    }
}
