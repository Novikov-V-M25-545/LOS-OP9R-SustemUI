package com.android.wm.shell.recents;

import com.android.systemui.wmshell.WMShell$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentTasksController$RecentTasksImpl$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ WMShell$$ExternalSyntheticLambda2 f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.accept(Boolean.valueOf(this.f$1 >= 3));
    }
}
