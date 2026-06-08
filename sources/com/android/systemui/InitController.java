package com.android.systemui;

import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InitController {
    public boolean mTasksExecuted = false;
    public final ArrayList mTasks = new ArrayList();

    public final void addPostInitTask(Runnable runnable) {
        if (this.mTasksExecuted) {
            throw new IllegalStateException("post init tasks have already been executed!");
        }
        this.mTasks.add(runnable);
    }
}
