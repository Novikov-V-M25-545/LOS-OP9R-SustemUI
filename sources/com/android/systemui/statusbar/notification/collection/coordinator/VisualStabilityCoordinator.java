package com.android.systemui.statusbar.notification.collection.coordinator;

import android.os.Handler;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.notification.VisibilityLocationProvider;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.ShadeListBuilder;
import com.android.systemui.statusbar.notification.collection.ShadeListBuilder$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager;
import com.android.systemui.statusbar.notification.collection.provider.OnReorderingAllowedListener;
import com.android.systemui.statusbar.notification.collection.provider.VisualStabilityProvider;
import com.android.systemui.statusbar.notification.domain.interactor.SeenNotificationsInteractor;
import com.android.systemui.statusbar.notification.headsup.AvalancheController;
import com.android.systemui.statusbar.notification.headsup.AvalancheController$logDroppedHunsInBackground$1;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl$$ExternalSyntheticLambda2;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.Assert;
import com.android.systemui.util.ListenerSet;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.ExecutorImpl.ExecutionToken;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.JavaAdapter;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VisualStabilityCoordinator implements Coordinator, Dumpable {
    protected static final long ALLOW_SECTION_CHANGE_TIMEOUT = 500;
    public final CommunalSceneInteractor mCommunalSceneInteractor;
    public final DelayableExecutor mDelayableExecutor;
    public boolean mFullyDozed;
    public final HeadsUpManagerImpl mHeadsUpRepository;
    public final JavaAdapter mJavaAdapter;
    public final AnonymousClass1 mKeyguardFadeAwayAnimationCallback;
    public final KeyguardStateController mKeyguardStateController;
    public final VisualStabilityCoordinatorLogger mLogger;
    public final DelayableExecutor mMainExecutor;
    public boolean mNotifPanelCollapsing;
    public boolean mNotifPanelLaunchingActivity;
    public final AnonymousClass2 mNotifStabilityManager;
    public final AnonymousClass3 mOnBeforeRenderListListener;
    public boolean mPanelExpanded;
    public boolean mPipelineRunAllowed;
    public boolean mPulsing;
    public boolean mReorderingAllowed;
    public final SeenNotificationsInteractor mSeenNotificationsInteractor;
    public final ShadeAnimationInteractor mShadeAnimationInteractor;
    public final ShadeInteractor mShadeInteractor;
    public final StatusBarStateController mStatusBarStateController;
    public final AnonymousClass4 mStatusBarStateControllerListener;
    public final VisibilityLocationProvider mVisibilityLocationProvider;
    public final VisualStabilityProvider mVisualStabilityProvider;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final AnonymousClass5 mWakefulnessObserver;
    public boolean mSleepy = true;
    public boolean mCommunalShowing = false;
    public boolean mLockscreenInGoneTransition = false;
    public Set mHeadsUpGroupKeys = new HashSet();
    public boolean mIsSuppressingPipelineRun = false;
    public boolean mIsSuppressingParentChange = false;
    public final Set mEntriesWithSuppressedSectionChange = new HashSet();
    public boolean mIsSuppressingEntryReorder = false;
    public final Map mEntriesThatCanChangeSection = new HashMap();
    public final Map mEntriesThatCanMoveFreely = new HashMap();

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ VisualStabilityCoordinator this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardFadingAwayChanged() {
            VisualStabilityCoordinator visualStabilityCoordinator = this.this$0;
            boolean z = ((KeyguardStateControllerImpl) visualStabilityCoordinator.mKeyguardStateController).mKeyguardFadingAway;
            if (z == visualStabilityCoordinator.mLockscreenInGoneTransition) {
                return;
            }
            visualStabilityCoordinator.mLockscreenInGoneTransition = z;
            visualStabilityCoordinator.updateAllowedStates(z, "lockscreenInGoneTransition", false);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements OnBeforeRenderListListener {
        public /* synthetic */ VisualStabilityCoordinator this$0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener
        public final void onBeforeRenderList$1(List list) {
            NotificationEntry notificationEntry;
            VisualStabilityCoordinator visualStabilityCoordinator = this.this$0;
            HashSet hashSet = new HashSet();
            for (int i = 0; i < list.size(); i++) {
                Object obj = list.get(i);
                if ((obj instanceof GroupEntry) && (notificationEntry = ((GroupEntry) obj).mSummary) != null) {
                    String str = notificationEntry.key;
                    if (visualStabilityCoordinator.mHeadsUpRepository.isHeadsUpEntry(str)) {
                        hashSet.add(str);
                    }
                }
            }
            visualStabilityCoordinator.setHeadsUpGroupKeys(hashSet);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements StatusBarStateController.StateListener {
        public /* synthetic */ VisualStabilityCoordinator this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozeAmountChanged(float f, float f2) {
            boolean z = f == 1.0f;
            VisualStabilityCoordinator visualStabilityCoordinator = this.this$0;
            visualStabilityCoordinator.mFullyDozed = z;
            visualStabilityCoordinator.updateAllowedStates(z, "fullyDozed", false);
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onExpandedChanged(boolean z) {
            VisualStabilityCoordinator visualStabilityCoordinator = this.this$0;
            visualStabilityCoordinator.mPanelExpanded = z;
            visualStabilityCoordinator.updateAllowedStates(z, "panelExpanded", false);
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onPulsingChanged(boolean z) {
            VisualStabilityCoordinator visualStabilityCoordinator = this.this$0;
            visualStabilityCoordinator.mPulsing = z;
            visualStabilityCoordinator.updateAllowedStates(z, "pulsing", false);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ VisualStabilityCoordinator this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            VisualStabilityCoordinator visualStabilityCoordinator = this.this$0;
            visualStabilityCoordinator.mSleepy = true;
            visualStabilityCoordinator.updateAllowedStates(true, "sleepy", false);
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedWakingUp() {
            VisualStabilityCoordinator visualStabilityCoordinator = this.this$0;
            visualStabilityCoordinator.mSleepy = false;
            visualStabilityCoordinator.updateAllowedStates(false, "sleepy", false);
        }
    }

    public VisualStabilityCoordinator(DelayableExecutor delayableExecutor, DelayableExecutor delayableExecutor2, DumpManager dumpManager, HeadsUpManagerImpl headsUpManagerImpl, ShadeAnimationInteractor shadeAnimationInteractor, JavaAdapter javaAdapter, SeenNotificationsInteractor seenNotificationsInteractor, StatusBarStateController statusBarStateController, VisibilityLocationProvider visibilityLocationProvider, VisualStabilityProvider visualStabilityProvider, WakefulnessLifecycle wakefulnessLifecycle, CommunalSceneInteractor communalSceneInteractor, ShadeInteractor shadeInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardStateController keyguardStateController, VisualStabilityCoordinatorLogger visualStabilityCoordinatorLogger) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardFadeAwayAnimationCallback = anonymousClass1;
        this.mNotifStabilityManager = new AnonymousClass2();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnBeforeRenderListListener = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarStateControllerListener = anonymousClass4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = anonymousClass5;
        this.mHeadsUpRepository = headsUpManagerImpl;
        this.mShadeAnimationInteractor = shadeAnimationInteractor;
        this.mJavaAdapter = javaAdapter;
        this.mSeenNotificationsInteractor = seenNotificationsInteractor;
        this.mVisibilityLocationProvider = visibilityLocationProvider;
        this.mVisualStabilityProvider = visualStabilityProvider;
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mStatusBarStateController = statusBarStateController;
        this.mDelayableExecutor = delayableExecutor;
        this.mMainExecutor = delayableExecutor2;
        this.mCommunalSceneInteractor = communalSceneInteractor;
        this.mShadeInteractor = shadeInteractor;
        this.mKeyguardStateController = keyguardStateController;
        this.mLogger = visualStabilityCoordinatorLogger;
        dumpManager.registerDumpable(this);
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        AnonymousClass5 anonymousClass5 = this.mWakefulnessObserver;
        WakefulnessLifecycle wakefulnessLifecycle = this.mWakefulnessLifecycle;
        wakefulnessLifecycle.addObserver(anonymousClass5);
        this.mSleepy = wakefulnessLifecycle.mWakefulness == 0;
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        this.mFullyDozed = statusBarStateController.getDozeAmount() == 1.0f;
        statusBarStateController.addCallback(this.mStatusBarStateControllerListener);
        this.mPulsing = statusBarStateController.isPulsing();
        ShadeAnimationInteractor shadeAnimationInteractor = this.mShadeAnimationInteractor;
        StateFlow stateFlowIsAnyCloseAnimationRunning = shadeAnimationInteractor.isAnyCloseAnimationRunning();
        VisualStabilityCoordinator$$ExternalSyntheticLambda3 visualStabilityCoordinator$$ExternalSyntheticLambda3 = new VisualStabilityCoordinator$$ExternalSyntheticLambda3(0);
        visualStabilityCoordinator$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapter javaAdapter = this.mJavaAdapter;
        javaAdapter.alwaysCollectFlow(stateFlowIsAnyCloseAnimationRunning, visualStabilityCoordinator$$ExternalSyntheticLambda3);
        ReadonlyStateFlow readonlyStateFlow = shadeAnimationInteractor.isLaunchingActivity;
        VisualStabilityCoordinator$$ExternalSyntheticLambda3 visualStabilityCoordinator$$ExternalSyntheticLambda32 = new VisualStabilityCoordinator$$ExternalSyntheticLambda3(1);
        visualStabilityCoordinator$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(readonlyStateFlow, visualStabilityCoordinator$$ExternalSyntheticLambda32);
        Flow flowAllOf = BooleanFlowOperators.allOf(this.mCommunalSceneInteractor.isIdleOnCommunal, BooleanFlowOperators.not(((ShadeInteractorImpl) this.mShadeInteractor).isAnyFullyExpanded));
        VisualStabilityCoordinator$$ExternalSyntheticLambda3 visualStabilityCoordinator$$ExternalSyntheticLambda33 = new VisualStabilityCoordinator$$ExternalSyntheticLambda3(2);
        visualStabilityCoordinator$$ExternalSyntheticLambda33.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(flowAllOf, visualStabilityCoordinator$$ExternalSyntheticLambda33);
        notifPipeline.addOnBeforeRenderListListener(this.mOnBeforeRenderListListener);
        ((KeyguardStateControllerImpl) this.mKeyguardStateController).addCallback(this.mKeyguardFadeAwayAnimationCallback);
        ShadeListBuilder shadeListBuilder = notifPipeline.mShadeListBuilder;
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mPipelineState.requireState();
        AnonymousClass2 anonymousClass2 = shadeListBuilder.mNotifStabilityManager;
        AnonymousClass2 anonymousClass22 = this.mNotifStabilityManager;
        if (anonymousClass2 != null) {
            throw new IllegalStateException("Attempting to set the NotifStabilityManager more than once. There should only be one visual stability manager. Manager is being set by " + shadeListBuilder.mNotifStabilityManager.mName + " and " + anonymousClass22.mName);
        }
        shadeListBuilder.mNotifStabilityManager = anonymousClass22;
        ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0 = new ShadeListBuilder$$ExternalSyntheticLambda0(2);
        shadeListBuilder$$ExternalSyntheticLambda0.f$0 = shadeListBuilder;
        VarHandle.storeStoreFence();
        anonymousClass22.mListener = shadeListBuilder$$ExternalSyntheticLambda0;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("pipelineRunAllowed: "), this.mPipelineRunAllowed, printWriter, "  notifPanelCollapsing: "), this.mNotifPanelCollapsing, printWriter, "  launchingNotifActivity: "), this.mNotifPanelLaunchingActivity, printWriter, "  lockscreenInGoneTransition: "), this.mLockscreenInGoneTransition, printWriter, "reorderingAllowed: "), this.mReorderingAllowed, printWriter, "  sleepy: "), this.mSleepy, printWriter, "  fullyDozed: "), this.mFullyDozed, printWriter, "  panelExpanded: "), this.mPanelExpanded, printWriter, "  pulsing: "), this.mPulsing, printWriter, "  communalShowing: "), this.mCommunalShowing, printWriter, "isSuppressingPipelineRun: "), this.mIsSuppressingPipelineRun, printWriter, "isSuppressingGroupChange: "), this.mIsSuppressingParentChange, printWriter, "isSuppressingEntryReorder: "), this.mIsSuppressingEntryReorder, printWriter, "headsUpGroupKeys: ");
        sbM.append(this.mHeadsUpGroupKeys.size());
        printWriter.println(sbM.toString());
        printWriter.println("entriesWithSuppressedSectionChange: " + ((HashSet) this.mEntriesWithSuppressedSectionChange).size());
        Iterator it = ((HashSet) this.mEntriesWithSuppressedSectionChange).iterator();
        while (it.hasNext()) {
            FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "  ", (String) it.next());
        }
        printWriter.println("entriesThatCanChangeSection: " + this.mEntriesThatCanChangeSection.size());
        Iterator it2 = this.mEntriesThatCanChangeSection.keySet().iterator();
        while (it2.hasNext()) {
            FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "  ", (String) it2.next());
        }
    }

    public final void maybeInvalidateList() {
        boolean z = this.mPipelineRunAllowed;
        AnonymousClass2 anonymousClass2 = this.mNotifStabilityManager;
        if (z && this.mIsSuppressingPipelineRun) {
            anonymousClass2.invalidateList("pipeline run suppression ended");
            return;
        }
        if (this.mReorderingAllowed) {
            if (this.mIsSuppressingParentChange || !this.mEntriesWithSuppressedSectionChange.isEmpty() || this.mIsSuppressingEntryReorder) {
                StringBuilder sb = new StringBuilder("reorder suppression ended for group=");
                sb.append(this.mIsSuppressingParentChange);
                sb.append(" section=");
                sb.append(!this.mEntriesWithSuppressedSectionChange.isEmpty());
                sb.append(" sort=");
                sb.append(this.mIsSuppressingEntryReorder);
                anonymousClass2.invalidateList(sb.toString());
            }
        }
    }

    public void setHeadsUpGroupKeys(Set set) {
        boolean z;
        if (set == null) {
            set = new HashSet();
        }
        Iterator it = this.mHeadsUpGroupKeys.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            } else if (!set.contains((String) it.next())) {
                z = true;
                break;
            }
        }
        this.mHeadsUpGroupKeys = set;
        if (z) {
            updateAllowedStates(set.isEmpty(), "headsUpGroupEntryChange", true);
        }
    }

    public final void temporarilyAllowFreeMovement(NotificationEntry notificationEntry, long j) {
        String str = notificationEntry.key;
        Runnable runnable = (Runnable) this.mEntriesThatCanMoveFreely.get(str);
        boolean z = runnable != null;
        if (z) {
            runnable.run();
        }
        Map map = this.mEntriesThatCanMoveFreely;
        VisualStabilityCoordinator$$ExternalSyntheticLambda1 visualStabilityCoordinator$$ExternalSyntheticLambda1 = new VisualStabilityCoordinator$$ExternalSyntheticLambda1(1);
        visualStabilityCoordinator$$ExternalSyntheticLambda1.f$0 = this;
        visualStabilityCoordinator$$ExternalSyntheticLambda1.f$1 = str;
        VarHandle.storeStoreFence();
        long j2 = j + ALLOW_SECTION_CHANGE_TIMEOUT;
        DelayableExecutor delayableExecutor = this.mDelayableExecutor;
        delayableExecutor.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ExecutorImpl executorImpl = (ExecutorImpl) delayableExecutor;
        ExecutorImpl.ExecutionToken executionToken = executorImpl.new ExecutionToken(visualStabilityCoordinator$$ExternalSyntheticLambda1);
        executorImpl.mHandler.sendMessageAtTime(executorImpl.mHandler.obtainMessage(0, executionToken), timeUnit.toMillis(j2));
        map.put(str, executionToken);
        if (z) {
            return;
        }
        this.mNotifStabilityManager.invalidateList("temporarilyAllowFreeMovement");
    }

    public final void updateAllowedStates(boolean z, String str, boolean z2) {
        boolean z3 = this.mPipelineRunAllowed;
        boolean z4 = this.mReorderingAllowed;
        boolean z5 = (this.mNotifPanelCollapsing || this.mNotifPanelLaunchingActivity || this.mLockscreenInGoneTransition) ? false : true;
        this.mPipelineRunAllowed = z5;
        boolean z6 = ((this.mFullyDozed && this.mSleepy) || !this.mPanelExpanded || this.mCommunalShowing) && !this.mPulsing;
        this.mReorderingAllowed = z6;
        if (z3 != z5 || z4 != z6) {
            LogBuffer logBuffer = this.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("VisualStability", LogLevel.DEBUG, new VisualStabilityCoordinatorLogger$$ExternalSyntheticLambda0(), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.bool1 = z3;
            logMessageImpl.bool2 = z5;
            logMessageImpl.bool3 = z4;
            logMessageImpl.bool4 = z6;
            logMessageImpl.str1 = str;
            logMessageImpl.str2 = String.valueOf(z);
            logMessageImpl.str3 = String.valueOf(z2);
            logBuffer.commit(logMessageObtain);
        }
        if (z2) {
            VisualStabilityCoordinator$$ExternalSyntheticLambda0 visualStabilityCoordinator$$ExternalSyntheticLambda0 = new VisualStabilityCoordinator$$ExternalSyntheticLambda0();
            visualStabilityCoordinator$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) this.mMainExecutor).execute(visualStabilityCoordinator$$ExternalSyntheticLambda0);
        } else {
            maybeInvalidateList();
        }
        boolean z7 = this.mReorderingAllowed;
        VisualStabilityProvider visualStabilityProvider = this.mVisualStabilityProvider;
        if (visualStabilityProvider.isReorderingAllowed != z7) {
            visualStabilityProvider.isReorderingAllowed = z7;
            if (z7) {
                ListenerSet listenerSet = visualStabilityProvider.allListeners;
                for (OnReorderingAllowedListener onReorderingAllowedListener : listenerSet.listeners) {
                    if (visualStabilityProvider.temporaryListeners.remove(onReorderingAllowedListener)) {
                        listenerSet.remove(onReorderingAllowedListener);
                    }
                    onReorderingAllowedListener.onReorderingAllowed();
                }
                return;
            }
            Iterator it = visualStabilityProvider.banListeners.listeners.iterator();
            while (it.hasNext()) {
                AvalancheController avalancheController = ((HeadsUpManagerImpl$$ExternalSyntheticLambda2) it.next()).f$0.mAvalancheController;
                if (avalancheController != null) {
                    int size = ((ArrayList) avalancheController.getWaitingKeys()).size();
                    Handler handler = avalancheController.bgHandler;
                    AvalancheController$logDroppedHunsInBackground$1 avalancheController$logDroppedHunsInBackground$1 = new AvalancheController$logDroppedHunsInBackground$1();
                    avalancheController$logDroppedHunsInBackground$1.$numDropped = size;
                    avalancheController$logDroppedHunsInBackground$1.this$0 = avalancheController;
                    VarHandle.storeStoreFence();
                    handler.post(avalancheController$logDroppedHunsInBackground$1);
                    avalancheController.nextList.clear();
                    avalancheController.nextMap.clear();
                    avalancheController.headsUpEntryShowing = null;
                    if (avalancheController.enableAtRuntime) {
                        avalancheController.enableAtRuntime = false;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends NotifStabilityManager {
        public AnonymousClass2() {
            super("VisualStabilityCoordinator");
        }

        public final boolean canMoveForHeadsUp(NotificationEntry notificationEntry) {
            VisualStabilityCoordinator visualStabilityCoordinator = VisualStabilityCoordinator.this;
            SeenNotificationsInteractor seenNotificationsInteractor = visualStabilityCoordinator.mSeenNotificationsInteractor;
            if (notificationEntry == null) {
                return false;
            }
            String str = notificationEntry.key;
            if (Intrinsics.areEqual(seenNotificationsInteractor.notificationListRepository.topUnseenNotificationKey.getValue(), str) || seenNotificationsInteractor.isTopOngoingNotification(notificationEntry) || visualStabilityCoordinator.mHeadsUpRepository.isHeadsUpEntry(str)) {
                return !visualStabilityCoordinator.mVisibilityLocationProvider.isInVisibleLocation(notificationEntry);
            }
            return false;
        }

        public final boolean canReorderNotificationEntry(NotificationEntry notificationEntry) {
            NotificationEntry notificationEntry2;
            if (notificationEntry != null) {
                VisualStabilityCoordinator visualStabilityCoordinator = VisualStabilityCoordinator.this;
                if (visualStabilityCoordinator.mReorderingAllowed) {
                    PipelineEntry pipelineEntry = notificationEntry.attachState.parent;
                    if (!((pipelineEntry == null || !(pipelineEntry instanceof GroupEntry) || (notificationEntry2 = ((GroupEntry) pipelineEntry).mSummary) == null) ? false : visualStabilityCoordinator.mHeadsUpRepository.isHeadsUpEntry(notificationEntry2.key))) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager
        public final boolean isEntryReorderingAllowed(PipelineEntry pipelineEntry) {
            ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
            NotificationEntry representativeEntry = listEntryAsListEntry == null ? null : listEntryAsListEntry.getRepresentativeEntry();
            if (isEveryChangeAllowed() || canReorderNotificationEntry(representativeEntry) || canMoveForHeadsUp(representativeEntry)) {
                return true;
            }
            return representativeEntry != null && VisualStabilityCoordinator.this.mEntriesThatCanMoveFreely.containsKey(representativeEntry.key);
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager
        public final boolean isEveryChangeAllowed() {
            VisualStabilityCoordinator visualStabilityCoordinator = VisualStabilityCoordinator.this;
            return visualStabilityCoordinator.mReorderingAllowed && visualStabilityCoordinator.mHeadsUpGroupKeys.isEmpty();
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean isGroupPruneAllowed(com.android.systemui.statusbar.notification.collection.GroupEntry r3) {
            /*
                r2 = this;
                boolean r0 = r2.isEveryChangeAllowed()
                com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator r2 = com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator.this
                if (r0 != 0) goto L1d
                boolean r0 = r2.mReorderingAllowed
                r1 = 0
                if (r0 == 0) goto L1e
                com.android.systemui.statusbar.notification.collection.NotificationEntry r3 = r3.mSummary
                if (r3 != 0) goto L13
                r3 = r1
                goto L1b
            L13:
                com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl r0 = r2.mHeadsUpRepository
                java.lang.String r3 = r3.key
                boolean r3 = r0.isHeadsUpEntry(r3)
            L1b:
                if (r3 != 0) goto L1e
            L1d:
                r1 = 1
            L1e:
                boolean r3 = r2.mIsSuppressingParentChange
                r0 = r1 ^ 1
                r3 = r3 | r0
                r2.mIsSuppressingParentChange = r3
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator.AnonymousClass2.isGroupPruneAllowed(com.android.systemui.statusbar.notification.collection.GroupEntry):boolean");
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager
        public final boolean isParentChangeAllowed(NotificationEntry notificationEntry) {
            boolean zIsEveryChangeAllowed = isEveryChangeAllowed();
            VisualStabilityCoordinator visualStabilityCoordinator = VisualStabilityCoordinator.this;
            boolean z = zIsEveryChangeAllowed || canReorderNotificationEntry(notificationEntry) || canMoveForHeadsUp(notificationEntry) || visualStabilityCoordinator.mEntriesThatCanMoveFreely.containsKey(notificationEntry.key);
            visualStabilityCoordinator.mIsSuppressingParentChange |= !z;
            return z;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager
        public final boolean isSectionChangeAllowed(NotificationEntry notificationEntry) {
            boolean zIsEveryChangeAllowed = isEveryChangeAllowed();
            VisualStabilityCoordinator visualStabilityCoordinator = VisualStabilityCoordinator.this;
            boolean z = zIsEveryChangeAllowed || canReorderNotificationEntry(notificationEntry) || canMoveForHeadsUp(notificationEntry) || visualStabilityCoordinator.mEntriesThatCanChangeSection.containsKey(notificationEntry.key) || visualStabilityCoordinator.mEntriesThatCanMoveFreely.containsKey(notificationEntry.key);
            if (!z) {
                visualStabilityCoordinator.mEntriesWithSuppressedSectionChange.add(notificationEntry.key);
            }
            return z;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager
        public final void onBeginRun$1() {
            VisualStabilityCoordinator visualStabilityCoordinator = VisualStabilityCoordinator.this;
            visualStabilityCoordinator.mIsSuppressingPipelineRun = false;
            visualStabilityCoordinator.mIsSuppressingParentChange = false;
            visualStabilityCoordinator.mEntriesWithSuppressedSectionChange.clear();
            visualStabilityCoordinator.mIsSuppressingEntryReorder = false;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager
        public final void onEntryReorderSuppressed() {
            VisualStabilityCoordinator.this.mIsSuppressingEntryReorder = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean isParentChangeAllowed(com.android.systemui.statusbar.notification.collection.GroupEntry r3) {
            /*
                r2 = this;
                boolean r0 = r2.isEveryChangeAllowed()
                com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator r2 = com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator.this
                if (r0 != 0) goto L1c
                r2.getClass()
                com.android.systemui.statusbar.notification.collection.NotificationEntry r3 = r3.mSummary
                r0 = 0
                if (r3 != 0) goto L12
                r3 = r0
                goto L1a
            L12:
                java.util.Map r1 = r2.mEntriesThatCanMoveFreely
                java.lang.String r3 = r3.key
                boolean r3 = r1.containsKey(r3)
            L1a:
                if (r3 == 0) goto L1d
            L1c:
                r0 = 1
            L1d:
                boolean r3 = r2.mIsSuppressingParentChange
                r1 = r0 ^ 1
                r3 = r3 | r1
                r2.mIsSuppressingParentChange = r3
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator.AnonymousClass2.isParentChangeAllowed(com.android.systemui.statusbar.notification.collection.GroupEntry):boolean");
        }
    }
}
