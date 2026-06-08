package com.android.wm.shell.common.pip;

import android.app.AppOpsManager;
import android.content.ComponentName;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Pair;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipAppOpsListener;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipAppOpsListener$mAppOpsChangedListener$1 implements AppOpsManager.OnOpChangedListener {
    public /* synthetic */ PipAppOpsListener this$0;

    @Override // android.app.AppOpsManager.OnOpChangedListener
    public final void onOpChanged(String str, String str2) {
        PipAppOpsListener pipAppOpsListener;
        PipAppOpsListener.Callback callback;
        try {
            PipAppOpsListener pipAppOpsListener2 = this.this$0;
            Pair pair = (Pair) pipAppOpsListener2.mTopPipActivityInfoSupplier.invoke(pipAppOpsListener2.mContext);
            ComponentName componentName = (ComponentName) pair.first;
            if (componentName == null) {
                return;
            }
            Integer num = (Integer) pair.second;
            PackageManager packageManager = this.this$0.mContext.getPackageManager();
            num.getClass();
            ApplicationInfo applicationInfoAsUser = packageManager.getApplicationInfoAsUser(str2, 0, num.intValue());
            if (!Intrinsics.areEqual(applicationInfoAsUser.packageName, componentName.getPackageName()) || this.this$0.mAppOpsManager.checkOpNoThrow(67, applicationInfoAsUser.uid, str2) == 0 || (callback = (pipAppOpsListener = this.this$0).mCallback) == null) {
                return;
            }
            ShellExecutor shellExecutor = pipAppOpsListener.mMainExecutor;
            PipAppOpsListener$mAppOpsChangedListener$1$1$1 pipAppOpsListener$mAppOpsChangedListener$1$1$1 = new PipAppOpsListener$mAppOpsChangedListener$1$1$1();
            pipAppOpsListener$mAppOpsChangedListener$1$1$1.$it = callback;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(pipAppOpsListener$mAppOpsChangedListener$1$1$1);
        } catch (PackageManager.NameNotFoundException unused) {
            PipAppOpsListener pipAppOpsListener3 = this.this$0;
            pipAppOpsListener3.mAppOpsManager.stopWatchingMode(pipAppOpsListener3.mAppOpsChangedListener);
        }
    }
}
