package com.android.systemui.util;

import android.app.IActivityTaskManager;
import android.content.Context;
import com.android.systemui.mediaprojection.appselector.MediaProjectionAppSelectorActivity$$ExternalSyntheticLambda0;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AsyncActivityLauncher {
    public IActivityTaskManager activityTaskManager;
    public Executor backgroundExecutor;
    public Context context;
    public Executor mainExecutor;
    public MediaProjectionAppSelectorActivity$$ExternalSyntheticLambda0 pendingCallback;
}
