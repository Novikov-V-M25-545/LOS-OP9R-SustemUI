package com.android.wm.shell.windowdecor.common;

import android.content.Context;
import com.android.wm.shell.sysui.UserChangeListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowDecorTaskResourceLoaderImpl$onInit$2 implements UserChangeListener {
    public /* synthetic */ WindowDecorTaskResourceLoaderImpl this$0;

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public final void onUserChanged(int i, Context context) {
        this.this$0.taskToResourceCache.clear();
    }
}
