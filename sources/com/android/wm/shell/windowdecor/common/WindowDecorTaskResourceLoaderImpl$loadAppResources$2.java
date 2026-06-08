package com.android.wm.shell.windowdecor.common;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import android.util.Slog;
import androidx.tracing.Trace;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class WindowDecorTaskResourceLoaderImpl$loadAppResources$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;
    int label;
    final /* synthetic */ WindowDecorTaskResourceLoaderImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowDecorTaskResourceLoaderImpl$loadAppResources$2(WindowDecorTaskResourceLoaderImpl windowDecorTaskResourceLoaderImpl, ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
        super(2, continuation);
        this.this$0 = windowDecorTaskResourceLoaderImpl;
        this.$taskInfo = runningTaskInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WindowDecorTaskResourceLoaderImpl$loadAppResources$2(this.this$0, this.$taskInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WindowDecorTaskResourceLoaderImpl$loadAppResources$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Trace.beginSection("AppResourceProvider#loadAppResources");
        try {
            PackageManager packageManager = this.this$0.userProfilesContexts.getOrCreate(this.$taskInfo.userId).getPackageManager();
            WindowDecorTaskResourceLoaderImpl windowDecorTaskResourceLoaderImpl = this.this$0;
            ActivityManager.RunningTaskInfo runningTaskInfo = this.$taskInfo;
            packageManager.getClass();
            windowDecorTaskResourceLoaderImpl.getClass();
            ComponentName component = runningTaskInfo.baseIntent.getComponent();
            component.getClass();
            ActivityInfo activityInfo = packageManager.getActivityInfo(component, 0);
            CharSequence applicationLabel = packageManager.getApplicationLabel(activityInfo.applicationInfo);
            Drawable icon = this.this$0.iconProvider.getIcon(activityInfo);
            WindowDecorTaskResourceLoaderImpl windowDecorTaskResourceLoaderImpl2 = this.this$0;
            ActivityManager.RunningTaskInfo runningTaskInfo2 = this.$taskInfo;
            windowDecorTaskResourceLoaderImpl2.getClass();
            return new WindowDecorTaskResourceLoaderImpl.AppResources(applicationLabel, BaseIconFactory.createIconBitmap$default(this.this$0.headerIconFactory, packageManager.getUserBadgedIcon(icon, UserHandle.of(runningTaskInfo2.userId))), this.this$0.veilIconFactory.createScaledBitmap(icon), true);
        } catch (PackageManager.NameNotFoundException unused) {
            Slog.e("AppResourceProvider", "Failed to get app resources");
            Drawable defaultActivityIcon = this.this$0.userProfilesContexts.getOrCreate(this.$taskInfo.userId).getPackageManager().getDefaultActivityIcon();
            return new WindowDecorTaskResourceLoaderImpl.AppResources("", BaseIconFactory.createIconBitmap$default(this.this$0.headerIconFactory, defaultActivityIcon), this.this$0.veilIconFactory.createScaledBitmap(defaultActivityIcon), false);
        } finally {
            android.os.Trace.endSection();
        }
    }
}
