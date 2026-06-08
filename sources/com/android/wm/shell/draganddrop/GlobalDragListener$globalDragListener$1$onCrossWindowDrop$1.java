package com.android.wm.shell.draganddrop;

import android.app.ActivityManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GlobalDragListener$globalDragListener$1$onCrossWindowDrop$1 implements Runnable {
    public /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;
    public /* synthetic */ GlobalDragListener this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.onCrossWindowDrop(this.$taskInfo);
    }
}
