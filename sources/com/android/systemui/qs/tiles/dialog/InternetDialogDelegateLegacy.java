package com.android.systemui.qs.tiles.dialog;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import android.telephony.satellite.SatelliteManager;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Switch;
import android.widget.TextView;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.bluetooth.BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0;
import com.android.settingslib.mobile.MobileMappings;
import com.android.settingslib.wifi.WifiEnterpriseRestrictionUtils;
import com.android.systemui.accessibility.floatingmenu.AnnotationLinkSpan;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetOnSubscriptionChangedListener;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.wifitrackerlib.WifiEntry;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InternetDialogDelegateLegacy implements SystemUIDialog.Delegate, InternetDetailsContentController.InternetDialogCallback {
    public static final boolean DEBUG = Log.isLoggable("InternetDialog", 3);
    public final boolean mAboveStatusBar;
    protected InternetAdapter mAdapter;
    public Button mAirplaneModeButton;
    public TextView mAirplaneModeSummaryText;
    public AlertDialog mAlertDialog;
    public final Executor mBackgroundExecutor;
    public Drawable mBackgroundOn;
    public final boolean mCanChangeWifiState;
    public final boolean mCanConfigMobileData;
    protected boolean mCanConfigWifi;
    public StandaloneCoroutine mClickJob;
    public LinearLayout mConnectedWifListLayout;
    protected WifiEntry mConnectedWifiEntry;
    public ImageView mConnectedWifiIcon;
    public TextView mConnectedWifiSummaryText;
    public TextView mConnectedWifiTitleText;
    public final CoroutineScope mCoroutineScope;
    public int mDefaultDataSubId;
    public SystemUIDialog mDialog;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    protected View mDialogView;
    public View mDivider;
    public Button mDoneButton;
    public LinearLayout mEthernetLayout;
    public final Handler mHandler;
    protected boolean mHasMoreWifiEntries;
    public final InternetDetailsContentController mInternetDetailsContentController;
    public final InternetDialogManager mInternetDialogManager;
    public TextView mInternetDialogSubTitle;
    public TextView mInternetDialogTitle;
    public boolean mIsProgressBarVisible;
    public final KeyguardStateController mKeyguard;
    LifecycleOwner mLifecycleOwner;
    public LifecycleRegistry mLifecycleRegistry;
    public Switch mMobileDataToggle;
    public LinearLayout mMobileNetworkLayout;
    public TextView mMobileSummaryText;
    public TextView mMobileTitleText;
    public View mMobileToggleDivider;
    public ProgressBar mProgressBar;
    public LinearLayout mSecondaryMobileNetworkLayout;
    public LinearLayout mSeeAllLayout;
    public final ShadeDialogContextInteractorImpl mShadeDialogContextInteractor;
    protected Button mShareWifiButton;
    public ImageView mSignalIcon;
    public final SystemUIDialog.Factory mSystemUIDialogFactory;
    public LinearLayout mTurnWifiOnLayout;
    public final UiEventLogger mUiEventLogger;
    public Switch mWiFiToggle;
    protected int mWifiEntriesCount;
    public int mWifiNetworkHeight;
    public RecyclerView mWifiRecyclerView;
    public LinearLayout mWifiScanNotifyLayout;
    public TextView mWifiScanNotifyText;
    public ImageView mWifiSettingsIcon;
    public TextView mWifiToggleTitleText;
    public Drawable mBackgroundOff = null;
    MutableLiveData mDataInternetContent = new MutableLiveData();

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.dialog.InternetDialogDelegateLegacy$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements LifecycleOwner {
        public /* synthetic */ InternetDialogDelegateLegacy this$0;

        @Override // androidx.lifecycle.LifecycleOwner
        public final Lifecycle getLifecycle() {
            return this.this$0.mLifecycleRegistry;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class InternetContent {
        public CharSequence mInternetDialogTitleString = "";
        public CharSequence mInternetDialogSubTitle = "";
        public boolean mIsAirplaneModeEnabled = false;
        public boolean mHasEthernet = false;
        public boolean mShouldUpdateMobileNetwork = false;
        public boolean mActiveNetworkIsCellular = false;
        public boolean mIsCarrierNetworkActive = false;
        public boolean mIsWifiEnabled = false;
        public boolean mHasActiveSubIdOnDds = false;
        public boolean mIsDeviceLocked = false;
        public boolean mIsWifiScanEnabled = false;
        public int mActiveAutoSwitchNonDdsSubId = -1;
        public int mActiveDataSubId = -1;
        public int mCurrentSatelliteState = 0;
        public Drawable mDefaultSubSignalStrengthIcon = null;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public enum InternetDialogEvent implements UiEventLogger.UiEventEnum {
        INTERNET_DIALOG_SHOW(843),
        SHARE_WIFI_QS_BUTTON_CLICKED(1462);

        private final int mId;

        InternetDialogEvent(int i) {
            this.mId = i;
        }

        public final int getId() {
            return this.mId;
        }
    }

    public InternetDialogDelegateLegacy(Context context, InternetDialogManager internetDialogManager, InternetDetailsContentController internetDetailsContentController, boolean z, boolean z2, boolean z3, CoroutineScope coroutineScope, UiEventLogger uiEventLogger, DialogTransitionAnimator dialogTransitionAnimator, Handler handler, Executor executor, KeyguardStateController keyguardStateController, SystemUIDialog.Factory factory, ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl, ShadeModeInteractorImpl shadeModeInteractorImpl) {
        boolean z4;
        shadeModeInteractorImpl.isDualShade();
        this.mAboveStatusBar = z3;
        this.mSystemUIDialogFactory = factory;
        this.mShadeDialogContextInteractor = shadeDialogContextInteractorImpl;
        if (DEBUG) {
            Log.d("InternetDialog", "Init InternetDialog");
        }
        this.mHandler = handler;
        this.mBackgroundExecutor = executor;
        this.mInternetDialogManager = internetDialogManager;
        this.mInternetDetailsContentController = internetDetailsContentController;
        this.mDefaultDataSubId = SubscriptionManager.getDefaultDataSubscriptionId();
        this.mCanConfigMobileData = z;
        this.mCanConfigWifi = z2;
        if (WifiEnterpriseRestrictionUtils.hasUserRestrictionFromT(context, "no_change_wifi_state")) {
            Log.w("WifiEntResUtils", "WI-FI state isn't allowed to change due to user restriction.");
            z4 = false;
        } else {
            z4 = true;
        }
        this.mCanChangeWifiState = z4;
        this.mKeyguard = keyguardStateController;
        this.mCoroutineScope = coroutineScope;
        this.mUiEventLogger = uiEventLogger;
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        InternetAdapter internetAdapter = new InternetAdapter();
        internetAdapter.mMaxEntriesCount = 3;
        internetAdapter.mInternetDetailsContentController = internetDetailsContentController;
        internetAdapter.mCoroutineScope = coroutineScope;
        internetAdapter.mIsInDetailsView = Boolean.FALSE;
        VarHandle.storeStoreFence();
        this.mAdapter = internetAdapter;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        SystemUIDialog systemUIDialogCreate = this.mSystemUIDialogFactory.create(this.mShadeDialogContextInteractor.getContext(), this);
        if (!this.mAboveStatusBar) {
            systemUIDialogCreate.getWindow().setType(2038);
        }
        SystemUIDialog systemUIDialog = this.mDialog;
        if (systemUIDialog != null) {
            systemUIDialog.dismiss();
        }
        this.mDialog = systemUIDialogCreate;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLifecycleOwner = anonymousClass1;
        this.mLifecycleRegistry = new LifecycleRegistry(anonymousClass1, true);
        return systemUIDialogCreate;
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void dismissDialog() {
        if (DEBUG) {
            Log.d("InternetDialog", "dismissDialog");
        }
        this.mInternetDialogManager.destroyDialog();
        SystemUIDialog systemUIDialog = this.mDialog;
        if (systemUIDialog != null) {
            systemUIDialog.dismiss();
            this.mDialog = null;
        }
    }

    public int getWifiListMaxCount() {
        int i = this.mEthernetLayout.getVisibility() == 0 ? 3 : 4;
        if (this.mMobileNetworkLayout.getVisibility() == 0) {
            i--;
        }
        int i2 = i <= 3 ? i : 3;
        return this.mConnectedWifListLayout.getVisibility() == 0 ? i2 - 1 : i2;
    }

    public void hideWifiViews() {
        setProgressBarVisible(false);
        this.mTurnWifiOnLayout.setVisibility(8);
        this.mConnectedWifListLayout.setVisibility(8);
        this.mWifiRecyclerView.setVisibility(8);
        this.mSeeAllLayout.setVisibility(8);
        this.mShareWifiButton.setVisibility(8);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onAccessPointsChanged(List list, WifiEntry wifiEntry, boolean z) {
        InternetDetailsContentController internetDetailsContentController = this.mInternetDetailsContentController;
        boolean z2 = false;
        boolean z3 = this.mMobileNetworkLayout.getVisibility() == 0 && internetDetailsContentController.isAirplaneModeEnabled();
        boolean zEquals = Objects.equals(wifiEntry, this.mConnectedWifiEntry);
        boolean z4 = !zEquals;
        if (!zEquals && wifiEntry != null && internetDetailsContentController.getConfiguratorQrCodeGeneratorIntentOrNull(wifiEntry) != null) {
            z2 = true;
        }
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda0 internetDialogDelegateLegacy$$ExternalSyntheticLambda0 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda0();
        internetDialogDelegateLegacy$$ExternalSyntheticLambda0.f$0 = this;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda0.f$1 = wifiEntry;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda0.f$2 = list;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda0.f$3 = z;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda0.f$4 = z3;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda0.f$5 = z4;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda0.f$6 = z2;
        VarHandle.storeStoreFence();
        this.mHandler.post(internetDialogDelegateLegacy$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onCapabilitiesChanged() {
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onCarrierNetworkChange() {
        updateDialog(true);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onCreate(Dialog dialog, Bundle bundle) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        InternetDetailsContentController internetDetailsContentController = this.mInternetDetailsContentController;
        if (DEBUG) {
            Log.d("InternetDialog", "onCreate");
        }
        Context context = systemUIDialog.getContext();
        this.mUiEventLogger.log(InternetDialogEvent.INTERNET_DIALOG_SHOW);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.internet_connectivity_dialog, (ViewGroup) null);
        this.mDialogView = viewInflate;
        viewInflate.setAccessibilityPaneTitle(context.getText(R.string.accessibility_desc_quick_settings));
        Window window = systemUIDialog.getWindow();
        window.setContentView(this.mDialogView);
        window.setWindowAnimations(R.style.Animation_InternetDialog);
        this.mWifiNetworkHeight = context.getResources().getDimensionPixelSize(R.dimen.internet_dialog_wifi_network_height);
        this.mLifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
        MutableLiveData mutableLiveData = this.mDataInternetContent;
        LifecycleOwner lifecycleOwner = this.mLifecycleOwner;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda1 internetDialogDelegateLegacy$$ExternalSyntheticLambda1 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda1();
        internetDialogDelegateLegacy$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        mutableLiveData.observe(lifecycleOwner, internetDialogDelegateLegacy$$ExternalSyntheticLambda1);
        this.mInternetDialogTitle = (TextView) this.mDialogView.requireViewById(R.id.internet_dialog_title);
        this.mInternetDialogSubTitle = (TextView) this.mDialogView.requireViewById(R.id.internet_dialog_subtitle);
        this.mDivider = this.mDialogView.requireViewById(R.id.divider);
        this.mProgressBar = (ProgressBar) this.mDialogView.requireViewById(R.id.wifi_searching_progress);
        this.mEthernetLayout = (LinearLayout) this.mDialogView.requireViewById(R.id.ethernet_layout);
        this.mMobileNetworkLayout = (LinearLayout) this.mDialogView.requireViewById(R.id.mobile_network_layout);
        this.mTurnWifiOnLayout = (LinearLayout) this.mDialogView.requireViewById(R.id.turn_on_wifi_layout);
        this.mWifiToggleTitleText = (TextView) this.mDialogView.requireViewById(R.id.wifi_toggle_title);
        this.mWifiScanNotifyLayout = (LinearLayout) this.mDialogView.requireViewById(R.id.wifi_scan_notify_layout);
        this.mWifiScanNotifyText = (TextView) this.mDialogView.requireViewById(R.id.wifi_scan_notify_text);
        this.mConnectedWifListLayout = (LinearLayout) this.mDialogView.requireViewById(R.id.wifi_connected_layout);
        this.mConnectedWifiIcon = (ImageView) this.mDialogView.requireViewById(R.id.wifi_connected_icon);
        this.mConnectedWifiTitleText = (TextView) this.mDialogView.requireViewById(R.id.wifi_connected_title);
        this.mConnectedWifiSummaryText = (TextView) this.mDialogView.requireViewById(R.id.wifi_connected_summary);
        this.mWifiSettingsIcon = (ImageView) this.mDialogView.requireViewById(R.id.wifi_settings_icon);
        this.mWifiRecyclerView = (RecyclerView) this.mDialogView.requireViewById(R.id.wifi_list_layout);
        this.mSeeAllLayout = (LinearLayout) this.mDialogView.requireViewById(R.id.see_all_layout);
        this.mDoneButton = (Button) this.mDialogView.requireViewById(R.id.done_button);
        this.mShareWifiButton = (Button) this.mDialogView.requireViewById(R.id.share_wifi_button);
        this.mAirplaneModeButton = (Button) this.mDialogView.requireViewById(R.id.apm_button);
        this.mSignalIcon = (ImageView) this.mDialogView.requireViewById(R.id.signal_icon);
        this.mMobileTitleText = (TextView) this.mDialogView.requireViewById(R.id.mobile_title);
        this.mMobileSummaryText = (TextView) this.mDialogView.requireViewById(R.id.mobile_summary);
        this.mAirplaneModeSummaryText = (TextView) this.mDialogView.requireViewById(R.id.airplane_mode_summary);
        this.mMobileToggleDivider = this.mDialogView.requireViewById(R.id.mobile_toggle_divider);
        this.mMobileDataToggle = (Switch) this.mDialogView.requireViewById(R.id.mobile_toggle);
        this.mWiFiToggle = (Switch) this.mDialogView.requireViewById(R.id.wifi_toggle);
        this.mBackgroundOn = context.getDrawable(R.drawable.settingslib_switch_bar_bg_on);
        TextView textView = this.mInternetDialogTitle;
        boolean zIsAirplaneModeEnabled = internetDetailsContentController.isAirplaneModeEnabled();
        boolean z = this.mCanConfigMobileData;
        textView.setText(zIsAirplaneModeEnabled ? internetDetailsContentController.mContext.getText(R.string.airplane_mode) : !z ? internetDetailsContentController.mContext.getText(R.string.quick_settings_wifi_label) : internetDetailsContentController.mContext.getText(R.string.quick_settings_internet_label));
        this.mInternetDialogTitle.setGravity(8388627);
        this.mBackgroundOff = context.getDrawable(R.drawable.internet_dialog_selected_effect);
        LinearLayout linearLayout = this.mMobileNetworkLayout;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda7 internetDialogDelegateLegacy$$ExternalSyntheticLambda7 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda7(i);
        internetDialogDelegateLegacy$$ExternalSyntheticLambda7.f$0 = this;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda7.f$1 = systemUIDialog;
        VarHandle.storeStoreFence();
        linearLayout.setOnClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda7);
        LinearLayout linearLayout2 = this.mMobileNetworkLayout;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda8 internetDialogDelegateLegacy$$ExternalSyntheticLambda8 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda8();
        internetDialogDelegateLegacy$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        linearLayout2.setOnLongClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda8);
        Switch r0 = this.mMobileDataToggle;
        int i = 1;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda7 internetDialogDelegateLegacy$$ExternalSyntheticLambda72 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda7(i);
        internetDialogDelegateLegacy$$ExternalSyntheticLambda72.f$0 = this;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda72.f$1 = systemUIDialog;
        VarHandle.storeStoreFence();
        r0.setOnClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda72);
        LinearLayout linearLayout3 = this.mConnectedWifListLayout;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda4 internetDialogDelegateLegacy$$ExternalSyntheticLambda4 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda4(i);
        internetDialogDelegateLegacy$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        linearLayout3.setOnClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda4);
        LinearLayout linearLayout4 = this.mSeeAllLayout;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda4 internetDialogDelegateLegacy$$ExternalSyntheticLambda42 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda4(3);
        internetDialogDelegateLegacy$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        linearLayout4.setOnClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda42);
        Switch r02 = this.mWiFiToggle;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda4 internetDialogDelegateLegacy$$ExternalSyntheticLambda43 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda4(4);
        internetDialogDelegateLegacy$$ExternalSyntheticLambda43.f$0 = this;
        VarHandle.storeStoreFence();
        r02.setOnClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda43);
        Button button = this.mDoneButton;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda13 internetDialogDelegateLegacy$$ExternalSyntheticLambda13 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda13(i);
        internetDialogDelegateLegacy$$ExternalSyntheticLambda13.f$0 = systemUIDialog;
        VarHandle.storeStoreFence();
        button.setOnClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda13);
        Button button2 = this.mShareWifiButton;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda4 internetDialogDelegateLegacy$$ExternalSyntheticLambda44 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda4(2);
        internetDialogDelegateLegacy$$ExternalSyntheticLambda44.f$0 = this;
        VarHandle.storeStoreFence();
        button2.setOnClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda44);
        Button button3 = this.mAirplaneModeButton;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda4 internetDialogDelegateLegacy$$ExternalSyntheticLambda45 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda4(5);
        internetDialogDelegateLegacy$$ExternalSyntheticLambda45.f$0 = this;
        VarHandle.storeStoreFence();
        button3.setOnClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda45);
        this.mTurnWifiOnLayout.setBackground(null);
        this.mAirplaneModeButton.setVisibility(internetDetailsContentController.isAirplaneModeEnabled() ? 0 : 8);
        this.mWifiRecyclerView.setLayoutManager(new LinearLayoutManager(1));
        this.mWifiRecyclerView.setAdapter(this.mAdapter);
        InternetContent internetContent = new InternetContent();
        internetContent.mInternetDialogTitleString = internetDetailsContentController.isAirplaneModeEnabled() ? internetDetailsContentController.mContext.getText(R.string.airplane_mode) : !z ? internetDetailsContentController.mContext.getText(R.string.quick_settings_wifi_label) : internetDetailsContentController.mContext.getText(R.string.quick_settings_internet_label);
        internetContent.mInternetDialogSubTitle = internetDetailsContentController.getSubtitleText(this.mIsProgressBarVisible);
        internetContent.mIsWifiEnabled = internetDetailsContentController.isWifiEnabled();
        internetContent.mIsDeviceLocked = internetDetailsContentController.isDeviceLocked();
        updateDialogUI(internetContent);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onDataConnectionStateChanged() {
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onDisplayInfoChanged() {
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onLost() {
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onRefreshCarrierInfo() {
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onSatelliteModemStateChanged() {
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onServiceStateChanged() {
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onSignalStrengthsChanged() {
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onSimStateChanged() {
        updateDialog(true);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onStart(Dialog dialog) {
        if (DEBUG) {
            Log.d("InternetDialog", "onStart");
        }
        this.mLifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
        InternetDetailsContentController internetDetailsContentController = this.mInternetDetailsContentController;
        boolean z = this.mCanConfigWifi;
        AccessPointControllerImpl accessPointControllerImpl = internetDetailsContentController.mAccessPointController;
        boolean z2 = InternetDetailsContentController.DEBUG;
        if (z2) {
            Log.d("InternetDetailsContentController", "onStart");
        }
        internetDetailsContentController.mCallback = this;
        internetDetailsContentController.mKeyguardUpdateMonitor.registerCallback(internetDetailsContentController.mKeyguardUpdateCallback);
        if (!accessPointControllerImpl.mCallbacks.contains(internetDetailsContentController)) {
            if (AccessPointControllerImpl.DEBUG) {
                Log.d("AccessPointController", "addCallback " + internetDetailsContentController);
            }
            accessPointControllerImpl.mCallbacks.add(internetDetailsContentController);
            int i = 1;
            if (accessPointControllerImpl.mCallbacks.size() == 1) {
                if (accessPointControllerImpl.mWifiPickerTrackerFactory.wifiManager != null) {
                    accessPointControllerImpl.mWifiPickerTracker.onStart();
                } else {
                    Executor executor = accessPointControllerImpl.mMainExecutor;
                    AccessPointControllerImpl$$ExternalSyntheticLambda0 accessPointControllerImpl$$ExternalSyntheticLambda0 = new AccessPointControllerImpl$$ExternalSyntheticLambda0(i);
                    accessPointControllerImpl$$ExternalSyntheticLambda0.f$0 = accessPointControllerImpl;
                    VarHandle.storeStoreFence();
                    executor.execute(accessPointControllerImpl$$ExternalSyntheticLambda0);
                }
            }
        }
        BroadcastDispatcher broadcastDispatcher = internetDetailsContentController.mBroadcastDispatcher;
        InternetDetailsContentController.AnonymousClass3 anonymousClass3 = internetDetailsContentController.mConnectionStateReceiver;
        IntentFilter intentFilter = internetDetailsContentController.mConnectionStateFilter;
        Executor executor2 = internetDetailsContentController.mExecutor;
        broadcastDispatcher.getClass();
        BroadcastDispatcher.registerReceiver$default(broadcastDispatcher, anonymousClass3, intentFilter, executor2, null, 0, 56);
        internetDetailsContentController.mOnSubscriptionsChangedListener = internetDetailsContentController.new InternetOnSubscriptionChangedListener();
        internetDetailsContentController.refreshHasActiveSubIdOnDds();
        internetDetailsContentController.mSubscriptionManager.addOnSubscriptionsChangedListener(internetDetailsContentController.mExecutor, internetDetailsContentController.mOnSubscriptionsChangedListener);
        internetDetailsContentController.mDefaultDataSubId = SubscriptionManager.getDefaultDataSubscriptionId();
        if (z2) {
            BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0.m(new StringBuilder("Init, SubId: "), internetDetailsContentController.mDefaultDataSubId, "InternetDetailsContentController");
        }
        internetDetailsContentController.mConfig = MobileMappings.Config.readConfig(internetDetailsContentController.mContext);
        internetDetailsContentController.mTelephonyManager = internetDetailsContentController.mTelephonyManager.createForSubscriptionId(internetDetailsContentController.mDefaultDataSubId);
        internetDetailsContentController.mSubIdTelephonyManagerMap.put(Integer.valueOf(internetDetailsContentController.mDefaultDataSubId), internetDetailsContentController.mTelephonyManager);
        internetDetailsContentController.registerInternetTelephonyCallback(internetDetailsContentController.mTelephonyManager, internetDetailsContentController.mDefaultDataSubId);
        internetDetailsContentController.mConnectivityManager.registerDefaultNetworkCallback(internetDetailsContentController.mConnectivityManagerNetworkCallback);
        internetDetailsContentController.mCanConfigWifi = z;
        if (z) {
            accessPointControllerImpl.scanForAccessPoints();
        }
        SatelliteManager satelliteManager = internetDetailsContentController.mSatelliteManager;
        if (satelliteManager != null) {
            try {
                satelliteManager.registerForModemStateChanged(internetDetailsContentController.mExecutor, internetDetailsContentController.mSatelliteModemStateCallback);
            } catch (IllegalStateException e) {
                Log.w("InternetDetailsContentController", "Unable to register callback for modem state changes : " + e);
            }
        }
        if (this.mCanConfigWifi) {
            return;
        }
        hideWifiViews();
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onStop(Dialog dialog) {
        if (DEBUG) {
            Log.d("InternetDialog", "onStop");
        }
        this.mLifecycleRegistry.setCurrentState(Lifecycle.State.DESTROYED);
        this.mMobileNetworkLayout.setOnClickListener(null);
        this.mMobileNetworkLayout.setOnLongClickListener(null);
        this.mMobileDataToggle.setOnClickListener(null);
        this.mConnectedWifListLayout.setOnClickListener(null);
        LinearLayout linearLayout = this.mSecondaryMobileNetworkLayout;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(null);
        }
        this.mSeeAllLayout.setOnClickListener(null);
        this.mWiFiToggle.setOnCheckedChangeListener(null);
        this.mDoneButton.setOnClickListener(null);
        this.mShareWifiButton.setOnClickListener(null);
        this.mAirplaneModeButton.setOnClickListener(null);
        InternetDetailsContentController internetDetailsContentController = this.mInternetDetailsContentController;
        boolean z = InternetDetailsContentController.DEBUG;
        if (z) {
            internetDetailsContentController.getClass();
            Log.d("InternetDetailsContentController", "onStop");
        }
        internetDetailsContentController.mBroadcastDispatcher.unregisterReceiver(internetDetailsContentController.mConnectionStateReceiver);
        for (TelephonyManager telephonyManager : internetDetailsContentController.mSubIdTelephonyManagerMap.values()) {
            TelephonyCallback telephonyCallback = (TelephonyCallback) internetDetailsContentController.mSubIdTelephonyCallbackMap.get(Integer.valueOf(telephonyManager.getSubscriptionId()));
            if (telephonyCallback != null) {
                telephonyManager.unregisterTelephonyCallback(telephonyCallback);
            } else if (z) {
                Log.e("InternetDetailsContentController", "Unexpected null telephony call back for Sub " + telephonyManager.getSubscriptionId());
            }
        }
        internetDetailsContentController.mSubIdTelephonyManagerMap.clear();
        internetDetailsContentController.mSubIdTelephonyCallbackMap.clear();
        internetDetailsContentController.mSubIdTelephonyDisplayInfoMap.clear();
        internetDetailsContentController.mSubscriptionManager.removeOnSubscriptionsChangedListener(internetDetailsContentController.mOnSubscriptionsChangedListener);
        AccessPointControllerImpl accessPointControllerImpl = internetDetailsContentController.mAccessPointController;
        accessPointControllerImpl.getClass();
        if (AccessPointControllerImpl.DEBUG) {
            Log.d("AccessPointController", "removeCallback " + internetDetailsContentController);
        }
        accessPointControllerImpl.mCallbacks.remove(internetDetailsContentController);
        if (accessPointControllerImpl.mCallbacks.isEmpty()) {
            if (accessPointControllerImpl.mWifiPickerTrackerFactory.wifiManager != null) {
                accessPointControllerImpl.mWifiPickerTracker.onStop();
            } else {
                Executor executor = accessPointControllerImpl.mMainExecutor;
                AccessPointControllerImpl$$ExternalSyntheticLambda0 accessPointControllerImpl$$ExternalSyntheticLambda0 = new AccessPointControllerImpl$$ExternalSyntheticLambda0(2);
                accessPointControllerImpl$$ExternalSyntheticLambda0.f$0 = accessPointControllerImpl;
                VarHandle.storeStoreFence();
                executor.execute(accessPointControllerImpl$$ExternalSyntheticLambda0);
            }
        }
        internetDetailsContentController.mKeyguardUpdateMonitor.removeCallback(internetDetailsContentController.mKeyguardUpdateCallback);
        internetDetailsContentController.mConnectivityManager.unregisterNetworkCallback(internetDetailsContentController.mConnectivityManagerNetworkCallback);
        InternetDetailsContentController.ConnectedWifiInternetMonitor connectedWifiInternetMonitor = internetDetailsContentController.mConnectedWifiInternetMonitor;
        WifiEntry wifiEntry = connectedWifiInternetMonitor.mWifiEntry;
        if (wifiEntry != null) {
            synchronized (wifiEntry) {
                wifiEntry.mListener = null;
            }
            connectedWifiInternetMonitor.mWifiEntry = null;
        }
        internetDetailsContentController.mCallback = null;
        SatelliteManager satelliteManager = internetDetailsContentController.mSatelliteManager;
        if (satelliteManager != null) {
            try {
                satelliteManager.unregisterForModemStateChanged(internetDetailsContentController.mSatelliteModemStateCallback);
            } catch (IllegalStateException e) {
                Log.w("InternetDetailsContentController", "Unable to unregister callback for modem state changes : " + e);
            }
        }
        this.mInternetDialogManager.destroyDialog();
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onSubscriptionsChanged(int i) {
        this.mDefaultDataSubId = i;
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onUserMobileDataStateChanged() {
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onWifiScan(boolean z) {
        setProgressBarVisible(z);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onWindowFocusChanged(Dialog dialog, boolean z) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        AlertDialog alertDialog = this.mAlertDialog;
        if (alertDialog == null || alertDialog.isShowing() || z || !systemUIDialog.isShowing()) {
            return;
        }
        systemUIDialog.dismiss();
    }

    public final void setProgressBarVisible(boolean z) {
        if (this.mIsProgressBarVisible == z) {
            return;
        }
        this.mIsProgressBarVisible = z;
        this.mProgressBar.setVisibility(z ? 0 : 8);
        this.mProgressBar.setIndeterminate(z);
        this.mDivider.setVisibility(z ? 8 : 0);
        this.mInternetDialogSubTitle.setText(this.mInternetDetailsContentController.getSubtitleText(this.mIsProgressBarVisible));
    }

    public final void updateDialog(boolean z) {
        Executor executor = this.mBackgroundExecutor;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda2 internetDialogDelegateLegacy$$ExternalSyntheticLambda2 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda2();
        internetDialogDelegateLegacy$$ExternalSyntheticLambda2.f$0 = this;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda2.f$1 = z;
        VarHandle.storeStoreFence();
        executor.execute(internetDialogDelegateLegacy$$ExternalSyntheticLambda2);
    }

    public final void updateDialogUI(InternetContent internetContent) {
        SystemUIDialog systemUIDialog;
        boolean z;
        InternetDetailsContentController internetDetailsContentController = this.mInternetDetailsContentController;
        boolean z2 = DEBUG;
        if (z2) {
            Log.d("InternetDialog", "updateDialog ");
        }
        this.mInternetDialogTitle.setText(internetContent.mInternetDialogTitleString);
        this.mInternetDialogSubTitle.setText(internetContent.mInternetDialogSubTitle);
        int i = 0;
        if (!internetContent.mIsWifiEnabled) {
            setProgressBarVisible(false);
        }
        this.mAirplaneModeButton.setVisibility(internetContent.mIsAirplaneModeEnabled ? 0 : 8);
        this.mEthernetLayout.setVisibility(internetContent.mHasEthernet ? 0 : 8);
        int i2 = 1;
        if (internetContent.mShouldUpdateMobileNetwork && (systemUIDialog = this.mDialog) != null) {
            Context context = systemUIDialog.getContext();
            boolean z3 = internetContent.mActiveNetworkIsCellular || internetContent.mIsCarrierNetworkActive;
            if (z2) {
                Log.d("InternetDialog", "setMobileDataLayout, isCarrierNetworkActive = " + internetContent.mIsCarrierNetworkActive);
            }
            if (this.mMobileTitleText.getText().isEmpty()) {
                this.mMobileNetworkLayout.setVisibility(8);
            }
            if ((internetContent.mHasActiveSubIdOnDds || (internetContent.mIsWifiEnabled && internetContent.mIsCarrierNetworkActive)) && (z = this.mCanConfigMobileData)) {
                this.mMobileNetworkLayout.setVisibility(0);
                if (internetContent.mCurrentSatelliteState > 0) {
                    this.mMobileTitleText.setText(R.string.satellite_network_title_text);
                    this.mMobileDataToggle.setVisibility(4);
                    this.mMobileToggleDivider.setVisibility(4);
                    this.mMobileSummaryText.setText("");
                    if (internetContent.mCurrentSatelliteState == 2) {
                        this.mMobileSummaryText.setText(R.string.mobile_data_connection_active);
                        this.mMobileSummaryText.setBreakStrategy(0);
                        this.mMobileSummaryText.setVisibility(0);
                    } else {
                        this.mMobileSummaryText.setVisibility(8);
                    }
                    Drawable drawable = context.getResources().getDrawable(internetContent.mCurrentSatelliteState > 1 ? R.drawable.ic_satellite_connected_2 : R.drawable.ic_satellite_not_connected);
                    drawable.setTint(context.getColor(R.color.connected_network_primary_color));
                    this.mSignalIcon.setImageDrawable(drawable);
                } else {
                    this.mMobileDataToggle.setChecked(internetDetailsContentController.mIsMobileDataEnabled);
                    this.mMobileTitleText.setText(internetDetailsContentController.getMobileNetworkTitle(this.mDefaultDataSubId));
                    int i3 = internetContent.mActiveDataSubId;
                    BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(i3, "setMobileDataLayout(), activeDataSubId: ", ", mDefaultDataSubId:"), this.mDefaultDataSubId, "InternetDialog");
                    boolean z4 = i3 != -1;
                    Executor executor = this.mBackgroundExecutor;
                    InternetDialogDelegateLegacy$$ExternalSyntheticLambda3 internetDialogDelegateLegacy$$ExternalSyntheticLambda3 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda3();
                    internetDialogDelegateLegacy$$ExternalSyntheticLambda3.f$0 = this;
                    internetDialogDelegateLegacy$$ExternalSyntheticLambda3.f$1 = z4;
                    internetDialogDelegateLegacy$$ExternalSyntheticLambda3.f$2 = i3;
                    VarHandle.storeStoreFence();
                    executor.execute(internetDialogDelegateLegacy$$ExternalSyntheticLambda3);
                    this.mSignalIcon.setImageDrawable(internetContent.mDefaultSubSignalStrengthIcon);
                    this.mMobileDataToggle.setVisibility(z ? 0 : 4);
                    this.mMobileToggleDivider.setVisibility(z ? 0 : 4);
                    this.mMobileToggleDivider.setBackgroundColor(context.getColor(z3 ? R.color.connected_network_primary_color : R.color.disconnected_network_primary_color));
                    int i4 = internetContent.mActiveAutoSwitchNonDdsSubId;
                    int i5 = i4 != -1 ? 0 : 8;
                    int i6 = z3 ? R.style.TextAppearance_InternetDialog_Secondary_Active : 2132018366;
                    if (i5 == 0) {
                        ViewStub viewStub = (ViewStub) this.mDialogView.findViewById(R.id.secondary_mobile_network_stub);
                        if (viewStub != null) {
                            viewStub.inflate();
                        }
                        LinearLayout linearLayout = (LinearLayout) this.mDialogView.findViewById(R.id.secondary_mobile_network_layout);
                        this.mSecondaryMobileNetworkLayout = linearLayout;
                        if (z) {
                            InternetDialogDelegateLegacy$$ExternalSyntheticLambda4 internetDialogDelegateLegacy$$ExternalSyntheticLambda4 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda4(i);
                            internetDialogDelegateLegacy$$ExternalSyntheticLambda4.f$0 = this;
                            VarHandle.storeStoreFence();
                            linearLayout.setOnClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda4);
                        }
                        this.mSecondaryMobileNetworkLayout.setBackground(this.mBackgroundOn);
                        TextView textView = (TextView) this.mDialogView.requireViewById(R.id.secondary_mobile_title);
                        textView.setText(internetDetailsContentController.getMobileNetworkTitle(i4));
                        textView.setTextAppearance(R.style.TextAppearance_InternetDialog_Active);
                        TextView textView2 = (TextView) this.mDialogView.requireViewById(R.id.secondary_mobile_summary);
                        Executor executor2 = this.mBackgroundExecutor;
                        InternetDialogDelegateLegacy$$ExternalSyntheticLambda5 internetDialogDelegateLegacy$$ExternalSyntheticLambda5 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda5(i);
                        internetDialogDelegateLegacy$$ExternalSyntheticLambda5.f$0 = this;
                        internetDialogDelegateLegacy$$ExternalSyntheticLambda5.f$1 = i4;
                        internetDialogDelegateLegacy$$ExternalSyntheticLambda5.f$2 = textView2;
                        VarHandle.storeStoreFence();
                        executor2.execute(internetDialogDelegateLegacy$$ExternalSyntheticLambda5);
                        ImageView imageView = (ImageView) this.mDialogView.requireViewById(R.id.secondary_signal_icon);
                        Executor executor3 = this.mBackgroundExecutor;
                        InternetDialogDelegateLegacy$$ExternalSyntheticLambda5 internetDialogDelegateLegacy$$ExternalSyntheticLambda52 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda5(i2);
                        internetDialogDelegateLegacy$$ExternalSyntheticLambda52.f$0 = this;
                        internetDialogDelegateLegacy$$ExternalSyntheticLambda52.f$1 = i4;
                        internetDialogDelegateLegacy$$ExternalSyntheticLambda52.f$2 = imageView;
                        VarHandle.storeStoreFence();
                        executor3.execute(internetDialogDelegateLegacy$$ExternalSyntheticLambda52);
                        ImageView imageView2 = (ImageView) this.mDialogView.requireViewById(R.id.secondary_settings_icon);
                        imageView2.setColorFilter(context.getColor(R.color.connected_network_primary_color));
                        imageView2.setVisibility(z ? 0 : 4);
                        this.mMobileNetworkLayout.setBackground(this.mBackgroundOff);
                        this.mMobileTitleText.setTextAppearance(R.style.TextAppearance_InternetDialog);
                        this.mMobileSummaryText.setTextAppearance(R.style.TextAppearance_InternetDialog_Secondary);
                        this.mSignalIcon.setColorFilter(context.getColor(R.color.connected_network_secondary_color));
                    } else {
                        this.mMobileNetworkLayout.setBackground(z3 ? this.mBackgroundOn : this.mBackgroundOff);
                        this.mMobileTitleText.setTextAppearance(z3 ? R.style.TextAppearance_InternetDialog_Active : 2132018364);
                        this.mMobileSummaryText.setTextAppearance(i6);
                    }
                    LinearLayout linearLayout2 = this.mSecondaryMobileNetworkLayout;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(i5);
                    }
                    if (internetContent.mIsAirplaneModeEnabled) {
                        this.mAirplaneModeSummaryText.setVisibility(0);
                        this.mAirplaneModeSummaryText.setText(context.getText(R.string.airplane_mode));
                        this.mAirplaneModeSummaryText.setTextAppearance(i6);
                    } else {
                        this.mAirplaneModeSummaryText.setVisibility(8);
                    }
                }
            } else {
                this.mMobileNetworkLayout.setVisibility(8);
                LinearLayout linearLayout3 = this.mSecondaryMobileNetworkLayout;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(8);
                }
            }
        }
        if (this.mCanConfigWifi) {
            boolean zIsChecked = this.mWiFiToggle.isChecked();
            boolean z5 = internetContent.mIsWifiEnabled;
            if (zIsChecked != z5) {
                this.mWiFiToggle.setChecked(z5);
            }
            if (internetContent.mIsDeviceLocked) {
                this.mWifiToggleTitleText.setTextAppearance(this.mConnectedWifiEntry != null ? R.style.TextAppearance_InternetDialog_Active : 2132018364);
            }
            Drawable drawable2 = null;
            this.mTurnWifiOnLayout.setBackground((!internetContent.mIsDeviceLocked || this.mConnectedWifiEntry == null) ? null : this.mBackgroundOn);
            if (!this.mCanChangeWifiState && this.mWiFiToggle.isEnabled()) {
                this.mWiFiToggle.setEnabled(false);
                this.mWifiToggleTitleText.setEnabled(false);
                TextView textView3 = (TextView) this.mDialogView.requireViewById(R.id.wifi_toggle_summary);
                textView3.setEnabled(false);
                textView3.setVisibility(0);
            }
            if (this.mDialog == null || !internetContent.mIsWifiEnabled || this.mConnectedWifiEntry == null || internetContent.mIsDeviceLocked) {
                this.mConnectedWifListLayout.setVisibility(8);
                this.mShareWifiButton.setVisibility(8);
            } else {
                this.mConnectedWifListLayout.setVisibility(0);
                this.mConnectedWifiTitleText.setText(this.mConnectedWifiEntry.getTitle());
                this.mConnectedWifiSummaryText.setText(this.mConnectedWifiEntry.getSummary(false));
                ImageView imageView3 = this.mConnectedWifiIcon;
                Drawable wifiDrawable = internetDetailsContentController.getWifiDrawable(this.mConnectedWifiEntry);
                if (wifiDrawable != null) {
                    wifiDrawable.setTint(internetDetailsContentController.mContext.getColor(R.color.connected_network_primary_color));
                    drawable2 = wifiDrawable;
                }
                imageView3.setImageDrawable(drawable2);
                this.mWifiSettingsIcon.setColorFilter(this.mDialog.getContext().getColor(R.color.connected_network_primary_color));
                LinearLayout linearLayout4 = this.mSecondaryMobileNetworkLayout;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(8);
                }
            }
            if (!internetContent.mIsWifiEnabled || internetContent.mIsDeviceLocked) {
                this.mWifiRecyclerView.setVisibility(8);
                this.mSeeAllLayout.setVisibility(8);
            } else {
                int wifiListMaxCount = getWifiListMaxCount();
                InternetAdapter internetAdapter = this.mAdapter;
                int i7 = internetAdapter.mWifiEntriesCount;
                if (i7 > wifiListMaxCount) {
                    this.mHasMoreWifiEntries = true;
                }
                if (wifiListMaxCount >= 0 && internetAdapter.mMaxEntriesCount != wifiListMaxCount) {
                    internetAdapter.mMaxEntriesCount = wifiListMaxCount;
                    if (i7 > wifiListMaxCount) {
                        internetAdapter.mWifiEntriesCount = wifiListMaxCount;
                        internetAdapter.notifyDataSetChanged();
                    }
                }
                int i8 = this.mWifiNetworkHeight * wifiListMaxCount;
                if (this.mWifiRecyclerView.getMinimumHeight() != i8) {
                    this.mWifiRecyclerView.setMinimumHeight(i8);
                }
                this.mWifiRecyclerView.setVisibility(0);
                this.mSeeAllLayout.setVisibility(this.mHasMoreWifiEntries ? 0 : 4);
            }
            if (this.mDialog == null || internetContent.mIsWifiEnabled || !internetContent.mIsWifiScanEnabled || internetContent.mIsDeviceLocked) {
                this.mWifiScanNotifyLayout.setVisibility(8);
                return;
            }
            if (TextUtils.isEmpty(this.mWifiScanNotifyText.getText())) {
                Objects.requireNonNull(internetDetailsContentController);
                InternetDialogDelegateLegacy$$ExternalSyntheticLambda13 internetDialogDelegateLegacy$$ExternalSyntheticLambda13 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda13(i2);
                internetDialogDelegateLegacy$$ExternalSyntheticLambda13.f$0 = internetDetailsContentController;
                VarHandle.storeStoreFence();
                this.mWifiScanNotifyText.setText(AnnotationLinkSpan.linkify(this.mDialog.getContext().getText(R.string.wifi_scan_notify_message), new AnnotationLinkSpan.LinkInfo(internetDialogDelegateLegacy$$ExternalSyntheticLambda13)));
                this.mWifiScanNotifyText.setMovementMethod(LinkMovementMethod.getInstance());
            }
            this.mWifiScanNotifyLayout.setVisibility(0);
        }
    }
}
