package com.android.systemui.ambient.statusbar.ui;

import android.app.AlarmManager;
import android.content.res.Resources;
import android.text.format.DateFormat;
import android.view.View;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.dreams.DreamLogger;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.dreams.DreamOverlayStatusBarItemsProvider;
import com.android.systemui.dreams.DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0;
import com.android.systemui.privacy.PrivacyItemController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractorImpl;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import com.android.systemui.statusbar.policy.NextAlarmControllerImpl;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.statusbar.policy.ZenModeControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowStateController;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.time.DateFormatUtil;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.Executor;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AmbientStatusBarViewController extends ViewController {
    public AlarmManager mAlarmManager;
    public CommunalSceneInteractor mCommunalSceneInteractor;
    public boolean mCommunalVisible;
    public DateFormatUtil mDateFormatUtil;
    public Optional mDreamOverlayNotificationCountProvider;
    public DreamOverlayStateController.Callback mDreamOverlayStateCallback;
    public DreamOverlayStateController mDreamOverlayStateController;
    public boolean mEntryAnimationsFinished;
    public List mExtraStatusBarItems;
    public ArrayList mFlows;
    public boolean mIsAttached;
    public DreamLogger mLogger;
    public Executor mMainExecutor;
    public AmbientStatusBarViewController$$ExternalSyntheticLambda6 mNextAlarmCallback;
    public NextAlarmControllerImpl mNextAlarmController;
    public PrivacyItemController mPrivacyItemController;
    public PrivacyItemController.Callback mPrivacyItemControllerCallback;
    public Resources mResources;
    public AmbientStatusBarViewController$$ExternalSyntheticLambda5 mSensorCallback;
    public IndividualSensorPrivacyController mSensorPrivacyController;
    public DreamOverlayStatusBarItemsProvider mStatusBarItemsProvider;
    public AmbientStatusBarViewController$$ExternalSyntheticLambda7 mStatusBarItemsProviderCallback;
    public StatusBarWindowStateController mStatusBarWindowStateController;
    public AmbientStatusBarViewController$$ExternalSyntheticLambda8 mStatusBarWindowStateListener;
    public UserTracker mUserTracker;
    public WifiInteractorImpl mWifiInteractor;
    public AnonymousClass2 mZenModeCallback;
    public ZenModeController mZenModeController;

    /* JADX INFO: renamed from: com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DreamOverlayStateController.Callback {
        public /* synthetic */ AmbientStatusBarViewController this$0;

        @Override // com.android.systemui.dreams.DreamOverlayStateController.Callback
        public final void onStateChanged() {
            AmbientStatusBarViewController ambientStatusBarViewController = this.this$0;
            ambientStatusBarViewController.mEntryAnimationsFinished = ambientStatusBarViewController.mDreamOverlayStateController.containsState(4);
            ambientStatusBarViewController.updateVisibility();
            ambientStatusBarViewController.showIcon(6, R.string.assistant_attention_content_description, ambientStatusBarViewController.mDreamOverlayStateController.containsState(16));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ZenModeController.Callback {
        public /* synthetic */ AmbientStatusBarViewController this$0;

        @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
        public final void onZenChanged() {
            AmbientStatusBarViewController ambientStatusBarViewController = this.this$0;
            ambientStatusBarViewController.showIcon(5, R.string.priority_mode_dream_overlay_content_description, ((ZenModeControllerImpl) ambientStatusBarViewController.mZenModeController).mZenMode != 0);
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        StatusBarWindowStateController statusBarWindowStateController = this.mStatusBarWindowStateController;
        statusBarWindowStateController.listeners.add(this.mStatusBarWindowStateListener);
        this.mPrivacyItemController.addCallback(this.mPrivacyItemControllerCallback);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mIsAttached = true;
        ArrayList arrayList = this.mFlows;
        View view = this.mView;
        StateFlow stateFlow = this.mWifiInteractor.wifiNetwork;
        AmbientStatusBarViewController$$ExternalSyntheticLambda0 ambientStatusBarViewController$$ExternalSyntheticLambda0 = new AmbientStatusBarViewController$$ExternalSyntheticLambda0(true ? 1 : 0);
        ambientStatusBarViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        arrayList.add(JavaAdapterKt.collectFlow(view, stateFlow, ambientStatusBarViewController$$ExternalSyntheticLambda0));
        ArrayList arrayList2 = this.mFlows;
        View view2 = this.mView;
        ReadonlyStateFlow readonlyStateFlow = this.mCommunalSceneInteractor.isCommunalVisible;
        AmbientStatusBarViewController$$ExternalSyntheticLambda0 ambientStatusBarViewController$$ExternalSyntheticLambda02 = new AmbientStatusBarViewController$$ExternalSyntheticLambda0(2);
        ambientStatusBarViewController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        arrayList2.add(JavaAdapterKt.collectFlow(view2, readonlyStateFlow, ambientStatusBarViewController$$ExternalSyntheticLambda02));
        this.mNextAlarmController.addCallback(this.mNextAlarmCallback);
        updateAlarmStatusIcon();
        ((IndividualSensorPrivacyControllerImpl) this.mSensorPrivacyController).addCallback(this.mSensorCallback);
        IndividualSensorPrivacyControllerImpl individualSensorPrivacyControllerImpl = (IndividualSensorPrivacyControllerImpl) this.mSensorPrivacyController;
        boolean zIsSensorBlocked = individualSensorPrivacyControllerImpl.isSensorBlocked(1);
        int i = 3;
        showIcon(3, R.string.camera_blocked_dream_overlay_content_description, individualSensorPrivacyControllerImpl.isSensorBlocked(2));
        showIcon(4, R.string.microphone_blocked_dream_overlay_content_description, zIsSensorBlocked);
        ((ZenModeControllerImpl) this.mZenModeController).addCallback(this.mZenModeCallback);
        int i2 = 0;
        showIcon(5, R.string.priority_mode_dream_overlay_content_description, ((ZenModeControllerImpl) this.mZenModeController).mZenMode != 0);
        Optional optional = this.mDreamOverlayNotificationCountProvider;
        AmbientStatusBarViewController$$ExternalSyntheticLambda0 ambientStatusBarViewController$$ExternalSyntheticLambda03 = new AmbientStatusBarViewController$$ExternalSyntheticLambda0(i);
        ambientStatusBarViewController$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(ambientStatusBarViewController$$ExternalSyntheticLambda03);
        DreamOverlayStatusBarItemsProvider dreamOverlayStatusBarItemsProvider = this.mStatusBarItemsProvider;
        AmbientStatusBarViewController$$ExternalSyntheticLambda7 ambientStatusBarViewController$$ExternalSyntheticLambda7 = this.mStatusBarItemsProviderCallback;
        Executor executor = dreamOverlayStatusBarItemsProvider.mExecutor;
        DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0 dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0 = new DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0(i2);
        dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0.f$0 = dreamOverlayStatusBarItemsProvider;
        dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0.f$1 = ambientStatusBarViewController$$ExternalSyntheticLambda7;
        VarHandle.storeStoreFence();
        executor.execute(dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0);
        this.mDreamOverlayStateController.addCallback(this.mDreamOverlayStateCallback);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        ((ZenModeControllerImpl) this.mZenModeController).removeCallback(this.mZenModeCallback);
        ((IndividualSensorPrivacyControllerImpl) this.mSensorPrivacyController).removeCallback(this.mSensorCallback);
        this.mNextAlarmController.removeCallback(this.mNextAlarmCallback);
        Optional optional = this.mDreamOverlayNotificationCountProvider;
        AmbientStatusBarViewController$$ExternalSyntheticLambda0 ambientStatusBarViewController$$ExternalSyntheticLambda0 = new AmbientStatusBarViewController$$ExternalSyntheticLambda0(0);
        ambientStatusBarViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(ambientStatusBarViewController$$ExternalSyntheticLambda0);
        DreamOverlayStatusBarItemsProvider dreamOverlayStatusBarItemsProvider = this.mStatusBarItemsProvider;
        AmbientStatusBarViewController$$ExternalSyntheticLambda7 ambientStatusBarViewController$$ExternalSyntheticLambda7 = this.mStatusBarItemsProviderCallback;
        Executor executor = dreamOverlayStatusBarItemsProvider.mExecutor;
        DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0 dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0 = new DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0(1);
        dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0.f$0 = dreamOverlayStatusBarItemsProvider;
        dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0.f$1 = ambientStatusBarViewController$$ExternalSyntheticLambda7;
        VarHandle.storeStoreFence();
        executor.execute(dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0);
        ((AmbientStatusBarView) this.mView).mExtraSystemStatusViewGroup.removeAllViews();
        DreamOverlayStateController dreamOverlayStateController = this.mDreamOverlayStateController;
        dreamOverlayStateController.setDreamOverlayStatusBarVisible(false);
        dreamOverlayStateController.removeCallback(this.mDreamOverlayStateCallback);
        ArrayList arrayList = this.mFlows;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((DisposableHandle) obj).dispose();
        }
        this.mFlows.clear();
        this.mIsAttached = false;
    }

    public final void showIcon(int i, int i2, boolean z) {
        String string = this.mResources.getString(i2);
        Executor executor = this.mMainExecutor;
        AmbientStatusBarViewController$$ExternalSyntheticLambda4 ambientStatusBarViewController$$ExternalSyntheticLambda4 = new AmbientStatusBarViewController$$ExternalSyntheticLambda4();
        ambientStatusBarViewController$$ExternalSyntheticLambda4.f$0 = this;
        ambientStatusBarViewController$$ExternalSyntheticLambda4.f$1 = z;
        ambientStatusBarViewController$$ExternalSyntheticLambda4.f$2 = i;
        ambientStatusBarViewController$$ExternalSyntheticLambda4.f$3 = string;
        VarHandle.storeStoreFence();
        executor.execute(ambientStatusBarViewController$$ExternalSyntheticLambda4);
    }

    public final void updateAlarmStatusIcon() {
        String string;
        AlarmManager.AlarmClockInfo nextAlarmClock = this.mAlarmManager.getNextAlarmClock(((UserTrackerImpl) this.mUserTracker).getUserId());
        boolean z = nextAlarmClock != null && nextAlarmClock.getTriggerTime() > 0;
        if (z) {
            string = this.mResources.getString(R.string.accessibility_quick_settings_alarm, DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), this.mDateFormatUtil.is24HourFormat() ? "EHm" : "Ehma"), nextAlarmClock.getTriggerTime()).toString());
        } else {
            string = null;
        }
        Executor executor = this.mMainExecutor;
        AmbientStatusBarViewController$$ExternalSyntheticLambda4 ambientStatusBarViewController$$ExternalSyntheticLambda4 = new AmbientStatusBarViewController$$ExternalSyntheticLambda4();
        ambientStatusBarViewController$$ExternalSyntheticLambda4.f$0 = this;
        ambientStatusBarViewController$$ExternalSyntheticLambda4.f$1 = z;
        ambientStatusBarViewController$$ExternalSyntheticLambda4.f$2 = 2;
        ambientStatusBarViewController$$ExternalSyntheticLambda4.f$3 = string;
        VarHandle.storeStoreFence();
        executor.execute(ambientStatusBarViewController$$ExternalSyntheticLambda4);
    }

    public final void updateVisibility() {
        int visibility = ((AmbientStatusBarView) this.mView).getVisibility();
        DreamOverlayStateController dreamOverlayStateController = this.mDreamOverlayStateController;
        int i = ((dreamOverlayStateController.containsState(2) || this.mStatusBarWindowStateController.windowState == 0) && !this.mCommunalVisible) ? 4 : 0;
        if (visibility == i) {
            return;
        }
        ((AmbientStatusBarView) this.mView).setVisibility(i);
        dreamOverlayStateController.setDreamOverlayStatusBarVisible(i == 0);
    }

    public void updateWifiUnavailableStatusIcon(boolean z) {
        showIcon(1, R.string.wifi_unavailable_dream_overlay_content_description, !z);
    }
}
