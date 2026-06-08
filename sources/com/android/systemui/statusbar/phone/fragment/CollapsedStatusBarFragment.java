package com.android.systemui.statusbar.phone.fragment;

import android.app.Fragment;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Trace;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.IndentingPrintWriter;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.animation.Animator;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dumpable;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.demomode.DemoMode;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.OperatorNameView;
import com.android.systemui.statusbar.OperatorNameViewController;
import com.android.systemui.statusbar.OperatorNameViewController$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.OperatorNameViewController$$ExternalSyntheticLambda2;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationControllerStore;
import com.android.systemui.statusbar.events.SystemStatusAnimationCallback;
import com.android.systemui.statusbar.events.SystemStatusAnimationSchedulerImpl;
import com.android.systemui.statusbar.layout.StatusBarBoundsProvider;
import com.android.systemui.statusbar.layout.StatusBarBoundsProvider$layoutListener$1;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerStatusBarViewBinder;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent$Startable$State;
import com.android.systemui.statusbar.phone.ui.DarkIconManager;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.util.SubscriptionManagerProxyImpl;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinder;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.StatusBarVisibilityChangeListener;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.statusbar.window.StatusBarWindowStateController;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.CarrierConfigTracker;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.settings.SecureSettings;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CollapsedStatusBarFragment extends Fragment implements CommandQueue.Callbacks, StatusBarStateController.StateListener, SystemStatusAnimationCallback, Dumpable {
    public SystemStatusAnimationSchedulerImpl mAnimationScheduler;
    public boolean mAnimationsEnabled;
    public List mBlockedIcons;
    public AnonymousClass2 mCarrierConfigCallback;
    public CarrierConfigTracker mCarrierConfigTracker;
    public CommandQueue mCommandQueue;
    public DarkIconManager mDarkIconManager;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass12 mDarkIconManagerFactory;
    public AnonymousClass3 mDefaultDataListener;
    public AnonymousClass4 mDemoModeCallback;
    public DemoModeController mDemoModeController;
    public DumpManager mDumpManager;
    public MultiSourceMinAlphaController mEndSideAlphaController;
    public LinearLayout mEndSideContent;
    public HomeStatusBarComponent mHomeStatusBarComponent;
    public DaggerReferenceGlobalRootComponent.HomeStatusBarComponentFactory mHomeStatusBarComponentFactory;
    public HomeStatusBarViewBinder mHomeStatusBarViewBinder;
    public HomeStatusBarViewModelImpl mHomeStatusBarViewModel;
    public HomeStatusBarViewModel.HomeStatusBarViewModelFactory mHomeStatusBarViewModelFactory;
    public KeyguardStateController mKeyguardStateController;
    public Executor mMainExecutor;
    public RepeatWhenAttachedKt$repeatWhenAttached$1 mNicBindingDisposable;
    public NotificationIconContainerStatusBarViewBinder mNicViewBinder;
    public NotificationIconContainer mNotificationIconAreaInner;
    public OperatorNameViewController mOperatorNameViewController;
    public OperatorNameViewController.Factory mOperatorNameViewControllerFactory;
    public SecureSettings mSecureSettings;
    public Map mStartableStates;
    public PhoneStatusBarView mStatusBar;
    public StatusBarConfigurationControllerStore mStatusBarConfigurationControllerStore;
    public StatusBarIconController mStatusBarIconController;
    public StatusBarStateController mStatusBarStateController;
    public AnonymousClass5 mStatusBarVisibilityChangeListener;
    public StatusBarWindowControllerStore mStatusBarWindowControllerStore;
    public StatusBarWindowStateController mStatusBarWindowStateController;
    public CollapsedStatusBarFragment$$ExternalSyntheticLambda0 mStatusBarWindowStateListener;
    public StatusBarSystemEventDefaultAnimator mSystemEventAnimator;
    public AnonymousClass6 mVolumeSettingObserver;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.fragment.CollapsedStatusBarFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class AnonymousClass1 {
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.fragment.CollapsedStatusBarFragment$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 {
        public /* synthetic */ CollapsedStatusBarFragment this$0;
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.fragment.CollapsedStatusBarFragment$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 {
        public /* synthetic */ CollapsedStatusBarFragment this$0;
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.fragment.CollapsedStatusBarFragment$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements DemoMode {
        public /* synthetic */ CollapsedStatusBarFragment this$0;

        @Override // com.android.systemui.demomode.DemoMode
        public final List demoCommands() {
            return List.of("notifications");
        }

        @Override // com.android.systemui.demomode.DemoModeCommandReceiver
        public final void dispatchDemoCommand(Bundle bundle, String str) {
            CollapsedStatusBarFragment collapsedStatusBarFragment = this.this$0;
            if (collapsedStatusBarFragment.mNotificationIconAreaInner == null) {
                return;
            }
            if ("false".equals(bundle.getString("visible"))) {
                collapsedStatusBarFragment.mNotificationIconAreaInner.setVisibility(4);
            } else {
                collapsedStatusBarFragment.mNotificationIconAreaInner.setVisibility(0);
            }
        }

        @Override // com.android.systemui.demomode.DemoModeCommandReceiver
        public final void onDemoModeFinished() {
            NotificationIconContainer notificationIconContainer = this.this$0.mNotificationIconAreaInner;
            if (notificationIconContainer == null) {
                return;
            }
            notificationIconContainer.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.fragment.CollapsedStatusBarFragment$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements StatusBarVisibilityChangeListener {
    }

    public void disableAnimationsForTesting() {
        this.mAnimationsEnabled = false;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("mHasPrimaryOngoingActivity=false");
        indentingPrintWriter.println("mHasSecondaryOngoingActivity=false");
        indentingPrintWriter.println("mAnimationsEnabled=" + this.mAnimationsEnabled);
        HomeStatusBarComponent homeStatusBarComponent = this.mHomeStatusBarComponent;
        if (homeStatusBarComponent == null) {
            indentingPrintWriter.println("StatusBarFragmentComponent is null");
            return;
        }
        Set<StatusBarBoundsProvider> startables = homeStatusBarComponent.getStartables();
        indentingPrintWriter.println("Startables: " + startables.size());
        indentingPrintWriter.increaseIndent();
        for (StatusBarBoundsProvider statusBarBoundsProvider : startables) {
            indentingPrintWriter.println(statusBarBoundsProvider + ", state: " + ((HomeStatusBarComponent$Startable$State) this.mStartableStates.getOrDefault(statusBarBoundsProvider, HomeStatusBarComponent$Startable$State.NONE)));
        }
        indentingPrintWriter.decreaseIndent();
    }

    public void enableAnimationsForTesting() {
        this.mAnimationsEnabled = true;
    }

    public List getBlockedIcons() {
        return this.mBlockedIcons;
    }

    public final String getDumpableName() {
        if (getContext().getDisplayId() == 0) {
            return "CollapsedStatusBarFragment";
        }
        return "CollapsedStatusBarFragment" + getContext().getDisplayId();
    }

    public final void initOperatorName() {
        if (this.mCarrierConfigTracker.getShowOperatorNameInStatusBarConfig(SubscriptionManager.getDefaultDataSubscriptionId())) {
            View viewFindViewById = this.mStatusBar.findViewById(R.id.operator_name);
            OperatorNameViewController.Factory factory = this.mOperatorNameViewControllerFactory;
            DarkIconDispatcher darkIconDispatcher = this.mHomeStatusBarComponent.getDarkIconDispatcher();
            TunerService tunerService = factory.mTunerService;
            TelephonyManager telephonyManager = factory.mTelephonyManager;
            KeyguardUpdateMonitor keyguardUpdateMonitor = factory.mKeyguardUpdateMonitor;
            CarrierConfigTracker carrierConfigTracker = factory.mCarrierConfigTracker;
            AirplaneModeInteractor airplaneModeInteractor = factory.mAirplaneModeInteractor;
            SubscriptionManagerProxyImpl subscriptionManagerProxyImpl = factory.mSubscriptionManagerProxy;
            JavaAdapter javaAdapter = factory.mJavaAdapter;
            OperatorNameViewController operatorNameViewController = new OperatorNameViewController((OperatorNameView) viewFindViewById);
            OperatorNameViewController$$ExternalSyntheticLambda1 operatorNameViewController$$ExternalSyntheticLambda1 = new OperatorNameViewController$$ExternalSyntheticLambda1();
            operatorNameViewController$$ExternalSyntheticLambda1.f$0 = operatorNameViewController;
            VarHandle.storeStoreFence();
            operatorNameViewController.mDarkReceiver = operatorNameViewController$$ExternalSyntheticLambda1;
            OperatorNameViewController$$ExternalSyntheticLambda2 operatorNameViewController$$ExternalSyntheticLambda2 = new OperatorNameViewController$$ExternalSyntheticLambda2();
            operatorNameViewController$$ExternalSyntheticLambda2.f$0 = operatorNameViewController;
            VarHandle.storeStoreFence();
            operatorNameViewController.mTunable = operatorNameViewController$$ExternalSyntheticLambda2;
            OperatorNameViewController.AnonymousClass1 anonymousClass1 = new OperatorNameViewController.AnonymousClass1();
            anonymousClass1.this$0 = operatorNameViewController;
            VarHandle.storeStoreFence();
            operatorNameViewController.mKeyguardUpdateMonitorCallback = anonymousClass1;
            operatorNameViewController.mDarkIconDispatcher = darkIconDispatcher;
            operatorNameViewController.mTunerService = tunerService;
            operatorNameViewController.mTelephonyManager = telephonyManager;
            operatorNameViewController.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
            operatorNameViewController.mCarrierConfigTracker = carrierConfigTracker;
            operatorNameViewController.mAirplaneModeInteractor = airplaneModeInteractor;
            operatorNameViewController.mSubscriptionManagerProxy = subscriptionManagerProxyImpl;
            operatorNameViewController.mJavaAdapter = javaAdapter;
            VarHandle.storeStoreFence();
            this.mOperatorNameViewController = operatorNameViewController;
            operatorNameViewController.init();
            boolean z = ((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing;
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        StatusBarWindowStateController statusBarWindowStateController = this.mStatusBarWindowStateController;
        statusBarWindowStateController.listeners.add(this.mStatusBarWindowStateListener);
        this.mDemoModeController.addCallback((DemoMode) this.mDemoModeCallback);
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.status_bar, viewGroup, false);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        StatusBarWindowStateController statusBarWindowStateController = this.mStatusBarWindowStateController;
        statusBarWindowStateController.listeners.remove(this.mStatusBarWindowStateListener);
        this.mDemoModeController.removeCallback((DemoMode) this.mDemoModeCallback);
    }

    @Override // android.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (this.mHomeStatusBarComponent == null) {
            return;
        }
        ((StatusBarIconControllerImpl) this.mStatusBarIconController).removeIconGroup(this.mDarkIconManager);
        CarrierConfigTracker carrierConfigTracker = this.mCarrierConfigTracker;
        ((ArraySet) carrierConfigTracker.mListeners).remove(this.mCarrierConfigCallback);
        CarrierConfigTracker carrierConfigTracker2 = this.mCarrierConfigTracker;
        ((ArraySet) carrierConfigTracker2.mDataListeners).remove(this.mDefaultDataListener);
        for (StatusBarBoundsProvider statusBarBoundsProvider : this.mHomeStatusBarComponent.getStartables()) {
            ((ArrayMap) this.mStartableStates).put(statusBarBoundsProvider, HomeStatusBarComponent$Startable$State.STOPPING);
            statusBarBoundsProvider.isStarted = false;
            View view = statusBarBoundsProvider.startSideContent;
            StatusBarBoundsProvider$layoutListener$1 statusBarBoundsProvider$layoutListener$1 = statusBarBoundsProvider.layoutListener;
            view.removeOnLayoutChangeListener(statusBarBoundsProvider$layoutListener$1);
            statusBarBoundsProvider.endSideContent.removeOnLayoutChangeListener(statusBarBoundsProvider$layoutListener$1);
            ((ArrayMap) this.mStartableStates).put(statusBarBoundsProvider, HomeStatusBarComponent$Startable$State.STOPPED);
        }
        this.mDumpManager.unregisterDumpable(getDumpableName());
        RepeatWhenAttachedKt$repeatWhenAttached$1 repeatWhenAttachedKt$repeatWhenAttached$1 = this.mNicBindingDisposable;
        if (repeatWhenAttachedKt$repeatWhenAttached$1 != null) {
            repeatWhenAttachedKt$repeatWhenAttached$1.dispose();
            this.mNicBindingDisposable = null;
        }
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        if (this.mHomeStatusBarComponent == null) {
            return;
        }
        this.mCommandQueue.removeCallback((CommandQueue.Callbacks) this);
        this.mStatusBarStateController.removeCallback(this);
        this.mAnimationScheduler.removeCallback(this);
        this.mSecureSettings.unregisterContentObserverSync(this.mVolumeSettingObserver);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.mHomeStatusBarComponent == null) {
            return;
        }
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) this);
        this.mStatusBarStateController.addCallback(this);
        this.mAnimationScheduler.addCallback(this);
        this.mSecureSettings.registerContentObserverForUserSync("status_bar_show_vibrate_icon", false, (ContentObserver) this.mVolumeSettingObserver, -1);
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        this.mStatusBar.saveHierarchyState(sparseArray);
        bundle.putSparseParcelableArray("panel_state", sparseArray);
    }

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public final Animator onSystemEventAnimationBegin() {
        return this.mSystemEventAnimator.onSystemEventAnimationBegin();
    }

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public final Animator onSystemEventAnimationFinish(boolean z) {
        return this.mSystemEventAnimator.onSystemEventAnimationFinish(z);
    }

    @Override // android.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        StatusBarWindowController statusBarWindowController;
        super.onViewCreated(view, bundle);
        this.mDumpManager.registerDumpable(getDumpableName(), this);
        int displayId = view.getContext().getDisplayId();
        StatusBarConfigurationController statusBarConfigurationController = (StatusBarConfigurationController) this.mStatusBarConfigurationControllerStore.forDisplay(displayId);
        if (statusBarConfigurationController == null || (statusBarWindowController = (StatusBarWindowController) this.mStatusBarWindowControllerStore.forDisplay(displayId)) == null) {
            return;
        }
        HomeStatusBarComponent homeStatusBarComponentCreate = this.mHomeStatusBarComponentFactory.create((PhoneStatusBarView) getView(), statusBarConfigurationController, statusBarWindowController);
        this.mHomeStatusBarComponent = homeStatusBarComponentCreate;
        ((DaggerReferenceGlobalRootComponent.HomeStatusBarComponentImpl) homeStatusBarComponentCreate).init();
        ((ArrayMap) this.mStartableStates).clear();
        for (StatusBarBoundsProvider statusBarBoundsProvider : this.mHomeStatusBarComponent.getStartables()) {
            ((ArrayMap) this.mStartableStates).put(statusBarBoundsProvider, HomeStatusBarComponent$Startable$State.STARTING);
            statusBarBoundsProvider.start();
            ((ArrayMap) this.mStartableStates).put(statusBarBoundsProvider, HomeStatusBarComponent$Startable$State.STARTED);
        }
        this.mStatusBar = (PhoneStatusBarView) view;
        if (bundle != null && bundle.containsKey("panel_state")) {
            this.mStatusBar.restoreHierarchyState(bundle.getSparseParcelableArray("panel_state"));
        }
        DarkIconManager darkIconManagerCreate = this.mDarkIconManagerFactory.create((LinearLayout) view.findViewById(R.id.statusIcons), StatusBarLocation.HOME, this.mHomeStatusBarComponent.getDarkIconDispatcher());
        this.mDarkIconManager = darkIconManagerCreate;
        darkIconManagerCreate.mShouldLog = true;
        updateBlockedIcons();
        ((StatusBarIconControllerImpl) this.mStatusBarIconController).addIconGroup(this.mDarkIconManager);
        this.mEndSideContent = (LinearLayout) this.mStatusBar.findViewById(R.id.status_bar_end_side_content);
        MultiSourceMinAlphaController multiSourceMinAlphaController = new MultiSourceMinAlphaController();
        multiSourceMinAlphaController.alphas = new LinkedHashMap();
        multiSourceMinAlphaController.animators = new LinkedHashMap();
        VarHandle.storeStoreFence();
        this.mEndSideAlphaController = multiSourceMinAlphaController;
        this.mStatusBar.findViewById(R.id.clock);
        this.mStatusBar.findViewById(R.id.ongoing_activity_chip_primary);
        this.mStatusBar.findViewById(R.id.ongoing_activity_chip_secondary);
        initOperatorName();
        Trace.beginSection("CollapsedStatusBarFragment#initNotifIconArea");
        ViewGroup viewGroup = (ViewGroup) this.mStatusBar.requireViewById(R.id.notification_icon_area);
        LayoutInflater.from(getContext()).inflate(R.layout.notification_icon_area, viewGroup, true);
        NotificationIconContainer notificationIconContainer = (NotificationIconContainer) viewGroup.requireViewById(R.id.notificationIcons);
        this.mNotificationIconAreaInner = notificationIconContainer;
        this.mNicBindingDisposable = this.mNicViewBinder.bindWhileAttached(notificationIconContainer, this.mHomeStatusBarComponent.getDisplayId());
        Trace.endSection();
        Resources resources = getResources();
        CollapsedStatusBarFragment$$ExternalSyntheticLambda1 collapsedStatusBarFragment$$ExternalSyntheticLambda1 = new CollapsedStatusBarFragment$$ExternalSyntheticLambda1(0);
        collapsedStatusBarFragment$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        CollapsedStatusBarFragment$$ExternalSyntheticLambda1 collapsedStatusBarFragment$$ExternalSyntheticLambda12 = new CollapsedStatusBarFragment$$ExternalSyntheticLambda1(1);
        collapsedStatusBarFragment$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSystemEventAnimator = new StatusBarSystemEventDefaultAnimator(resources, collapsedStatusBarFragment$$ExternalSyntheticLambda1, collapsedStatusBarFragment$$ExternalSyntheticLambda12, false);
        ((ArraySet) this.mCarrierConfigTracker.mListeners).add(this.mCarrierConfigCallback);
        ((ArraySet) this.mCarrierConfigTracker.mDataListeners).add(this.mDefaultDataListener);
        this.mHomeStatusBarViewModel = ((DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass5) this.mHomeStatusBarViewModelFactory).create();
        ((HomeStatusBarViewBinderImpl) this.mHomeStatusBarViewBinder).bind(view.getContext().getDisplayId(), this.mStatusBar, this.mHomeStatusBarViewModel, null, null, this.mStatusBarVisibilityChangeListener);
    }

    public void updateBlockedIcons() {
        this.mBlockedIcons.clear();
        List listAsList = Arrays.asList(getResources().getStringArray(R.array.config_collapsed_statusbar_icon_blocklist));
        String string = getString(android.R.string.time_picker_decrement_minute_button);
        boolean z = this.mSecureSettings.getIntForUser(0, "status_bar_show_vibrate_icon", -2) == 0;
        for (int i = 0; i < listAsList.size(); i++) {
            if (!((String) listAsList.get(i)).equals(string)) {
                this.mBlockedIcons.add((String) listAsList.get(i));
            } else if (z) {
                this.mBlockedIcons.add((String) listAsList.get(i));
            }
        }
        Executor executor = this.mMainExecutor;
        CollapsedStatusBarFragment$$ExternalSyntheticLambda3 collapsedStatusBarFragment$$ExternalSyntheticLambda3 = new CollapsedStatusBarFragment$$ExternalSyntheticLambda3();
        collapsedStatusBarFragment$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(collapsedStatusBarFragment$$ExternalSyntheticLambda3);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onCameraLaunchGestureDetected(int i) {
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozingChanged(boolean z) {
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void disable(int i, int i2, int i3, boolean z) {
    }
}
