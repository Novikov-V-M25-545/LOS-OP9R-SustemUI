package com.android.systemui.assist;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.SearchManager;
import android.app.StatusBarManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.metrics.LogMaker;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.service.voice.VisualQueryAttentionResult;
import android.util.Log;
import android.view.WindowManager;
import com.android.internal.app.AssistUtils;
import com.android.internal.app.IVisualQueryDetectionAttentionListener;
import com.android.internal.app.IVisualQueryRecognitionStatusListener;
import com.android.internal.app.IVoiceInteractionSessionListener;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.assist.AssistDisclosure;
import com.android.systemui.assist.domain.interactor.AssistInteractor;
import com.android.systemui.assist.ui.DefaultUiController;
import com.android.systemui.dreams.conditions.AssistantAttentionCondition$visualQueryAttentionListener$1;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.shared.recents.ILauncherProxy;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.settings.SecureSettings;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.IntStream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AssistManager {
    public final ActivityManager mActivityManager;
    public final AssistDisclosure mAssistDisclosure;
    public final AssistLogger mAssistLogger;
    public int[] mAssistOverrideInvocationTypes;
    public final AssistUtils mAssistUtils;
    public final Handler mBgHandler;
    public final CommandQueue mCommandQueue;
    public final Context mContext;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public final DisplayTracker mDisplayTracker;
    public final AssistInteractor mInteractor;
    public final LauncherProxyService mLauncherProxyService;
    public final Optional mOptionalInvocationEffectEnabler;
    public final PhoneStateMonitor mPhoneStateMonitor;
    public final SecureSettings mSecureSettings;
    public final SelectedUserInteractor mSelectedUserInteractor;
    public final Lazy mSysUiState;
    public final DefaultUiController mUiController;
    public final UserTracker mUserTracker;
    public final List mVisualQueryAttentionListeners = new ArrayList();
    public final AnonymousClass1 mVisualQueryDetectionAttentionListener = new IVisualQueryDetectionAttentionListener.Stub() { // from class: com.android.systemui.assist.AssistManager.1
        public final void onAttentionGained(VisualQueryAttentionResult visualQueryAttentionResult) {
            AssistManager.m935$$Nest$mhandleVisualAttentionChanged(AssistManager.this, true);
        }

        public final void onAttentionLost(int i) {
            AssistManager.m935$$Nest$mhandleVisualAttentionChanged(AssistManager.this, false);
        }
    };

    /* JADX INFO: renamed from: com.android.systemui.assist.AssistManager$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements LauncherProxyService.LauncherProxyListener {
        public /* synthetic */ AssistManager this$0;

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onAssistantGestureCompletion(float f) {
            DefaultUiController defaultUiController = this.this$0.mUiController;
            defaultUiController.animateInvocationCompletion();
            defaultUiController.logInvocationProgressMetrics(1.0f, defaultUiController.mInvocationInProgress);
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onAssistantProgress(float f) {
            DefaultUiController defaultUiController = this.this$0.mUiController;
            boolean z = defaultUiController.mInvocationInProgress;
            if (f == 1.0f) {
                defaultUiController.animateInvocationCompletion();
            } else if (f == 0.0f) {
                defaultUiController.hide();
            } else {
                if (!z) {
                    if (!defaultUiController.mAttached) {
                        defaultUiController.mWindowManager.addView(defaultUiController.mRoot, defaultUiController.mLayoutParams);
                        defaultUiController.mAttached = true;
                    }
                    defaultUiController.mInvocationInProgress = true;
                }
                defaultUiController.setProgressInternal(f);
            }
            defaultUiController.mLastInvocationProgress = f;
            defaultUiController.logInvocationProgressMetrics(f, z);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.assist.AssistManager$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements Runnable {
        public /* synthetic */ AssistManager this$0;
        public /* synthetic */ Intent val$intent;
        public /* synthetic */ ActivityOptions val$opts;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.mContext.startActivityAsUser(this.val$intent, this.val$opts.toBundle(), ((UserTrackerImpl) this.this$0.mUserTracker).getUserHandle());
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.assist.AssistManager$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements Runnable {
        public /* synthetic */ AssistManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.mAssistUtils.onLockscreenShown();
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mhandleVisualAttentionChanged, reason: not valid java name */
    public static void m935$$Nest$mhandleVisualAttentionChanged(AssistManager assistManager, boolean z) {
        Consumer consumer;
        StatusBarManager statusBarManager = (StatusBarManager) assistManager.mContext.getSystemService(StatusBarManager.class);
        if (statusBarManager != null) {
            statusBarManager.setIconVisibility("assist_attention", z);
        }
        List list = assistManager.mVisualQueryAttentionListeners;
        if (z) {
            final int i = 0;
            consumer = new Consumer() { // from class: com.android.systemui.assist.AssistManager$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    AssistantAttentionCondition$visualQueryAttentionListener$1 assistantAttentionCondition$visualQueryAttentionListener$1 = (AssistantAttentionCondition$visualQueryAttentionListener$1) obj;
                    switch (i) {
                        case 0:
                            assistantAttentionCondition$visualQueryAttentionListener$1.this$0.updateCondition(true);
                            break;
                        default:
                            assistantAttentionCondition$visualQueryAttentionListener$1.this$0.updateCondition(false);
                            break;
                    }
                }
            };
        } else {
            final int i2 = 1;
            consumer = new Consumer() { // from class: com.android.systemui.assist.AssistManager$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    AssistantAttentionCondition$visualQueryAttentionListener$1 assistantAttentionCondition$visualQueryAttentionListener$1 = (AssistantAttentionCondition$visualQueryAttentionListener$1) obj;
                    switch (i2) {
                        case 0:
                            assistantAttentionCondition$visualQueryAttentionListener$1.this$0.updateCondition(true);
                            break;
                        default:
                            assistantAttentionCondition$visualQueryAttentionListener$1.this$0.updateCondition(false);
                            break;
                    }
                }
            };
        }
        ((ArrayList) list).forEach(consumer);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.systemui.assist.AssistManager$1] */
    public AssistManager(DeviceProvisionedController deviceProvisionedController, Context context, AssistUtils assistUtils, CommandQueue commandQueue, PhoneStateMonitor phoneStateMonitor, LauncherProxyService launcherProxyService, Lazy lazy, DefaultUiController defaultUiController, AssistLogger assistLogger, Handler handler, Handler handler2, UserTracker userTracker, DisplayTracker displayTracker, SecureSettings secureSettings, SelectedUserInteractor selectedUserInteractor, ActivityManager activityManager, AssistInteractor assistInteractor, WindowManager windowManager, Optional optional) {
        this.mContext = context;
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mCommandQueue = commandQueue;
        this.mAssistUtils = assistUtils;
        AssistDisclosure assistDisclosure = new AssistDisclosure();
        AssistDisclosure.AnonymousClass1 anonymousClass1 = new AssistDisclosure.AnonymousClass1();
        anonymousClass1.this$0 = assistDisclosure;
        VarHandle.storeStoreFence();
        assistDisclosure.mShowRunnable = anonymousClass1;
        assistDisclosure.mContext = context;
        assistDisclosure.mHandler = handler;
        assistDisclosure.mWm = windowManager;
        VarHandle.storeStoreFence();
        this.mAssistDisclosure = assistDisclosure;
        this.mLauncherProxyService = launcherProxyService;
        this.mPhoneStateMonitor = phoneStateMonitor;
        this.mAssistLogger = assistLogger;
        this.mUserTracker = userTracker;
        this.mDisplayTracker = displayTracker;
        this.mSecureSettings = secureSettings;
        this.mSelectedUserInteractor = selectedUserInteractor;
        this.mActivityManager = activityManager;
        this.mInteractor = assistInteractor;
        this.mBgHandler = handler2;
        this.mOptionalInvocationEffectEnabler = optional;
        assistUtils.registerVoiceInteractionSessionListener(new IVoiceInteractionSessionListener.Stub() { // from class: com.android.systemui.assist.AssistManager.3
            public final void onSetInvocationEffectEnabled(boolean z) {
                Optional optional2 = AssistManager.this.mOptionalInvocationEffectEnabler;
                AssistManager$3$$ExternalSyntheticLambda0 assistManager$3$$ExternalSyntheticLambda0 = new AssistManager$3$$ExternalSyntheticLambda0();
                assistManager$3$$ExternalSyntheticLambda0.f$0 = z;
                VarHandle.storeStoreFence();
                optional2.ifPresent(assistManager$3$$ExternalSyntheticLambda0);
            }

            public final void onSetUiHints(Bundle bundle) {
                if ("set_assist_gesture_constrained".equals(bundle.getString("action"))) {
                    SysUiState flag = ((SysUiState) AssistManager.this.mSysUiState.get()).setFlag(8192L, bundle.getBoolean("should_constrain", false));
                    AssistManager.this.mDisplayTracker.getClass();
                    ((SysUiStateImpl) flag).commitUpdate();
                }
            }

            public final void onVoiceSessionHidden() {
                AssistManager.this.mAssistLogger.reportAssistantSessionEvent(AssistantSessionEvent.ASSISTANT_SESSION_CLOSE);
            }

            public final void onVoiceSessionShown() {
                AssistManager.this.mAssistLogger.reportAssistantSessionEvent(AssistantSessionEvent.ASSISTANT_SESSION_UPDATE);
            }

            public final void onVoiceSessionWindowVisibilityChanged(boolean z) {
            }
        });
        if (context.getResources().getBoolean(R.bool.config_enableVisualQueryAttentionDetection)) {
            assistUtils.subscribeVisualQueryRecognitionStatus(new IVisualQueryRecognitionStatusListener.Stub() { // from class: com.android.systemui.assist.AssistManager.5
                public final void onStartPerceiving() {
                    AssistManager assistManager = AssistManager.this;
                    assistManager.mAssistUtils.enableVisualQueryDetection(assistManager.mVisualQueryDetectionAttentionListener);
                    StatusBarManager statusBarManager = (StatusBarManager) AssistManager.this.mContext.getSystemService(StatusBarManager.class);
                    if (statusBarManager != null) {
                        statusBarManager.setIcon("assist_attention", R.drawable.ic_assistant_attention_indicator, 0, "Attention Icon for Assistant");
                        statusBarManager.setIconVisibility("assist_attention", false);
                    }
                }

                public final void onStopPerceiving() {
                    AssistManager.m935$$Nest$mhandleVisualAttentionChanged(AssistManager.this, false);
                    AssistManager.this.mAssistUtils.disableVisualQueryDetection();
                    StatusBarManager statusBarManager = (StatusBarManager) AssistManager.this.mContext.getSystemService(StatusBarManager.class);
                    if (statusBarManager != null) {
                        statusBarManager.removeIcon("assist_attention");
                    }
                }
            });
        }
        this.mUiController = defaultUiController;
        this.mSysUiState = lazy;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        launcherProxyService.addCallback((LauncherProxyService.LauncherProxyListener) anonymousClass2);
    }

    public final void hideAssist() {
        this.mAssistUtils.hideCurrentSession();
    }

    public final boolean shouldOverrideAssist(int i) {
        int[] iArr = this.mAssistOverrideInvocationTypes;
        if (iArr == null) {
            return false;
        }
        IntStream intStreamStream = Arrays.stream(iArr);
        AssistManager$$ExternalSyntheticLambda2 assistManager$$ExternalSyntheticLambda2 = new AssistManager$$ExternalSyntheticLambda2();
        assistManager$$ExternalSyntheticLambda2.f$0 = i;
        VarHandle.storeStoreFence();
        return intStreamStream.anyMatch(assistManager$$ExternalSyntheticLambda2);
    }

    public final void startAssist(Bundle bundle) {
        Intent assistIntent;
        if (this.mActivityManager.getLockTaskModeState() == 1) {
            return;
        }
        if ((bundle == null || !bundle.containsKey("invocation_type")) ? false : shouldOverrideAssist(bundle.getInt("invocation_type"))) {
            try {
                ILauncherProxy iLauncherProxy = this.mLauncherProxyService.mLauncherProxy;
                if (iLauncherProxy == null) {
                    Log.w("AssistManager", "No LauncherProxyService to invoke assistant override");
                    return;
                }
                int i = bundle.getInt("invocation_type");
                ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
                Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                    parcelObtain.writeInt(i);
                    proxy.mRemote.transact(29, parcelObtain, null, 1);
                    return;
                } finally {
                    parcelObtain.recycle();
                }
            } catch (RemoteException e) {
                Log.w("AssistManager", "Unable to invoke assistant via LauncherProxyService override", e);
                return;
            }
        }
        ComponentName assistComponentForUser = this.mAssistUtils.getAssistComponentForUser(this.mSelectedUserInteractor.getSelectedUserId());
        if (assistComponentForUser == null) {
            return;
        }
        boolean zEquals = assistComponentForUser.equals(this.mAssistUtils.getActiveServiceComponentName());
        if (bundle == null) {
            bundle = new Bundle();
        }
        int i2 = bundle.getInt("invocation_type", 0);
        int phoneState = this.mPhoneStateMonitor.getPhoneState();
        bundle.putInt("invocation_phone_state", phoneState);
        bundle.putLong("invocation_time_ms", SystemClock.elapsedRealtime());
        this.mAssistLogger.reportAssistantInvocationEventFromLegacy(i2, true, assistComponentForUser, Integer.valueOf(phoneState));
        MetricsLogger.action(new LogMaker(1716).setType(1).setSubtype((phoneState << 4) | (i2 << 1)));
        this.mInteractor.repository._latestInvocationType.tryEmit(Integer.valueOf(i2));
        if (zEquals) {
            AssistManager$$ExternalSyntheticLambda3 assistManager$$ExternalSyntheticLambda3 = new AssistManager$$ExternalSyntheticLambda3();
            assistManager$$ExternalSyntheticLambda3.f$0 = this;
            assistManager$$ExternalSyntheticLambda3.f$1 = bundle;
            VarHandle.storeStoreFence();
            this.mBgHandler.post(assistManager$$ExternalSyntheticLambda3);
            return;
        }
        if (((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).deviceProvisioned.get()) {
            this.mCommandQueue.animateCollapsePanels(3, false);
            boolean z = this.mSecureSettings.getIntForUser(1, "assist_structure_enabled", -2) != 0;
            SearchManager searchManager = (SearchManager) this.mContext.getSystemService("search");
            if (searchManager == null || (assistIntent = searchManager.getAssistIntent(z)) == null) {
                return;
            }
            assistIntent.setComponent(assistComponentForUser);
            assistIntent.putExtras(bundle);
            if (z && AssistUtils.isDisclosureEnabled(this.mContext)) {
                AssistDisclosure assistDisclosure = this.mAssistDisclosure;
                Handler handler = assistDisclosure.mHandler;
                AssistDisclosure.AnonymousClass1 anonymousClass1 = assistDisclosure.mShowRunnable;
                handler.removeCallbacks(anonymousClass1);
                handler.post(anonymousClass1);
            }
            try {
                ActivityOptions activityOptionsMakeCustomAnimation = ActivityOptions.makeCustomAnimation(this.mContext, R.anim.search_launch_enter, R.anim.search_launch_exit);
                assistIntent.addFlags(268435456);
                AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                anonymousClass4.this$0 = this;
                anonymousClass4.val$intent = assistIntent;
                anonymousClass4.val$opts = activityOptionsMakeCustomAnimation;
                VarHandle.storeStoreFence();
                AsyncTask.execute(anonymousClass4);
            } catch (ActivityNotFoundException unused) {
                Log.w("AssistManager", "Activity not found for " + assistIntent.getAction());
            }
        }
    }
}
