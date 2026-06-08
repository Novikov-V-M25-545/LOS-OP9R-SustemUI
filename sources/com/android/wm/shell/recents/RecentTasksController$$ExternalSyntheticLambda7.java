package com.android.wm.shell.recents;

import android.app.KeyguardManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentTasksController$$ExternalSyntheticLambda7 implements KeyguardManager.KeyguardLockedStateListener {
    public /* synthetic */ RecentTasksController f$0;

    @Override // android.app.KeyguardManager.KeyguardLockedStateListener
    public final void onKeyguardLockedStateChanged(boolean z) {
        this.f$0.notifyRecentTasksChanged();
    }
}
