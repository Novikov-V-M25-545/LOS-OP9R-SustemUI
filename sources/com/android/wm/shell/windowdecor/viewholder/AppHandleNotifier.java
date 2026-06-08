package com.android.wm.shell.windowdecor.viewholder;

import android.util.Log;
import android.window.DesktopExperienceFlags;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.systemui.statusbar.layout.ui.viewmodel.AppHandlesViewModel$_appHandleBounds$1$listener$1;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.CaptionState;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHandleNotifier {
    public final AppHandlesImpl appHandleImpl;
    public final ShellExecutor shellExecutor;
    public final WindowDecorCaptionRepository windowDecorCaptionRepository;
    public final String TAG = ShellProtoLogGroup.WM_SHELL_APP_HANDLES.getTag();
    public final Map listeners = new LinkedHashMap();
    public final Map currentHandles = new LinkedHashMap();

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C05121 implements FlowCollector {
            public /* synthetic */ AppHandleNotifier this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                CaptionState captionState = (CaptionState) obj;
                AppHandleNotifier appHandleNotifier = this.this$0;
                if (captionState instanceof CaptionState.NoCaption) {
                    AppHandleNotifier.access$removeHandle(appHandleNotifier, ((CaptionState.NoCaption) captionState).taskId);
                } else if (captionState instanceof CaptionState.AppHeader) {
                    AppHandleNotifier.access$removeHandle(appHandleNotifier, ((CaptionState.AppHeader) captionState).runningTaskInfo.taskId);
                } else {
                    if (!(captionState instanceof CaptionState.AppHandle)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    AppHandleIdentifier appHandleIdentifier = ((CaptionState.AppHandle) captionState).appHandleIdentifier;
                    appHandleNotifier.getClass();
                    int i = appHandleIdentifier.taskId;
                    ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_HANDLES, "Requesting add/update handle for taskId:%s", new Object[]{Integer.valueOf(i)});
                    AppHandleIdentifier appHandleIdentifier2 = (AppHandleIdentifier) appHandleNotifier.currentHandles.get(Integer.valueOf(i));
                    if (appHandleIdentifier2 == null || !appHandleIdentifier2.equals(appHandleIdentifier)) {
                        appHandleNotifier.currentHandles.put(Integer.valueOf(i), appHandleIdentifier);
                        appHandleNotifier.notifyListeners();
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AppHandleNotifier.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) throws Throwable {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            AppHandleNotifier appHandleNotifier = AppHandleNotifier.this;
            SharedFlowImpl sharedFlowImpl = appHandleNotifier.windowDecorCaptionRepository.captionStateFlow;
            C05121 c05121 = new C05121();
            c05121.this$0 = appHandleNotifier;
            VarHandle.storeStoreFence();
            this.label = 1;
            sharedFlowImpl.collect(c05121, this);
            return coroutineSingletons;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppHandlesImpl {
        public /* synthetic */ AppHandleNotifier this$0;
    }

    public AppHandleNotifier(ShellExecutor shellExecutor, WindowDecorCaptionRepository windowDecorCaptionRepository, CoroutineScope coroutineScope) {
        this.shellExecutor = shellExecutor;
        this.windowDecorCaptionRepository = windowDecorCaptionRepository;
        AppHandlesImpl appHandlesImpl = new AppHandlesImpl();
        appHandlesImpl.this$0 = this;
        VarHandle.storeStoreFence();
        this.appHandleImpl = appHandlesImpl;
        if (DesktopExperienceFlags.ENABLE_APP_HANDLE_POSITION_REPORTING.isTrue()) {
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3);
        }
    }

    public static final void access$removeHandle(AppHandleNotifier appHandleNotifier, int i) {
        appHandleNotifier.getClass();
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_HANDLES, "Requesting remove handle for taskId:%s", new Object[]{Integer.valueOf(i)});
        if (appHandleNotifier.currentHandles.remove(Integer.valueOf(i)) == null) {
            return;
        }
        appHandleNotifier.notifyListeners();
    }

    public final void notifyListeners() {
        Map map = MapsKt.toMap(this.currentHandles);
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_HANDLES, "Notifying listeners of handle update", new Object[0]);
        for (Map.Entry entry : this.listeners.entrySet()) {
            AppHandlesViewModel$_appHandleBounds$1$listener$1 appHandlesViewModel$_appHandleBounds$1$listener$1 = (AppHandlesViewModel$_appHandleBounds$1$listener$1) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            try {
                AppHandleNotifier$addListener$1 appHandleNotifier$addListener$1 = new AppHandleNotifier$addListener$1(1);
                appHandleNotifier$addListener$1.$listener = appHandlesViewModel$_appHandleBounds$1$listener$1;
                appHandleNotifier$addListener$1.$handlesToNotify = map;
                VarHandle.storeStoreFence();
                executor.execute(appHandleNotifier$addListener$1);
            } catch (Exception e) {
                Log.e("AppHandleManagerImpl", "Failed to dispatch notification to callback on " + executor, e);
            }
        }
    }
}
