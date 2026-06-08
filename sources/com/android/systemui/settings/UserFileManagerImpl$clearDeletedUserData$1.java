package com.android.systemui.settings;

import java.io.File;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserFileManagerImpl$clearDeletedUserData$1 implements Runnable {
    public /* synthetic */ UserFileManagerImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        UserFileManagerImpl userFileManagerImpl = this.this$0;
        UserFileManagerImpl.access$deleteFiles(userFileManagerImpl, userFileManagerImpl.context.getFilesDir());
        UserFileManagerImpl.access$deleteFiles(this.this$0, new File(this.this$0.context.getDataDir(), "shared_prefs"));
    }
}
