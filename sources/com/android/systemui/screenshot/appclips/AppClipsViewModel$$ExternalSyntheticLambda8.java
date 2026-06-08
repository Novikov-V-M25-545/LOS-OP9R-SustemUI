package com.android.systemui.screenshot.appclips;

import android.app.TaskInfo;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.screenshot.AssistContentRequester;
import com.android.systemui.screenshot.AssistContentRequester$$ExternalSyntheticLambda0;
import com.android.systemui.screenshot.appclips.InternalBacklinksData;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppClipsViewModel$$ExternalSyntheticLambda8 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AppClipsViewModel f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        PackageManager packageManager;
        int i = this.$r8$classId;
        AppClipsViewModel appClipsViewModel = this.f$0;
        switch (i) {
            case 0:
                TaskInfo taskInfo = (TaskInfo) obj;
                appClipsViewModel.getClass();
                ActivityInfo activityInfo = taskInfo.topActivityInfo;
                int i2 = taskInfo.taskId;
                int i3 = taskInfo.userId;
                if (appClipsViewModel.mContext.getUserId() == i3) {
                    packageManager = appClipsViewModel.mContext.getPackageManager();
                } else {
                    packageManager = appClipsViewModel.mContext.createContextAsUser(UserHandle.of(i3), 0).getPackageManager();
                }
                InternalTaskInfo internalTaskInfo = new InternalTaskInfo();
                internalTaskInfo.topActivityInfo = activityInfo;
                internalTaskInfo.taskId = i2;
                internalTaskInfo.userId = i3;
                internalTaskInfo.packageManager = packageManager;
                internalTaskInfo.topActivityNameForDebugLogging = activityInfo.name;
                internalTaskInfo.topActivityPackageName = activityInfo.packageName;
                InternalTaskInfo$$ExternalSyntheticLambda0 internalTaskInfo$$ExternalSyntheticLambda0 = new InternalTaskInfo$$ExternalSyntheticLambda0(0);
                internalTaskInfo$$ExternalSyntheticLambda0.f$0 = internalTaskInfo;
                VarHandle.storeStoreFence();
                internalTaskInfo.topActivityAppName$delegate = LazyKt__LazyJVMKt.lazy(internalTaskInfo$$ExternalSyntheticLambda0);
                InternalTaskInfo$$ExternalSyntheticLambda0 internalTaskInfo$$ExternalSyntheticLambda02 = new InternalTaskInfo$$ExternalSyntheticLambda0(1);
                internalTaskInfo$$ExternalSyntheticLambda02.f$0 = internalTaskInfo;
                VarHandle.storeStoreFence();
                internalTaskInfo.topActivityAppIcon$delegate = LazyKt__LazyJVMKt.lazy(internalTaskInfo$$ExternalSyntheticLambda02);
                VarHandle.storeStoreFence();
                return internalTaskInfo;
            default:
                InternalTaskInfo internalTaskInfo2 = (InternalTaskInfo) obj;
                appClipsViewModel.getClass();
                boolean z = Build.IS_DEBUGGABLE;
                String simpleName = Reflection.getOrCreateKotlinClass(AppClipsViewModel.class).getSimpleName();
                if (simpleName == null) {
                    simpleName = "";
                }
                if (z) {
                    Log.println(3, simpleName, String.format("getBacklinksDataForTaskId for taskId %d; topActivity %s", Integer.valueOf(internalTaskInfo2.taskId), internalTaskInfo2.topActivityNameForDebugLogging));
                }
                if (internalTaskInfo2.userId != UserHandle.myUserId()) {
                    String str = (String) internalTaskInfo2.topActivityAppName$delegate.getValue();
                    Drawable drawable = (Drawable) internalTaskInfo2.topActivityAppIcon$delegate.getValue();
                    InternalBacklinksData.CrossProfileError crossProfileError = new InternalBacklinksData.CrossProfileError(new BacklinkDisplayInfo(drawable, str));
                    crossProfileError.icon = drawable;
                    crossProfileError.label = str;
                    VarHandle.storeStoreFence();
                    return Futures.immediateFuture(crossProfileError);
                }
                SettableFuture settableFuture = new SettableFuture();
                int i4 = internalTaskInfo2.taskId;
                AssistContentRequester assistContentRequester = appClipsViewModel.mAssistContentRequester;
                AppClipsViewModel$$ExternalSyntheticLambda11 appClipsViewModel$$ExternalSyntheticLambda11 = new AppClipsViewModel$$ExternalSyntheticLambda11();
                appClipsViewModel$$ExternalSyntheticLambda11.f$0 = appClipsViewModel;
                appClipsViewModel$$ExternalSyntheticLambda11.f$1 = settableFuture;
                appClipsViewModel$$ExternalSyntheticLambda11.f$2 = internalTaskInfo2;
                VarHandle.storeStoreFence();
                Executor executor = assistContentRequester.mSystemInteractionExecutor;
                AssistContentRequester$$ExternalSyntheticLambda0 assistContentRequester$$ExternalSyntheticLambda0 = new AssistContentRequester$$ExternalSyntheticLambda0();
                assistContentRequester$$ExternalSyntheticLambda0.f$0 = assistContentRequester;
                assistContentRequester$$ExternalSyntheticLambda0.f$1 = appClipsViewModel$$ExternalSyntheticLambda11;
                assistContentRequester$$ExternalSyntheticLambda0.f$2 = i4;
                VarHandle.storeStoreFence();
                executor.execute(assistContentRequester$$ExternalSyntheticLambda0);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                return Futures.withTimeout(settableFuture, Executors.newSingleThreadScheduledExecutor());
        }
    }
}
