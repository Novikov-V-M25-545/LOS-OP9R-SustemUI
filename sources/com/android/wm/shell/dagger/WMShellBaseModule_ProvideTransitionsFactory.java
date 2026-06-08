package com.android.wm.shell.dagger;

import android.app.admin.DevicePolicyManager;
import android.app.admin.DevicePolicyResourcesManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Handler;
import android.os.UserHandle;
import android.tracing.perfetto.DataSourceParams;
import android.tracing.perfetto.InitArguments;
import android.tracing.perfetto.Producer;
import android.tracing.transition.TransitionDataSource;
import android.util.ArrayMap;
import android.util.SparseArray;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.policy.TransitionAnimation;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.CounterRotatorHelper;
import com.android.wm.shell.transition.DefaultTransitionHandler;
import com.android.wm.shell.transition.DefaultTransitionHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.HomeTransitionObserver;
import com.android.wm.shell.transition.RemoteTransitionHandler;
import com.android.wm.shell.transition.SleepHandler;
import com.android.wm.shell.transition.TransitionAnimationHelper;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.transition.Transitions$$ExternalSyntheticLambda1;
import com.android.wm.shell.transition.Transitions.TransitionPlayerImpl;
import com.android.wm.shell.transition.tracing.PerfettoTransitionTracer;
import com.android.wm.shell.transition.tracing.PerfettoTransitionTracer$$ExternalSyntheticLambda1;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideTransitionsFactory implements Provider {
    /* JADX WARN: Type inference failed for: r5v3, types: [com.android.wm.shell.transition.DefaultTransitionHandler$1] */
    public static Transitions provideTransitions(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, TransactionPool transactionPool, DisplayController displayController, DisplayInsetsController displayInsetsController, ShellExecutor shellExecutor, Handler handler, ShellExecutor shellExecutor2, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, HomeTransitionObserver homeTransitionObserver, FocusTransitionObserver focusTransitionObserver) {
        Transitions transitions = new Transitions();
        Transitions.ShellTransitionImpl shellTransitionImpl = new Transitions.ShellTransitionImpl();
        shellTransitionImpl.this$0 = transitions;
        VarHandle.storeStoreFence();
        transitions.mImpl = shellTransitionImpl;
        transitions.mSleepHandler = new SleepHandler();
        ArrayList arrayList = new ArrayList();
        transitions.mHandlers = arrayList;
        transitions.mObservers = new ArrayList();
        transitions.mRunWhenIdleQueue = new ArrayList();
        transitions.mTransitionAnimationScaleSetting = 1.0f;
        transitions.mKnownTransitions = new ArrayMap();
        transitions.mPendingTransitions = new ArrayList();
        transitions.mReadyDuringSync = new ArrayList();
        transitions.mTracks = new ArrayList();
        transitions.mOrganizer = shellTaskOrganizer;
        transitions.mContext = context;
        transitions.mMainExecutor = shellExecutor;
        transitions.mAnimExecutor = shellExecutor2;
        transitions.mDisplayController = displayController;
        transitions.mPlayerImpl = transitions.new TransitionPlayerImpl();
        InteractionJankMonitor interactionJankMonitor = InteractionJankMonitor.getInstance();
        final DefaultTransitionHandler defaultTransitionHandler = new DefaultTransitionHandler();
        defaultTransitionHandler.mAnimations = new ArrayMap();
        defaultTransitionHandler.mRotator = new CounterRotatorHelper();
        int i = 0;
        defaultTransitionHandler.mInsets = new Rect(0, 0, 0, 0);
        defaultTransitionHandler.mTransitionAnimationScaleSetting = 1.0f;
        defaultTransitionHandler.mEnterpriseResourceUpdatedReceiver = new BroadcastReceiver() { // from class: com.android.wm.shell.transition.DefaultTransitionHandler.1
            public AnonymousClass1() {
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if (intent.getIntExtra("android.app.extra.RESOURCE_TYPE", -1) != 1) {
                    return;
                }
                DefaultTransitionHandler defaultTransitionHandler2 = DefaultTransitionHandler.this;
                DevicePolicyResourcesManager resources = defaultTransitionHandler2.mDevicePolicyManager.getResources();
                DefaultTransitionHandler$$ExternalSyntheticLambda1 defaultTransitionHandler$$ExternalSyntheticLambda1 = new DefaultTransitionHandler$$ExternalSyntheticLambda1();
                defaultTransitionHandler$$ExternalSyntheticLambda1.f$0 = defaultTransitionHandler2;
                VarHandle.storeStoreFence();
                defaultTransitionHandler2.mEnterpriseThumbnailDrawable = resources.getDrawable("WORK_PROFILE_ICON", "OUTLINE", "PROFILE_SWITCH_ANIMATION", defaultTransitionHandler$$ExternalSyntheticLambda1);
            }
        };
        defaultTransitionHandler.mDisplayController = displayController;
        defaultTransitionHandler.mTransactionPool = transactionPool;
        defaultTransitionHandler.mContext = context;
        defaultTransitionHandler.mMainHandler = handler;
        defaultTransitionHandler.mMainExecutor = shellExecutor;
        defaultTransitionHandler.mAnimExecutor = shellExecutor2;
        defaultTransitionHandler.mTransitionAnimation = new TransitionAnimation(context, false, "ShellTransitions");
        UserHandle.myUserId();
        defaultTransitionHandler.mDevicePolicyManager = (DevicePolicyManager) context.getSystemService(DevicePolicyManager.class);
        DefaultTransitionHandler$$ExternalSyntheticLambda0 defaultTransitionHandler$$ExternalSyntheticLambda0 = new DefaultTransitionHandler$$ExternalSyntheticLambda0(i);
        defaultTransitionHandler$$ExternalSyntheticLambda0.f$0 = defaultTransitionHandler;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(defaultTransitionHandler$$ExternalSyntheticLambda0, defaultTransitionHandler);
        defaultTransitionHandler.mRootTDAOrganizer = rootTaskDisplayAreaOrganizer;
        TransitionAnimationHelper.RoundedContentTracker roundedContentTracker = new TransitionAnimationHelper.RoundedContentTracker();
        roundedContentTracker.mPerDisplay = new SparseArray();
        roundedContentTracker.mDisplayController = displayController;
        roundedContentTracker.mDisplayInsetsController = displayInsetsController;
        VarHandle.storeStoreFence();
        defaultTransitionHandler.mRoundedContentBounds = roundedContentTracker;
        defaultTransitionHandler.mInteractionJankMonitor = interactionJankMonitor;
        VarHandle.storeStoreFence();
        RemoteTransitionHandler remoteTransitionHandler = new RemoteTransitionHandler();
        remoteTransitionHandler.mRequestedRemotes = new ArrayMap();
        remoteTransitionHandler.mFilters = new ArrayList();
        remoteTransitionHandler.mTakeoverFilters = new ArrayList();
        remoteTransitionHandler.mDeathHandlers = new ArrayMap();
        remoteTransitionHandler.mMainExecutor = shellExecutor;
        VarHandle.storeStoreFence();
        transitions.mRemoteTransitionHandler = remoteTransitionHandler;
        transitions.mShellCommandHandler = shellCommandHandler;
        transitions.mShellController = shellController;
        arrayList.add(defaultTransitionHandler);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -6160073112438359978L, 0, null);
        }
        arrayList.add(remoteTransitionHandler);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -2436748845961170270L, 0, null);
        }
        Transitions$$ExternalSyntheticLambda1 transitions$$ExternalSyntheticLambda1 = new Transitions$$ExternalSyntheticLambda1(i);
        transitions$$ExternalSyntheticLambda1.f$0 = transitions;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(transitions$$ExternalSyntheticLambda1, transitions);
        transitions.mHomeTransitionObserver = homeTransitionObserver;
        transitions.mFocusTransitionObserver = focusTransitionObserver;
        PerfettoTransitionTracer perfettoTransitionTracer = new PerfettoTransitionTracer();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        perfettoTransitionTracer.mActiveTraces = atomicInteger;
        PerfettoTransitionTracer$$ExternalSyntheticLambda1 perfettoTransitionTracer$$ExternalSyntheticLambda1 = new PerfettoTransitionTracer$$ExternalSyntheticLambda1(0);
        perfettoTransitionTracer$$ExternalSyntheticLambda1.f$0 = atomicInteger;
        VarHandle.storeStoreFence();
        PerfettoTransitionTracer$$ExternalSyntheticLambda1 perfettoTransitionTracer$$ExternalSyntheticLambda12 = new PerfettoTransitionTracer$$ExternalSyntheticLambda1(2);
        perfettoTransitionTracer$$ExternalSyntheticLambda12.f$0 = perfettoTransitionTracer;
        VarHandle.storeStoreFence();
        PerfettoTransitionTracer$$ExternalSyntheticLambda1 perfettoTransitionTracer$$ExternalSyntheticLambda13 = new PerfettoTransitionTracer$$ExternalSyntheticLambda1(1);
        perfettoTransitionTracer$$ExternalSyntheticLambda13.f$0 = atomicInteger;
        VarHandle.storeStoreFence();
        TransitionDataSource transitionDataSource = new TransitionDataSource(perfettoTransitionTracer$$ExternalSyntheticLambda1, perfettoTransitionTracer$$ExternalSyntheticLambda12, perfettoTransitionTracer$$ExternalSyntheticLambda13);
        perfettoTransitionTracer.mDataSource = transitionDataSource;
        perfettoTransitionTracer.mHandlerMapping = new HashMap();
        Producer.init(InitArguments.DEFAULTS);
        transitionDataSource.register(new DataSourceParams.Builder().setBufferExhaustedPolicy(2).build());
        VarHandle.storeStoreFence();
        transitions.mTransitionTracer = perfettoTransitionTracer;
        VarHandle.storeStoreFence();
        return transitions;
    }
}
