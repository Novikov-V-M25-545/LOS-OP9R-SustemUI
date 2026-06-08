package com.android.systemui.bluetooth.qsdialog;

import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSharingDialogDelegate$beforeCreate$1$1 implements Runnable {
    public /* synthetic */ Job $job;

    @Override // java.lang.Runnable
    public final void run() {
        this.$job.cancel(null);
    }
}
