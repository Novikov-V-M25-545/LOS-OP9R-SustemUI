package com.android.wm.shell.common.pip;

import android.app.AppOpsManager;
import android.content.Context;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipAppOpsListener {
    public final PipAppOpsListener$mAppOpsChangedListener$1 mAppOpsChangedListener;
    public final AppOpsManager mAppOpsManager;
    public Callback mCallback;
    public final Context mContext;
    public final ShellExecutor mMainExecutor;
    public Function1 mTopPipActivityInfoSupplier = new PipAppOpsListener$mTopPipActivityInfoSupplier$1(1, PipUtils.INSTANCE, PipUtils.class, "getTopPipActivity", "getTopPipActivity(Landroid/content/Context;)Landroid/util/Pair;", 0);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        void dismissPip();
    }

    public PipAppOpsListener(Context context, ShellExecutor shellExecutor) {
        this.mContext = context;
        this.mMainExecutor = shellExecutor;
        this.mAppOpsManager = (AppOpsManager) context.getSystemService("appops");
        PipAppOpsListener$mAppOpsChangedListener$1 pipAppOpsListener$mAppOpsChangedListener$1 = new PipAppOpsListener$mAppOpsChangedListener$1();
        pipAppOpsListener$mAppOpsChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAppOpsChangedListener = pipAppOpsListener$mAppOpsChangedListener$1;
    }

    public final void setTopPipActivityInfoSupplier(Function1 function1) {
        this.mTopPipActivityInfoSupplier = function1;
    }
}
