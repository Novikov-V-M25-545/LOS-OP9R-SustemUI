package com.android.wm.shell.windowdecor.common;

import android.app.ActivityManager;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.LocaleList;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.common.UserProfileContexts;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowDecorTaskResourceLoaderImpl implements WindowDecorTaskResourceLoader {
    public HandlerContext bgDispatcher;
    public Set existingTasks;
    public BaseIconFactory headerIconFactory;
    public IconProvider iconProvider;
    public HashMap localeListOnCache;
    public HandlerContext mainDispatcher;
    public Handler mainHandler;
    public CoroutineScope mainScope;
    public ShellCommandHandler shellCommandHandler;
    public ShellController shellController;
    public HashMap taskToResourceCache;
    public UserProfileContexts userProfilesContexts;
    public BaseIconFactory veilIconFactory;

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements Runnable {
        public /* synthetic */ WindowDecorTaskResourceLoaderImpl $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            WindowDecorTaskResourceLoaderImpl windowDecorTaskResourceLoaderImpl = this.$tmp0;
            ShellCommandHandler shellCommandHandler = windowDecorTaskResourceLoaderImpl.shellCommandHandler;
            WindowDecorTaskResourceLoaderImpl$onInit$1 windowDecorTaskResourceLoaderImpl$onInit$1 = new WindowDecorTaskResourceLoaderImpl$onInit$1();
            windowDecorTaskResourceLoaderImpl$onInit$1.$tmp0 = windowDecorTaskResourceLoaderImpl;
            VarHandle.storeStoreFence();
            shellCommandHandler.addDumpCallback(windowDecorTaskResourceLoaderImpl$onInit$1, windowDecorTaskResourceLoaderImpl);
            ShellController shellController = windowDecorTaskResourceLoaderImpl.shellController;
            WindowDecorTaskResourceLoaderImpl$onInit$2 windowDecorTaskResourceLoaderImpl$onInit$2 = new WindowDecorTaskResourceLoaderImpl$onInit$2();
            windowDecorTaskResourceLoaderImpl$onInit$2.this$0 = windowDecorTaskResourceLoaderImpl;
            VarHandle.storeStoreFence();
            shellController.addUserChangeListener(windowDecorTaskResourceLoaderImpl$onInit$2);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppResources {
        public final Bitmap appIcon;
        public final CharSequence appName;
        public final boolean shouldCacheResult;
        public final Bitmap veilIcon;

        public AppResources(CharSequence charSequence, Bitmap bitmap, Bitmap bitmap2, boolean z) {
            this.appName = charSequence;
            this.appIcon = bitmap;
            this.veilIcon = bitmap2;
            this.shouldCacheResult = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AppResources)) {
                return false;
            }
            AppResources appResources = (AppResources) obj;
            return Intrinsics.areEqual(this.appName, appResources.appName) && Intrinsics.areEqual(this.appIcon, appResources.appIcon) && Intrinsics.areEqual(this.veilIcon, appResources.veilIcon) && this.shouldCacheResult == appResources.shouldCacheResult;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.shouldCacheResult) + ((this.veilIcon.hashCode() + ((this.appIcon.hashCode() + (this.appName.hashCode() * 31)) * 31)) * 31);
        }

        public final String toString() {
            CharSequence charSequence = this.appName;
            return "AppResources(appName=" + ((Object) charSequence) + ", appIcon=" + this.appIcon + ", veilIcon=" + this.veilIcon + ", shouldCacheResult=" + this.shouldCacheResult + ")";
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl$getNameAndHeaderIcon$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
            super(2, continuation);
            this.$taskInfo = runningTaskInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WindowDecorTaskResourceLoaderImpl.this.new AnonymousClass2(this.$taskInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            WindowDecorTaskResourceLoaderImpl windowDecorTaskResourceLoaderImpl = WindowDecorTaskResourceLoaderImpl.this;
            ActivityManager.RunningTaskInfo runningTaskInfo = this.$taskInfo;
            this.L$0 = windowDecorTaskResourceLoaderImpl;
            this.L$1 = runningTaskInfo;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            WindowDecorTaskResourceLoaderImpl$getNameAndHeaderIcon$2$1$1 windowDecorTaskResourceLoaderImpl$getNameAndHeaderIcon$2$1$1 = new WindowDecorTaskResourceLoaderImpl$getNameAndHeaderIcon$2$1$1();
            windowDecorTaskResourceLoaderImpl$getNameAndHeaderIcon$2$1$1.$cont = safeContinuation;
            VarHandle.storeStoreFence();
            windowDecorTaskResourceLoaderImpl.getNameAndHeaderIcon(runningTaskInfo, windowDecorTaskResourceLoaderImpl$getNameAndHeaderIcon$2$1$1);
            Object orThrow = safeContinuation.getOrThrow();
            return orThrow == coroutineSingletons ? coroutineSingletons : orThrow;
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl$getNameAndHeaderIcon$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $callback;
        final /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ActivityManager.RunningTaskInfo runningTaskInfo, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$taskInfo = runningTaskInfo;
            this.$callback = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WindowDecorTaskResourceLoaderImpl.this.new AnonymousClass3(this.$taskInfo, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WindowDecorTaskResourceLoaderImpl windowDecorTaskResourceLoaderImpl = WindowDecorTaskResourceLoaderImpl.this;
                ActivityManager.RunningTaskInfo runningTaskInfo = this.$taskInfo;
                this.label = 1;
                obj = BuildersKt.withContext(windowDecorTaskResourceLoaderImpl.bgDispatcher, new WindowDecorTaskResourceLoaderImpl$loadAppResources$2(windowDecorTaskResourceLoaderImpl, runningTaskInfo, null), this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AppResources appResources = (AppResources) obj;
            if (appResources.shouldCacheResult) {
                WindowDecorTaskResourceLoaderImpl.this.taskToResourceCache.put(new Integer(this.$taskInfo.taskId), appResources);
            }
            WindowDecorTaskResourceLoaderImpl.this.localeListOnCache.put(new Integer(this.$taskInfo.taskId), this.$taskInfo.getConfiguration().getLocales());
            this.$callback.invoke(appResources.appName, appResources.appIcon);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl$getVeilIcon$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08812 extends SuspendLambda implements Function2 {
        final /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08812(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
            super(2, continuation);
            this.$taskInfo = runningTaskInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WindowDecorTaskResourceLoaderImpl.this.new C08812(this.$taskInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08812) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!WindowDecorTaskResourceLoaderImpl.this.existingTasks.contains(Integer.valueOf(this.$taskInfo.taskId))) {
                    throw new IllegalStateException("Attempt to obtain resource for non-existent decoration");
                }
                AppResources appResources = (AppResources) WindowDecorTaskResourceLoaderImpl.this.taskToResourceCache.get(new Integer(this.$taskInfo.taskId));
                if (appResources != null) {
                    return appResources.veilIcon;
                }
                WindowDecorTaskResourceLoaderImpl windowDecorTaskResourceLoaderImpl = WindowDecorTaskResourceLoaderImpl.this;
                ActivityManager.RunningTaskInfo runningTaskInfo = this.$taskInfo;
                this.L$0 = null;
                this.label = 1;
                obj = BuildersKt.withContext(windowDecorTaskResourceLoaderImpl.bgDispatcher, new WindowDecorTaskResourceLoaderImpl$loadAppResources$2(windowDecorTaskResourceLoaderImpl, runningTaskInfo, null), this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AppResources appResources2 = (AppResources) obj;
            if (appResources2.shouldCacheResult) {
                WindowDecorTaskResourceLoaderImpl.this.taskToResourceCache.put(new Integer(this.$taskInfo.taskId), appResources2);
            }
            WindowDecorTaskResourceLoaderImpl.this.localeListOnCache.put(new Integer(this.$taskInfo.taskId), this.$taskInfo.getConfiguration().getLocales());
            return appResources2.veilIcon;
        }
    }

    public final void assertMainThread() {
        Handler handler = this.mainHandler;
        if (handler.getLooper().isCurrentThread()) {
            return;
        }
        throw new IllegalStateException(("Method must be called on " + handler).toString());
    }

    public final Object getNameAndHeaderIcon(ActivityManager.RunningTaskInfo runningTaskInfo, SuspendLambda suspendLambda) {
        return BuildersKt.withContext(this.mainDispatcher, new AnonymousClass2(runningTaskInfo, null), suspendLambda);
    }

    public final Object getVeilIcon(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
        return BuildersKt.withContext(this.mainDispatcher, new C08812(runningTaskInfo, null), continuation);
    }

    public final void onWindowDecorClosed(ActivityManager.RunningTaskInfo runningTaskInfo) {
        assertMainThread();
        this.existingTasks.remove(Integer.valueOf(runningTaskInfo.taskId));
        this.taskToResourceCache.remove(Integer.valueOf(runningTaskInfo.taskId));
        this.localeListOnCache.remove(Integer.valueOf(runningTaskInfo.taskId));
    }

    public final void getNameAndHeaderIcon(ActivityManager.RunningTaskInfo runningTaskInfo, Function2 function2) {
        assertMainThread();
        if (!this.existingTasks.contains(Integer.valueOf(runningTaskInfo.taskId))) {
            throw new IllegalStateException("Attempt to obtain resource for non-existent decoration");
        }
        AppResources appResources = (AppResources) this.taskToResourceCache.get(Integer.valueOf(runningTaskInfo.taskId));
        LocaleList localeList = (LocaleList) this.localeListOnCache.get(Integer.valueOf(runningTaskInfo.taskId));
        if (appResources == null || !runningTaskInfo.getConfiguration().getLocales().equals(localeList)) {
            BuildersKt.launch$default(this.mainScope, null, null, new AnonymousClass3(runningTaskInfo, function2, null), 3);
        } else {
            function2.invoke(appResources.appName, appResources.appIcon);
        }
    }

    public static /* synthetic */ void getLocaleListOnCache$annotations() {
    }

    public static /* synthetic */ void getTaskToResourceCache$annotations() {
    }
}
