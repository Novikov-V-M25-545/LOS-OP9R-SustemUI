package com.android.systemui.globalactions;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.Dialog;
import android.app.IActivityManager;
import android.app.KeyguardManager;
import android.app.trust.TrustManager;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.UserInfo;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.Trace;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.sysprop.TelephonyProperties;
import android.telecom.TelecomManager;
import android.util.Log;
import android.view.GestureDetector;
import android.view.IWindowManager;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.android.app.animation.Interpolators;
import com.android.internal.colorextraction.ColorExtractor;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.util.EmergencyAffordanceManager;
import com.android.internal.util.ScreenshotHelper;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.accessibility.extradim.ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.colorextraction.SysuiColorExtractor;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.controls.ui.ControlsActivity;
import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepositoryImpl;
import com.android.systemui.globalactions.domain.interactor.GlobalActionsInteractor;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.plugins.GlobalActions;
import com.android.systemui.plugins.GlobalActionsPanelPlugin;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.scrim.ScrimDrawable;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.shade.BaseShadeControllerImpl;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.topui.TopUiController;
import com.android.systemui.topui.TopUiControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.user.domain.interactor.UserLogoutInteractor;
import com.android.systemui.util.RingerModeLiveData;
import com.android.systemui.util.RingerModeTrackerImpl;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.GlobalSettingsImpl;
import com.android.systemui.util.settings.SecureSettings;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlinx.coroutines.flow.StateFlowImpl;
import lineageos.app.LineageGlobalActions;
import lineageos.hardware.LineageHardwareManager;
import lineageos.providers.LineageSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlobalActionsDialogLite implements DialogInterface.OnDismissListener, DialogInterface.OnShowListener, ConfigurationController.ConfigurationListener, GlobalActionsPanelPlugin.Callbacks, LifecycleOwner {
    public String[] mActions;
    public final ActivityStarter mActivityStarter;
    public MyAdapter mAdapter;
    public final AnonymousClass3 mAirplaneModeObserver;
    public AirplaneModeAction mAirplaneModeOn;
    public final AudioManager mAudioManager;
    public final Executor mBackgroundExecutor;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final AnonymousClass9 mBroadcastReceiver;
    public final ConfigurationController mConfigurationController;
    public final Context mContext;
    public final ControlsComponent mControlsComponent;
    protected ActionsDialogLite mDialog;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    public final Lazy mDisplayWindowPropertiesRepositoryLazy;
    public final EmergencyAffordanceManager mEmergencyAffordanceManager;
    public int mGlobalActionDialogTimeout;
    public final AnonymousClass3 mGlobalActionsTimeoutObserver;
    public final GlobalSettings mGlobalSettings;
    public final AnonymousClass2 mHandler;
    public final boolean mHasTelephonyCalling;
    public final boolean mHasVibrator;
    public final IActivityManager mIActivityManager;
    public final IWindowManager mIWindowManager;
    public final GlobalActionsInteractor mInteractor;
    public final boolean mIsTv;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final LightBarControllerImpl mLightBarController;
    public final LineageGlobalActions mLineageGlobalActions;
    public final LockPatternUtils mLockPatternUtils;
    public final UserLogoutInteractor mLogoutInteractor;
    public final Handler mMainHandler;
    public final MetricsLogger mMetricsLogger;
    public final UserTracker.Callback mOnUserSwitched;
    public int mOrientation;
    public MyUsersAdapter mOverflowAdapter;
    public MyUsersAdapter mPowerAdapter;
    public final PowerManager mPowerManager;
    public final Resources mResources;
    public MyRestartOptionsAdapter mRestartAdapter;
    public final RingerModeTrackerImpl mRingerModeTracker;
    public final ScreenshotHelper mScreenshotHelper;
    public final SecureSettings mSecureSettings;
    public final SelectedUserInteractor mSelectedUserInteractor;
    public final ShadeController mShadeController;
    public final boolean mShowSilentToggle;
    public Action mSilentModeAction;
    public int mSmallestScreenWidthDp;
    public final IStatusBarService mStatusBarService;
    public final StatusBarWindowControllerStore mStatusBarWindowControllerStore;
    public final SysuiColorExtractor mSysuiColorExtractor;
    public final TelecomManager mTelecomManager;
    public final TopUiController mTopUiController;
    public final TrustManager mTrustManager;
    public final UiEventLogger mUiEventLogger;
    public final UserManager mUserManager;
    public final UserTracker mUserTracker;
    public MyUsersAdapter mUsersAdapter;
    public final GlobalActions.GlobalActionsManager mWindowManagerFuncs;
    public final LifecycleRegistry mLifecycle = new LifecycleRegistry(this, true);
    protected final ArrayList mItems = new ArrayList();
    protected final ArrayList mOverflowItems = new ArrayList();
    protected final ArrayList mPowerItems = new ArrayList();
    protected final ArrayList mRestartItems = new ArrayList();
    protected final ArrayList mUsersItems = new ArrayList();
    public boolean mKeyguardShowing = false;
    public boolean mDeviceProvisioned = false;
    public ToggleState mAirplaneState = ToggleState.Off;
    public boolean mIsWaitingForEcmExit = false;
    public int mDialogPressDelay = 850;

    /* JADX INFO: renamed from: com.android.systemui.globalactions.GlobalActionsDialogLite$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ GlobalActionsDialogLite this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onBeforeUserSwitching() {
            GlobalActionsDialogLite globalActionsDialogLite = this.this$0;
            globalActionsDialogLite.mHandler.removeMessages(0);
            globalActionsDialogLite.mHandler.sendEmptyMessage(0);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.globalactions.GlobalActionsDialogLite$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends ContentObserver {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ GlobalActionsDialogLite this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass3(GlobalActionsDialogLite globalActionsDialogLite, Handler handler, int i) {
            super(handler);
            this.$r8$classId = i;
            this.this$0 = globalActionsDialogLite;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            switch (this.$r8$classId) {
                case 0:
                    GlobalActionsDialogLite globalActionsDialogLite = this.this$0;
                    globalActionsDialogLite.mLineageGlobalActions.getClass();
                    globalActionsDialogLite.mActions = LineageGlobalActions.getUserActionsArray();
                    break;
                case 1:
                    GlobalActionsDialogLite globalActionsDialogLite2 = this.this$0;
                    if (globalActionsDialogLite2.mAirplaneModeOn != null) {
                        ToggleState toggleState = globalActionsDialogLite2.mGlobalSettings.getInt(0, "airplane_mode_on") == 1 ? ToggleState.On : ToggleState.Off;
                        globalActionsDialogLite2.mAirplaneState = toggleState;
                        globalActionsDialogLite2.mAirplaneModeOn.mState = toggleState;
                        break;
                    }
                    break;
                default:
                    GlobalActionsDialogLite globalActionsDialogLite3 = this.this$0;
                    globalActionsDialogLite3.mGlobalActionDialogTimeout = globalActionsDialogLite3.mGlobalSettings.getInt(globalActionsDialogLite3.mContext.getResources().getInteger(R.integer.config_letterboxDefaultPositionForBookModeReachability), "global_actions_timeout_ms");
                    break;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(GlobalActionsDialogLite globalActionsDialogLite) {
            super(null);
            this.$r8$classId = 0;
            this.this$0 = globalActionsDialogLite;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.globalactions.GlobalActionsDialogLite$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 extends SinglePressAction {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ GlobalActionsDialogLite this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(GlobalActionsDialogLite globalActionsDialogLite, int i) {
            super(R.drawable.ic_signal_wifi_transient_animation, R.string.global_actions_airplane_mode_off_status);
            this.$r8$classId = i;
            switch (i) {
                case 1:
                    this.this$0 = globalActionsDialogLite;
                    super(R.drawable.ic_audio_notification_am_alpha, R.string.global_action_power_options);
                    break;
                case 2:
                    this.this$0 = globalActionsDialogLite;
                    super(R.drawable.ic_zen_mode_icon_beach, R.string.gpsNotifTicker);
                    break;
                case 3:
                    this.this$0 = globalActionsDialogLite;
                    super(com.android.wm.shell.R.drawable.controls_icon, com.android.wm.shell.R.string.quick_controls_title);
                    break;
                case 4:
                    this.this$0 = globalActionsDialogLite;
                    super(com.android.wm.shell.R.drawable.ic_global_actions_logout, R.string.global_action_silent_mode_on_status);
                    break;
                case 5:
                    this.this$0 = globalActionsDialogLite;
                    super(com.android.wm.shell.R.drawable.ic_lock_restart_bootloader, com.android.wm.shell.R.string.global_action_restart_bootloader);
                    break;
                case 6:
                    this.this$0 = globalActionsDialogLite;
                    super(com.android.wm.shell.R.drawable.ic_lock_restart_bootloader, com.android.wm.shell.R.string.global_action_restart_download);
                    break;
                case 7:
                    this.this$0 = globalActionsDialogLite;
                    super(com.android.wm.shell.R.drawable.ic_lock_restart_fastboot, com.android.wm.shell.R.string.global_action_restart_fastboot);
                    break;
                case 8:
                    this.this$0 = globalActionsDialogLite;
                    super(com.android.wm.shell.R.drawable.ic_lock_restart_recovery, com.android.wm.shell.R.string.global_action_restart_recovery);
                    break;
                default:
                    this.this$0 = globalActionsDialogLite;
                    break;
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            int i = this.$r8$classId;
            GlobalActionsDialogLite globalActionsDialogLite = this.this$0;
            switch (i) {
                case 0:
                    Intent intent = new Intent("android.settings.SETTINGS");
                    intent.addFlags(335544320);
                    globalActionsDialogLite.mContext.startActivity(intent);
                    break;
                case 1:
                    Intent intent2 = new Intent("android.intent.action.ASSIST");
                    intent2.addFlags(335544320);
                    globalActionsDialogLite.mContext.startActivity(intent2);
                    break;
                case 2:
                    Intent intent3 = new Intent("android.intent.action.VOICE_ASSIST");
                    intent3.addFlags(335544320);
                    globalActionsDialogLite.mContext.startActivity(intent3);
                    break;
                case 3:
                    globalActionsDialogLite.mContext.startActivity(new Intent(globalActionsDialogLite.mContext, (Class<?>) ControlsActivity.class).addFlags(335544320).putExtra("extra_animate", true));
                    break;
                case 4:
                    AnonymousClass2 anonymousClass2 = globalActionsDialogLite.mHandler;
                    GlobalActionsDialogLite$$ExternalSyntheticLambda0 globalActionsDialogLite$$ExternalSyntheticLambda0 = new GlobalActionsDialogLite$$ExternalSyntheticLambda0(3);
                    globalActionsDialogLite$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    anonymousClass2.postDelayed(globalActionsDialogLite$$ExternalSyntheticLambda0, globalActionsDialogLite.mDialogPressDelay);
                    break;
                case 5:
                    globalActionsDialogLite.mWindowManagerFuncs.reboot(false, "bootloader");
                    break;
                case 6:
                    globalActionsDialogLite.mWindowManagerFuncs.reboot(false, "download");
                    break;
                case 7:
                    globalActionsDialogLite.mWindowManagerFuncs.reboot(false, "fastboot");
                    break;
                default:
                    globalActionsDialogLite.mWindowManagerFuncs.reboot(false, "recovery");
                    break;
            }
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public boolean shouldShow() {
            switch (this.$r8$classId) {
                case 3:
                    return this.this$0.mControlsComponent.controlsListingController.isPresent();
                default:
                    return super.shouldShow();
            }
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            switch (this.$r8$classId) {
            }
            return true;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showDuringKeyguard() {
            switch (this.$r8$classId) {
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.globalactions.GlobalActionsDialogLite$8, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass8 extends SinglePressAction {
        public /* synthetic */ GlobalActionsDialogLite this$0;
        public /* synthetic */ UserInfo val$user;

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            try {
                this.this$0.mIActivityManager.switchUser(this.val$user.id);
            } catch (RemoteException e) {
                Log.e("GlobalActionsDialogLite", "Couldn't switch user " + e);
            }
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return false;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showDuringKeyguard() {
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Action {
        View create(Context context, View view, ViewGroup viewGroup, LayoutInflater layoutInflater);

        Drawable getIcon(Context context);

        CharSequence getMessage();

        int getMessageResId();

        boolean isEnabled();

        void onPress();

        default boolean shouldShow() {
            return true;
        }

        boolean showBeforeProvisioning();

        boolean showDuringKeyguard();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class ActionsDialogLite extends SystemUIDialog implements DialogInterface, ColorExtractor.OnColorsChangedListener {
        public static final /* synthetic */ int $r8$clinit = 0;
        public MyAdapter mAdapter;
        public ScrimDrawable mBackgroundDrawable;
        public SysuiColorExtractor mColorExtractor;
        public ViewGroup mContainer;
        public Context mContext;
        public GestureDetector mGestureDetector;
        protected GestureDetector.SimpleOnGestureListener mGestureListener;
        public GlobalActionsLayout mGlobalActionsLayout;
        public boolean mKeyguardShowing;
        public KeyguardStateController mKeyguardStateController;
        public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
        public LightBarControllerImpl mLightBarController;
        public LockPatternUtils mLockPatternUtils;
        public GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda8 mOnBackInvokedCallback;
        public GlobalActionsDialogLite$$ExternalSyntheticLambda0 mOnRefreshCallback;
        public MyUsersAdapter mOverflowAdapter;
        public GlobalActionsPopupMenu mOverflowPopup;
        public OnBackInvokedDispatcher mOverriddenBackDispatcher;
        public MyUsersAdapter mPowerOptionsAdapter;
        public Dialog mPowerOptionsDialog;
        public MyRestartOptionsAdapter mRestartOptionsAdapter;
        public Dialog mRestartOptionsDialog;
        public SelectedUserInteractor mSelectedUserInteractor;
        public ShadeController mShadeController;
        public StatusBarWindowController mStatusBarWindowController;
        public TopUiController mTopUiController;
        public UiEventLogger mUiEventLogger;
        public MyUsersAdapter mUsersAdapter;
        public Dialog mUsersDialog;
        public float mWindowDimAmount;

        /* JADX INFO: renamed from: -$$Nest$mopenShadeAndDismiss, reason: not valid java name */
        public static void m2294$$Nest$mopenShadeAndDismiss(AnonymousClass4 anonymousClass4) {
            anonymousClass4.mUiEventLogger.log(GlobalActionsEvent.GA_CLOSE_TAP_OUTSIDE);
            if (((KeyguardStateControllerImpl) anonymousClass4.mKeyguardStateController).mShowing) {
                ((BaseShadeControllerImpl) anonymousClass4.mShadeController).animateExpandQs$1();
            } else {
                ((BaseShadeControllerImpl) anonymousClass4.mShadeController).animateExpandShade();
            }
            anonymousClass4.dismiss();
        }

        @Override // android.app.Dialog, android.content.DialogInterface
        public final void dismiss() {
            GlobalActionsPopupMenu globalActionsPopupMenu = this.mOverflowPopup;
            if (globalActionsPopupMenu != null) {
                globalActionsPopupMenu.dismiss();
            }
            Dialog dialog = this.mPowerOptionsDialog;
            if (dialog != null) {
                dialog.dismiss();
            }
            Dialog dialog2 = this.mRestartOptionsDialog;
            if (dialog2 != null) {
                dialog2.dismiss();
            }
            Dialog dialog3 = this.mUsersDialog;
            if (dialog3 != null) {
                dialog3.dismiss();
            }
            ((TopUiControllerImpl) this.mTopUiController).setRequestTopUi("GlobalActionsDialogLite", false);
            super.dismiss();
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog
        public final int getHeight() {
            return -1;
        }

        @Override // android.app.Dialog
        public OnBackInvokedDispatcher getOnBackInvokedDispatcher() {
            OnBackInvokedDispatcher onBackInvokedDispatcher = this.mOverriddenBackDispatcher;
            return onBackInvokedDispatcher != null ? onBackInvokedDispatcher : super.getOnBackInvokedDispatcher();
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog
        public final int getWidth() {
            return -1;
        }

        @Override // android.app.Dialog
        public final void onBackPressed() {
            super.onBackPressed();
            this.mUiEventLogger.log(GlobalActionsEvent.GA_CLOSE_BACK);
        }

        public final void onColorsChanged(ColorExtractor colorExtractor, int i) {
            if (this.mKeyguardShowing) {
                if ((i & 2) != 0) {
                    updateColors(colorExtractor.getColors(2), true);
                }
            } else if ((i & 1) != 0) {
                updateColors(colorExtractor.getColors(1), true);
            }
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog, android.app.AlertDialog, android.app.Dialog
        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            getWindow().setTitle(getContext().getString(com.android.wm.shell.R.string.accessibility_quick_settings_power_menu));
            setContentView(com.android.wm.shell.R.layout.global_actions_grid_lite);
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id.content);
            int i = 0;
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            viewGroup2.setClipChildren(false);
            viewGroup2.setClipToPadding(false);
            GlobalActionsLayout globalActionsLayout = (GlobalActionsLayout) findViewById(com.android.wm.shell.R.id.global_actions_view);
            this.mGlobalActionsLayout = globalActionsLayout;
            globalActionsLayout.getListView().setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.systemui.globalactions.GlobalActionsDialogLite.ActionsDialogLite.2
                @Override // android.view.View.AccessibilityDelegate
                public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                    accessibilityEvent.getText().add(ActionsDialogLite.this.mContext.getString(R.string.gpsNotifTitle));
                    return true;
                }
            });
            this.mGlobalActionsLayout.setImportantForAccessibility(2);
            GlobalActionsLayout globalActionsLayout2 = this.mGlobalActionsLayout;
            GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda0 globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda0 = new GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda0();
            globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            globalActionsLayout2.mRotationListener = globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda0;
            globalActionsLayout2.mAdapter = this.mAdapter;
            ViewGroup viewGroup3 = (ViewGroup) findViewById(com.android.wm.shell.R.id.global_actions_container);
            this.mContainer = viewGroup3;
            GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda1 globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda1 = new GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda1();
            globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            viewGroup3.setOnTouchListener(globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda1);
            View viewFindViewById = findViewById(com.android.wm.shell.R.id.global_actions_overflow_button);
            if (viewFindViewById != null) {
                if (this.mOverflowAdapter.getCount() > 0) {
                    GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda2 globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda2 = new GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda2(i);
                    globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda2.f$0 = this;
                    VarHandle.storeStoreFence();
                    viewFindViewById.setOnClickListener(globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda2);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mGlobalActionsLayout.getLayoutParams();
                    layoutParams.setMarginEnd(0);
                    this.mGlobalActionsLayout.setLayoutParams(layoutParams);
                } else {
                    viewFindViewById.setVisibility(8);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.mGlobalActionsLayout.getLayoutParams();
                    layoutParams2.setMarginEnd(this.mContext.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.global_actions_side_margin));
                    this.mGlobalActionsLayout.setLayoutParams(layoutParams2);
                }
            }
            if (this.mBackgroundDrawable == null) {
                this.mBackgroundDrawable = new ScrimDrawable();
            }
            findViewById(R.id.list).setBackgroundTintList(ColorStateList.valueOf(getContext().getColor(R.color.materialColorTertiaryFixedDim)));
            int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
            boolean userHasTrust = this.mKeyguardUpdateMonitor.getUserHasTrust(selectedUserId);
            if (this.mKeyguardShowing && userHasTrust) {
                this.mLockPatternUtils.requireCredentialEntry(selectedUserId);
                final View viewInflate = LayoutInflater.from(this.mContext).inflate(com.android.wm.shell.R.layout.global_actions_toast, this.mContainer, false);
                final int recommendedTimeoutMillis = ((AccessibilityManager) getContext().getSystemService("accessibility")).getRecommendedTimeoutMillis(3500, 2);
                viewInflate.setVisibility(0);
                viewInflate.setAlpha(0.0f);
                this.mContainer.addView(viewInflate);
                viewInflate.animate().alpha(1.0f).setDuration(333L).setListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.globalactions.GlobalActionsDialogLite.ActionsDialogLite.3
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        viewInflate.animate().alpha(0.0f).setDuration(333L).setStartDelay(recommendedTimeoutMillis).setListener(null);
                    }
                });
            }
            this.mWindowDimAmount = getWindow().getAttributes().dimAmount;
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.mOnBackInvokedCallback);
        }

        @Override // android.app.Dialog, android.view.Window.Callback
        public final void onDetachedFromWindow() {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.mOnBackInvokedCallback);
        }

        @Override // android.app.Dialog
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            return this.mGestureDetector.onTouchEvent(motionEvent) || super.onTouchEvent(motionEvent);
        }

        public void setBackDispatcherOverride(OnBackInvokedDispatcher onBackInvokedDispatcher) {
            this.mOverriddenBackDispatcher = onBackInvokedDispatcher;
        }

        @Override // android.app.Dialog
        public final void show() {
            super.show();
            ((TopUiControllerImpl) this.mTopUiController).setRequestTopUi("GlobalActionsDialogLite", true);
            if (getWindow().getAttributes().windowAnimations == 0) {
                startAnimation(true, null);
                GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda3 globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda3 = new GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda3(0);
                globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda3.f$0 = this;
                VarHandle.storeStoreFence();
                setDismissOverride(globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda3);
            }
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog
        public final void start() {
            this.mGlobalActionsLayout.updateList();
            LightBarControllerImpl lightBarControllerImpl = this.mLightBarController;
            if (!lightBarControllerImpl.mGlobalActionsVisible) {
                lightBarControllerImpl.mGlobalActionsVisible = true;
                lightBarControllerImpl.reevaluate();
            }
            if (this.mBackgroundDrawable != null) {
                this.mColorExtractor.addOnColorsChangedListener(this);
                updateColors(this.mColorExtractor.mNeutralColorsLock, false);
            }
        }

        public final void startAnimation(boolean z, final GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda3 globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda3) {
            float dimension;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            Resources resources = getContext().getResources();
            if (z) {
                dimension = resources.getDimension(R.dimen.primary_content_alpha_wear_material3);
                valueAnimatorOfFloat.setInterpolator(Interpolators.STANDARD);
                valueAnimatorOfFloat.setDuration(resources.getInteger(R.integer.config_audio_notif_vol_steps));
            } else {
                dimension = resources.getDimension(R.dimen.progress_bar_corner_material);
                valueAnimatorOfFloat.setInterpolator(Interpolators.STANDARD_ACCELERATE);
                valueAnimatorOfFloat.setDuration(resources.getInteger(R.integer.config_audio_ring_vol_default));
            }
            Window window = getWindow();
            int rotation = window.getWindowManager().getDefaultDisplay().getRotation();
            GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda6 globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda6 = new GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda6();
            globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda6.f$0 = this;
            globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda6.f$1 = z;
            globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda6.f$2 = window;
            globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda6.f$3 = dimension;
            globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda6.f$4 = rotation;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda6);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.globalactions.GlobalActionsDialogLite.ActionsDialogLite.4
                public int mPreviousLayerType;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    ActionsDialogLite.this.mGlobalActionsLayout.setLayerType(this.mPreviousLayerType, null);
                    Runnable runnable = globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda3;
                    if (runnable != null) {
                        runnable.run();
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator, boolean z2) {
                    this.mPreviousLayerType = ActionsDialogLite.this.mGlobalActionsLayout.getLayerType();
                    ActionsDialogLite.this.mGlobalActionsLayout.setLayerType(2, null);
                }
            });
            valueAnimatorOfFloat.start();
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog
        public final void stop() {
            LightBarControllerImpl lightBarControllerImpl = this.mLightBarController;
            if (lightBarControllerImpl.mGlobalActionsVisible) {
                lightBarControllerImpl.mGlobalActionsVisible = false;
                lightBarControllerImpl.reevaluate();
            }
            this.mColorExtractor.removeOnColorsChangedListener(this);
        }

        public final void updateColors(ColorExtractor.GradientColors gradientColors, boolean z) {
            ScrimDrawable scrimDrawable = this.mBackgroundDrawable;
            if (scrimDrawable == null) {
                return;
            }
            scrimDrawable.setColor(DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT, z);
            View decorView = getWindow().getDecorView();
            if (gradientColors.supportsDarkText()) {
                decorView.setSystemUiVisibility(8208);
            } else {
                decorView.setSystemUiVisibility(0);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class BugReportAction extends SinglePressAction implements LongPressAction {

        /* JADX INFO: renamed from: com.android.systemui.globalactions.GlobalActionsDialogLite$BugReportAction$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ BugReportAction this$1;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    GlobalActionsDialogLite.this.mMetricsLogger.action(292);
                    GlobalActionsDialogLite.this.mUiEventLogger.log(GlobalActionsEvent.GA_BUGREPORT_PRESS);
                    if (GlobalActionsDialogLite.this.mIActivityManager.launchBugReportHandlerApp()) {
                        return;
                    }
                    Log.w("GlobalActionsDialogLite", "Bugreport handler could not be launched");
                    Trace.instantForTrack(4096L, "bugreport", "BugReportAction#requestingInteractiveBugReport");
                    Log.d("GlobalActionsDialogLite", "BugReportAction#requestingInteractiveBugReport");
                    GlobalActionsDialogLite.this.mIActivityManager.requestInteractiveBugReport();
                } catch (RemoteException unused) {
                }
            }
        }

        public BugReportAction() {
            super(com.android.wm.shell.R.drawable.ic_global_actions_bugreport, R.string.call_notification_answer_video_action);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.LongPressAction
        public final boolean onLongPress() {
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            if (ActivityManager.isUserAMonkey()) {
                return false;
            }
            try {
                globalActionsDialogLite.mMetricsLogger.action(293);
                globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_BUGREPORT_LONG_PRESS);
                Trace.instantForTrack(4096L, "bugreport", "BugReportAction#requestingFullBugReport");
                Log.d("GlobalActionsDialogLite", "BugReportAction#requestingFullBugReport");
                globalActionsDialogLite.mIActivityManager.requestFullBugReport();
            } catch (RemoteException unused) {
            }
            return false;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            if (ActivityManager.isUserAMonkey()) {
                return;
            }
            Trace.instantForTrack(4096L, "bugreport", "BugReportAction#onPress");
            Log.d("GlobalActionsDialogLite", "BugReportAction#onPress");
            AnonymousClass2 anonymousClass2 = GlobalActionsDialogLite.this.mHandler;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$1 = this;
            VarHandle.storeStoreFence();
            anonymousClass2.postDelayed(anonymousClass1, r0.mDialogPressDelay);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            if (Build.isDebuggable()) {
                GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
                if (globalActionsDialogLite.mSecureSettings.getIntForUser(0, "bugreport_in_power_menu", globalActionsDialogLite.getCurrentUser().id) != 0 && globalActionsDialogLite.getCurrentUser().isAdmin()) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showDuringKeyguard() {
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class EmergencyAction extends SinglePressAction {
        public EmergencyAction(int i) {
            super(i, R.string.global_action_screenshot);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.SinglePressAction, com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final View create(Context context, View view, ViewGroup viewGroup, LayoutInflater layoutInflater) {
            View viewCreate = super.create(context, view, viewGroup, layoutInflater);
            int color = context.getResources().getColor(R.color.materialColorOnTertiaryFixed);
            int color2 = context.getResources().getColor(com.android.wm.shell.R.color.global_actions_lite_emergency_icon_new_color);
            int color3 = context.getResources().getColor(com.android.wm.shell.R.color.global_actions_lite_emergency_background_new_color);
            TextView textView = (TextView) viewCreate.findViewById(R.id.message);
            textView.setTextColor(color);
            textView.setSelected(true);
            ImageView imageView = (ImageView) viewCreate.findViewById(R.id.icon);
            imageView.getDrawable().setTint(color2);
            imageView.setBackgroundTintList(ColorStateList.valueOf(color3));
            viewCreate.setBackgroundTintList(ColorStateList.valueOf(color3));
            return viewCreate;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean shouldShow() {
            return GlobalActionsDialogLite.this.mHasTelephonyCalling;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return true;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showDuringKeyguard() {
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EmergencyAffordanceAction extends EmergencyAction {
        public EmergencyAffordanceAction() {
            super(R.drawable.emo_im_sad);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            GlobalActionsDialogLite.this.mEmergencyAffordanceManager.performEmergencyCall();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class EmergencyDialerAction extends EmergencyAction {
        public EmergencyDialerAction() {
            super(com.android.wm.shell.R.drawable.ic_global_actions_emergency);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            globalActionsDialogLite.mMetricsLogger.action(1569);
            globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_EMERGENCY_DIALER_PRESS);
            if (globalActionsDialogLite.mTelecomManager != null) {
                globalActionsDialogLite.mShadeController.cancelExpansionAndCollapseShade();
                Intent intentCreateLaunchEmergencyDialerIntent = globalActionsDialogLite.mTelecomManager.createLaunchEmergencyDialerIntent(null);
                intentCreateLaunchEmergencyDialerIntent.addFlags(343932928);
                intentCreateLaunchEmergencyDialerIntent.putExtra("com.android.phone.EmergencyDialer.extra.ENTRY_TYPE", 2);
                globalActionsDialogLite.mContext.startActivityAsUser(intentCreateLaunchEmergencyDialerIntent, ((UserTrackerImpl) globalActionsDialogLite.mUserTracker).getUserHandle());
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public enum GlobalActionsEvent implements UiEventLogger.UiEventEnum {
        GA_POWER_MENU_OPEN(337),
        GA_POWER_MENU_CLOSE(471),
        GA_BUGREPORT_PRESS(344),
        GA_BUGREPORT_LONG_PRESS(345),
        GA_EMERGENCY_DIALER_PRESS(346),
        GA_SCREENSHOT_PRESS(347),
        /* JADX INFO: Fake field, exist only in values array */
        GA_SCREENSHOT_LONG_PRESS(348),
        GA_SHUTDOWN_PRESS(802),
        GA_SHUTDOWN_LONG_PRESS(803),
        GA_REBOOT_PRESS(349),
        GA_REBOOT_LONG_PRESS(804),
        GA_LOCKDOWN_PRESS(354),
        GA_OPEN_QS(805),
        /* JADX INFO: Fake field, exist only in values array */
        GA_OPEN_POWER_VOLUP(806),
        /* JADX INFO: Fake field, exist only in values array */
        GA_OPEN_LONG_PRESS_POWER(807),
        /* JADX INFO: Fake field, exist only in values array */
        GA_CLOSE_LONG_PRESS_POWER(808),
        GA_CLOSE_BACK(809),
        GA_CLOSE_TAP_OUTSIDE(810),
        /* JADX INFO: Fake field, exist only in values array */
        GA_CLOSE_POWER_VOLUP(811),
        GA_SYSTEM_UPDATE_PRESS(1716),
        GA_CLOSE_TIMEOUT(2148),
        GA_STANDBY_PRESS(2210),
        GA_LOCK_PRESS(2402);

        private final int mId;

        GlobalActionsEvent(int i) {
            this.mId = i;
        }

        public final int getId() {
            return this.mId;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class LockAction extends SinglePressAction {
        public LockAction() {
            super(com.android.wm.shell.R.drawable.ic_global_actions_lockdown, R.string.gpsNotifMessage);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            globalActionsDialogLite.mLockPatternUtils.requireStrongAuth(0, -1);
            globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_LOCK_PRESS);
            try {
                globalActionsDialogLite.mIWindowManager.lockNow((Bundle) null);
                Executor executor = globalActionsDialogLite.mBackgroundExecutor;
                GlobalActionsDialogLite$$ExternalSyntheticLambda0 globalActionsDialogLite$$ExternalSyntheticLambda0 = new GlobalActionsDialogLite$$ExternalSyntheticLambda0(1);
                globalActionsDialogLite$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                executor.execute(globalActionsDialogLite$$ExternalSyntheticLambda0);
            } catch (RemoteException e) {
                Log.e("GlobalActionsDialogLite", "Error while trying to lock device.", e);
            }
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean shouldShow() {
            KeyguardStateController keyguardStateController = GlobalActionsDialogLite.this.mKeyguardStateController;
            return ((KeyguardStateControllerImpl) keyguardStateController).mSecure && keyguardStateController.isUnlocked();
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return false;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showDuringKeyguard() {
            return false;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class LockDownAction extends SinglePressAction {
        public LockDownAction() {
            super(com.android.wm.shell.R.drawable.ic_global_actions_lockdown, R.string.global_action_silent_mode_off_status);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            globalActionsDialogLite.mLockPatternUtils.requireStrongAuth(32, -1);
            globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_LOCKDOWN_PRESS);
            try {
                globalActionsDialogLite.mIWindowManager.lockNow((Bundle) null);
                Executor executor = globalActionsDialogLite.mBackgroundExecutor;
                GlobalActionsDialogLite$$ExternalSyntheticLambda0 globalActionsDialogLite$$ExternalSyntheticLambda0 = new GlobalActionsDialogLite$$ExternalSyntheticLambda0(2);
                globalActionsDialogLite$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                executor.execute(globalActionsDialogLite$$ExternalSyntheticLambda0);
            } catch (RemoteException e) {
                Log.e("GlobalActionsDialogLite", "Error while trying to lock device.", e);
            }
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return false;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showDuringKeyguard() {
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface LongPressAction extends Action {
        boolean onLongPress();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MyAdapter extends BaseAdapter {
        public MyAdapter() {
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public final boolean areAllItemsEnabled() {
            return false;
        }

        public final int countItems(boolean z) {
            int i = 0;
            for (int i2 = 0; i2 < GlobalActionsDialogLite.this.mItems.size(); i2++) {
                ((Action) GlobalActionsDialogLite.this.mItems.get(i2)).getClass();
                if (!z) {
                    i++;
                }
            }
            return i;
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            return countItems(false) + countItems(true);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            Action item = getItem(i);
            Context context = GlobalActionsDialogLite.this.mContext;
            View viewCreate = item.create(context, view, viewGroup, LayoutInflater.from(context));
            int i2 = 0;
            GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0 globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0 = new GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0(i2);
            globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0.f$0 = this;
            globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            viewCreate.setOnClickListener(globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0);
            if (item instanceof LongPressAction) {
                GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1 globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1 = new GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1(i2);
                globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1.f$0 = this;
                globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1.f$1 = i;
                VarHandle.storeStoreFence();
                viewCreate.setOnLongClickListener(globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1);
            }
            return viewCreate;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public final boolean isEnabled(int i) {
            return getItem(i).isEnabled();
        }

        @Override // android.widget.Adapter
        public final Action getItem(int i) {
            int i2 = 0;
            for (int i3 = 0; i3 < GlobalActionsDialogLite.this.mItems.size(); i3++) {
                Action action = (Action) GlobalActionsDialogLite.this.mItems.get(i3);
                if (GlobalActionsDialogLite.this.shouldShowAction(action)) {
                    if (i2 == i) {
                        return action;
                    }
                    i2++;
                }
            }
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, "position ", " out of range of showable actions, filtered count=");
            sbM.append(getCount());
            sbM.append(", keyguardshowing=");
            sbM.append(GlobalActionsDialogLite.this.mKeyguardShowing);
            sbM.append(", provisioned=");
            sbM.append(GlobalActionsDialogLite.this.mDeviceProvisioned);
            throw new IllegalArgumentException(sbM.toString());
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MyRestartOptionsAdapter extends MyUsersAdapter {
        public MyRestartOptionsAdapter() {
            super(GlobalActionsDialogLite.this, 2);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.MyUsersAdapter, android.widget.Adapter
        public final int getCount() {
            return GlobalActionsDialogLite.this.mRestartItems.size();
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.MyUsersAdapter, android.widget.Adapter
        public final Action getItem(int i) {
            return (Action) GlobalActionsDialogLite.this.mRestartItems.get(i);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PowerOptionsAction extends SinglePressAction {
        public PowerOptionsAction() {
            super(com.android.wm.shell.R.drawable.ic_settings_power, R.string.global_action_toggle_silent_mode);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            ActionsDialogLite actionsDialogLite = GlobalActionsDialogLite.this.mDialog;
            if (actionsDialogLite != null) {
                Dialog dialogCreate = GlobalActionsPowerDialog.create(actionsDialogLite.mContext, actionsDialogLite.mPowerOptionsAdapter);
                actionsDialogLite.mPowerOptionsDialog = dialogCreate;
                dialogCreate.show();
            }
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return true;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showDuringKeyguard() {
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class RestartAction extends SinglePressAction implements LongPressAction {
        public RestartAction() {
            super(com.android.wm.shell.R.drawable.ic_global_actions_restart, GlobalActionsDialogLite.m2293$$Nest$mshouldShowRestartSubmenu(GlobalActionsDialogLite.this) ? com.android.wm.shell.R.string.global_action_restart_more : R.string.global_action_voice_assist);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.LongPressAction
        public final boolean onLongPress() {
            if (ActivityManager.isUserAMonkey()) {
                return false;
            }
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_REBOOT_LONG_PRESS);
            if (globalActionsDialogLite.mUserManager.hasUserRestriction("no_safe_boot", globalActionsDialogLite.getCurrentUser().getUserHandle())) {
                return false;
            }
            globalActionsDialogLite.mWindowManagerFuncs.reboot(true, null);
            return true;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            if (ActivityManager.isUserAMonkey()) {
                return;
            }
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_REBOOT_PRESS);
            if (globalActionsDialogLite.mDialog == null || !GlobalActionsDialogLite.m2293$$Nest$mshouldShowRestartSubmenu(globalActionsDialogLite)) {
                globalActionsDialogLite.mWindowManagerFuncs.reboot(false, null);
                return;
            }
            ActionsDialogLite actionsDialogLite = globalActionsDialogLite.mDialog;
            Dialog dialogCreate = GlobalActionsPowerDialog.create(actionsDialogLite.mContext, actionsDialogLite.mRestartOptionsAdapter);
            actionsDialogLite.mRestartOptionsDialog = dialogCreate;
            dialogCreate.show();
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return true;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showDuringKeyguard() {
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RestartSystemAction extends SinglePressAction implements LongPressAction {
        public RestartSystemAction() {
            super(R.drawable.ic_signal_cellular_0_4_bar, com.android.wm.shell.R.string.global_action_restart_system);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.LongPressAction
        public final boolean onLongPress() {
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            if (globalActionsDialogLite.mUserManager.hasUserRestriction("no_safe_boot")) {
                return false;
            }
            globalActionsDialogLite.mWindowManagerFuncs.reboot(true, null);
            return true;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            GlobalActionsDialogLite.this.mWindowManagerFuncs.reboot(false, null);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return true;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showDuringKeyguard() {
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class ScreenshotAction extends SinglePressAction implements LongPressAction {

        /* JADX INFO: renamed from: com.android.systemui.globalactions.GlobalActionsDialogLite$ScreenshotAction$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ ScreenshotAction this$1;
            public /* synthetic */ int val$type;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
                globalActionsDialogLite.mScreenshotHelper.takeScreenshot(this.val$type, 0, globalActionsDialogLite.mHandler, (Consumer) null);
                GlobalActionsDialogLite.this.mMetricsLogger.action(1282);
                GlobalActionsDialogLite.this.mUiEventLogger.log(GlobalActionsEvent.GA_SCREENSHOT_PRESS);
            }
        }

        public ScreenshotAction() {
            super(com.android.wm.shell.R.drawable.ic_global_actions_screenshot, R.string.global_actions);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.LongPressAction
        public final boolean onLongPress() {
            AnonymousClass2 anonymousClass2 = GlobalActionsDialogLite.this.mHandler;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$1 = this;
            anonymousClass1.val$type = 2;
            VarHandle.storeStoreFence();
            anonymousClass2.postDelayed(anonymousClass1, r0.mDialogPressDelay);
            return true;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            AnonymousClass2 anonymousClass2 = GlobalActionsDialogLite.this.mHandler;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$1 = this;
            anonymousClass1.val$type = 1;
            VarHandle.storeStoreFence();
            anonymousClass2.postDelayed(anonymousClass1, r0.mDialogPressDelay);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return false;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showDuringKeyguard() {
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class ShutDownAction extends SinglePressAction implements LongPressAction {
        public ShutDownAction() {
            super(com.android.wm.shell.R.drawable.ic_global_actions_power_off, R.string.global_action_standby);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.LongPressAction
        public final boolean onLongPress() {
            if (ActivityManager.isUserAMonkey()) {
                return false;
            }
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_SHUTDOWN_LONG_PRESS);
            if (globalActionsDialogLite.mUserManager.hasUserRestriction("no_safe_boot", globalActionsDialogLite.getCurrentUser().getUserHandle())) {
                return false;
            }
            globalActionsDialogLite.mWindowManagerFuncs.reboot(true, null);
            return true;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            if (ActivityManager.isUserAMonkey()) {
                return;
            }
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_SHUTDOWN_PRESS);
            globalActionsDialogLite.mWindowManagerFuncs.shutdown();
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return true;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showDuringKeyguard() {
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    abstract class SinglePressAction implements Action {
        public int mIconResId;
        public int mMessageResId;
        public CharSequence mMessage = null;
        public Drawable mIcon = null;
        ImageView mIconView = null;

        public SinglePressAction(int i, int i2) {
            this.mIconResId = i;
            this.mMessageResId = i2;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public View create(Context context, View view, ViewGroup viewGroup, LayoutInflater layoutInflater) {
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            globalActionsDialogLite.getClass();
            View viewInflate = layoutInflater.inflate(com.android.wm.shell.R.layout.global_actions_grid_item_lite, viewGroup, false);
            viewInflate.setId(View.generateViewId());
            this.mIconView = (ImageView) viewInflate.findViewById(R.id.icon);
            TextView textView = (TextView) viewInflate.findViewById(R.id.message);
            textView.setTypeface(Typeface.create("variable-label-large-emphasized", 0));
            int i = 1;
            textView.setSelected(true);
            this.mIconView.setImageDrawable(getIcon(context));
            this.mIconView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            if (globalActionsDialogLite.isTv()) {
                this.mIconView.setFocusable(true);
                this.mIconView.setClickable(true);
                this.mIconView.setBackground(globalActionsDialogLite.mContext.getDrawable(com.android.wm.shell.R.drawable.global_actions_lite_button_background));
                ImageView imageView = this.mIconView;
                GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda2 globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda2 = new GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda2(i);
                globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda2.f$0 = this;
                VarHandle.storeStoreFence();
                imageView.setOnClickListener(globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda2);
                if (globalActionsDialogLite.mItems.get(0) == this) {
                    this.mIconView.requestFocus();
                }
            }
            CharSequence charSequence = this.mMessage;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setText(this.mMessageResId);
            }
            int color = context.getColor(R.color.materialColorOnTertiaryFixed);
            textView.setTextColor(color);
            this.mIconView.setBackgroundTintList(ColorStateList.valueOf(context.getColor(R.color.materialColorTertiaryFixed)));
            this.mIconView.setImageTintList(ColorStateList.valueOf(color));
            return viewInflate;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final Drawable getIcon(Context context) {
            Drawable drawable = this.mIcon;
            return drawable != null ? drawable : context.getDrawable(this.mIconResId);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final CharSequence getMessage() {
            return this.mMessage;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final int getMessageResId() {
            return this.mMessageResId;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean isEnabled() {
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class StandbyAction extends SinglePressAction {
        public StandbyAction() {
            super(R.drawable.ic_thread_network, R.string.gnss_service);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            AnonymousClass2 anonymousClass2 = GlobalActionsDialogLite.this.mHandler;
            GlobalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0 globalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0 = new GlobalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0(0);
            globalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            anonymousClass2.postDelayed(globalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0, r0.mDialogPressDelay);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return true;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showDuringKeyguard() {
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class SystemUpdateAction extends SinglePressAction {
        public SystemUpdateAction() {
            super(com.android.wm.shell.R.drawable.ic_system_update, com.android.wm.shell.R.string.system_update_settings_list_item_title);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_SYSTEM_UPDATE_PRESS);
            Intent intent = new Intent("android.settings.SYSTEM_UPDATE_SETTINGS");
            intent.addFlags(270532608);
            globalActionsDialogLite.mActivityStarter.postStartActivityDismissingKeyguard(intent, 0);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return false;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showDuringKeyguard() {
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    enum ToggleState {
        Off(false),
        TurningOn(true),
        TurningOff(true),
        On(false);

        private final boolean mInTransition;

        ToggleState(boolean z) {
            this.mInTransition = z;
        }

        public final boolean inTransition() {
            return this.mInTransition;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class UsersAction extends SinglePressAction {
        public UsersAction() {
            super(com.android.wm.shell.R.drawable.ic_lock_user, com.android.wm.shell.R.string.global_action_users);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            ActionsDialogLite actionsDialogLite = GlobalActionsDialogLite.this.mDialog;
            if (actionsDialogLite != null) {
                Dialog dialogCreate = GlobalActionsPowerDialog.create(actionsDialogLite.mContext, actionsDialogLite.mUsersAdapter);
                actionsDialogLite.mUsersDialog = dialogCreate;
                dialogCreate.show();
            }
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return false;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showDuringKeyguard() {
            return true;
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mchangeAirplaneModeSystemSetting, reason: not valid java name */
    public static void m2291$$Nest$mchangeAirplaneModeSystemSetting(GlobalActionsDialogLite globalActionsDialogLite, boolean z) {
        GlobalSettings globalSettings = globalActionsDialogLite.mGlobalSettings;
        globalSettings.getClass();
        Settings.Global.putString(((GlobalSettingsImpl) globalSettings).mContentResolver, "airplane_mode_on", String.valueOf(z ? 1 : 0));
        Intent intent = new Intent("android.intent.action.AIRPLANE_MODE");
        intent.addFlags(536870912);
        intent.putExtra(WeatherData.STATE_KEY, z);
        globalActionsDialogLite.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        if (globalActionsDialogLite.mHasTelephonyCalling) {
            return;
        }
        globalActionsDialogLite.mAirplaneState = z ? ToggleState.On : ToggleState.Off;
    }

    /* JADX INFO: renamed from: -$$Nest$mlockProfiles, reason: not valid java name */
    public static void m2292$$Nest$mlockProfiles(GlobalActionsDialogLite globalActionsDialogLite) {
        int i = globalActionsDialogLite.getCurrentUser().id;
        for (int i2 : globalActionsDialogLite.mUserManager.getEnabledProfileIds(i)) {
            if (i2 != i) {
                globalActionsDialogLite.mTrustManager.setDeviceLockedForUser(i2, true);
            }
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mshouldShowRestartSubmenu, reason: not valid java name */
    public static boolean m2293$$Nest$mshouldShowRestartSubmenu(GlobalActionsDialogLite globalActionsDialogLite) {
        Context context = globalActionsDialogLite.mContext;
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        boolean z = keyguardManager.inKeyguardRestrictedInputMode() && keyguardManager.isKeyguardSecure();
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = LineageSettings.Secure.CONTENT_URI;
        return (LineageSettings.Secure.getIntForUser(contentResolver, "advanced_reboot", 0, contentResolver.getUserId()) == 1) && !z && (UserHandle.getCallingUserId() == 0);
    }

    /* JADX WARN: Type inference failed for: r12v13, types: [com.android.systemui.globalactions.GlobalActionsDialogLite$2] */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.android.systemui.globalactions.GlobalActionsDialogLite$9] */
    public GlobalActionsDialogLite(Context context, GlobalActions.GlobalActionsManager globalActionsManager, AudioManager audioManager, LockPatternUtils lockPatternUtils, BroadcastDispatcher broadcastDispatcher, GlobalSettings globalSettings, SecureSettings secureSettings, VibratorHelper vibratorHelper, Resources resources, ConfigurationController configurationController, ActivityStarter activityStarter, UserTracker userTracker, KeyguardStateController keyguardStateController, UserManager userManager, TrustManager trustManager, IActivityManager iActivityManager, TelecomManager telecomManager, MetricsLogger metricsLogger, SysuiColorExtractor sysuiColorExtractor, IStatusBarService iStatusBarService, LightBarControllerImpl lightBarControllerImpl, TopUiController topUiController, StatusBarWindowControllerStore statusBarWindowControllerStore, IWindowManager iWindowManager, Executor executor, UiEventLogger uiEventLogger, RingerModeTrackerImpl ringerModeTrackerImpl, Handler handler, PackageManager packageManager, ShadeController shadeController, KeyguardUpdateMonitor keyguardUpdateMonitor, DialogTransitionAnimator dialogTransitionAnimator, SelectedUserInteractor selectedUserInteractor, UserLogoutInteractor userLogoutInteractor, GlobalActionsInteractor globalActionsInteractor, ControlsComponent controlsComponent, Lazy lazy, PowerManager powerManager) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnUserSwitched = anonymousClass1;
        this.mBroadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.globalactions.GlobalActionsDialogLite.9
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String action = intent.getAction();
                if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action) || "android.intent.action.SCREEN_OFF".equals(action)) {
                    String stringExtra = intent.getStringExtra("reason");
                    if ("globalactions".equals(stringExtra)) {
                        return;
                    }
                    GlobalActionsDialogLite.this.mDialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
                    AnonymousClass2 anonymousClass2 = GlobalActionsDialogLite.this.mHandler;
                    anonymousClass2.sendMessage(anonymousClass2.obtainMessage(0, stringExtra));
                    return;
                }
                if (!"android.intent.action.EMERGENCY_CALLBACK_MODE_CHANGED".equals(action) || intent.getBooleanExtra("android.telephony.extra.PHONE_IN_ECM_STATE", false)) {
                    return;
                }
                GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
                if (globalActionsDialogLite.mIsWaitingForEcmExit) {
                    globalActionsDialogLite.mIsWaitingForEcmExit = false;
                    GlobalActionsDialogLite.m2291$$Nest$mchangeAirplaneModeSystemSetting(globalActionsDialogLite, true);
                }
            }
        };
        this.mAirplaneModeObserver = new AnonymousClass3(this, this.mMainHandler, 1);
        this.mGlobalActionsTimeoutObserver = new AnonymousClass3(this, this.mMainHandler, 2);
        this.mContext = context;
        this.mWindowManagerFuncs = globalActionsManager;
        this.mAudioManager = audioManager;
        this.mLockPatternUtils = lockPatternUtils;
        this.mKeyguardStateController = keyguardStateController;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mGlobalSettings = globalSettings;
        this.mSecureSettings = secureSettings;
        this.mResources = resources;
        this.mConfigurationController = configurationController;
        this.mActivityStarter = activityStarter;
        this.mUserTracker = userTracker;
        this.mUserManager = userManager;
        this.mTrustManager = trustManager;
        this.mIActivityManager = iActivityManager;
        this.mTelecomManager = telecomManager;
        this.mMetricsLogger = metricsLogger;
        this.mUiEventLogger = uiEventLogger;
        this.mControlsComponent = controlsComponent;
        if (LineageGlobalActions.sLineageGlobalActionsInstance == null) {
            LineageGlobalActions lineageGlobalActions = new LineageGlobalActions();
            context.getApplicationContext();
            try {
                LineageGlobalActions.sService = LineageGlobalActions.getService();
            } catch (RemoteException unused) {
                LineageGlobalActions.sService = null;
            }
            if (LineageGlobalActions.sService == null) {
                Log.wtf("LineageGlobalActions", "Unable to get LineageGlobalActionsService. The service either crashed, was not started, or the interface has been called to early in SystemServer init");
            }
            LineageGlobalActions.sLineageGlobalActionsInstance = lineageGlobalActions;
        }
        LineageGlobalActions lineageGlobalActions2 = LineageGlobalActions.sLineageGlobalActionsInstance;
        this.mLineageGlobalActions = lineageGlobalActions2;
        this.mSysuiColorExtractor = sysuiColorExtractor;
        this.mStatusBarService = iStatusBarService;
        this.mLightBarController = lightBarControllerImpl;
        this.mTopUiController = topUiController;
        this.mStatusBarWindowControllerStore = statusBarWindowControllerStore;
        this.mIWindowManager = iWindowManager;
        this.mBackgroundExecutor = executor;
        this.mRingerModeTracker = ringerModeTrackerImpl;
        this.mMainHandler = handler;
        this.mSmallestScreenWidthDp = resources.getConfiguration().smallestScreenWidthDp;
        this.mOrientation = resources.getConfiguration().orientation;
        this.mShadeController = shadeController;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        this.mSelectedUserInteractor = selectedUserInteractor;
        this.mLogoutInteractor = userLogoutInteractor;
        this.mInteractor = globalActionsInteractor;
        this.mDisplayWindowPropertiesRepositoryLazy = lazy;
        this.mPowerManager = powerManager;
        this.mHandler = new Handler(handler.getLooper()) { // from class: com.android.systemui.globalactions.GlobalActionsDialogLite.2
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i = message.what;
                GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
                if (i != 0) {
                    if (i == 1) {
                        globalActionsDialogLite.refreshSilentMode();
                        globalActionsDialogLite.mAdapter.notifyDataSetChanged();
                        return;
                    } else if (i != 2) {
                        return;
                    } else {
                        globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_CLOSE_TIMEOUT);
                    }
                }
                if (globalActionsDialogLite.mDialog != null) {
                    if (BcSmartspaceDataPlugin.UI_SURFACE_DREAM.equals(message.obj)) {
                        globalActionsDialogLite.mDialog.hide();
                        globalActionsDialogLite.mDialog.dismiss();
                    } else {
                        globalActionsDialogLite.mDialog.dismiss();
                    }
                    globalActionsDialogLite.mDialog = null;
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.EMERGENCY_CALLBACK_MODE_CHANGED");
        this.mBroadcastDispatcher.registerReceiver(this.mBroadcastReceiver, intentFilter);
        this.mHasTelephonyCalling = packageManager.hasSystemFeature("android.hardware.telephony.calling");
        this.mIsTv = packageManager.hasSystemFeature("android.software.leanback");
        this.mGlobalSettings.registerContentObserverSync(Settings.Global.getUriFor("airplane_mode_on"), true, this.mAirplaneModeObserver);
        this.mGlobalSettings.registerContentObserverSync(Settings.Global.getUriFor("global_actions_timeout_ms"), true, this.mGlobalActionsTimeoutObserver);
        this.mHasVibrator = vibratorHelper.hasVibrator();
        boolean z = resources.getBoolean(R.bool.config_wakeOnBackKeyPress);
        this.mShowSilentToggle = !z;
        if (!z) {
            RingerModeLiveData ringerModeLiveData = ringerModeTrackerImpl.ringerMode;
            GlobalActionsDialogLite$$ExternalSyntheticLambda1 globalActionsDialogLite$$ExternalSyntheticLambda1 = new GlobalActionsDialogLite$$ExternalSyntheticLambda1();
            globalActionsDialogLite$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            ringerModeLiveData.observe(this, globalActionsDialogLite$$ExternalSyntheticLambda1);
        }
        this.mEmergencyAffordanceManager = new EmergencyAffordanceManager(context);
        this.mScreenshotHelper = new ScreenshotHelper(context);
        this.mConfigurationController.addCallback(this);
        this.mContext.getContentResolver().registerContentObserver(Settings.NameValueTable.getUriFor(LineageSettings.Secure.CONTENT_URI, "power_menu_actions"), false, new AnonymousClass3(this));
        lineageGlobalActions2.getClass();
        this.mActions = LineageGlobalActions.getUserActionsArray();
    }

    public final void addIfShouldShowAction(List list, Action action) {
        if (shouldShowAction(action)) {
            list.add(action);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01c2 A[PHI: r17 r23
  0x01c2: PHI (r17v18 android.content.pm.UserInfo) = (r17v15 android.content.pm.UserInfo), (r17v19 android.content.pm.UserInfo) binds: [B:62:0x01ce, B:58:0x01c0] A[DONT_GENERATE, DONT_INLINE]
  0x01c2: PHI (r23v12 com.android.systemui.globalactions.GlobalActionsDialogLite$Action) = 
  (r23v9 com.android.systemui.globalactions.GlobalActionsDialogLite$Action)
  (r23v13 com.android.systemui.globalactions.GlobalActionsDialogLite$Action)
 binds: [B:62:0x01ce, B:58:0x01c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c4 A[PHI: r17 r23
  0x01c4: PHI (r17v16 android.content.pm.UserInfo) = (r17v15 android.content.pm.UserInfo), (r17v19 android.content.pm.UserInfo) binds: [B:62:0x01ce, B:58:0x01c0] A[DONT_GENERATE, DONT_INLINE]
  0x01c4: PHI (r23v10 com.android.systemui.globalactions.GlobalActionsDialogLite$Action) = 
  (r23v9 com.android.systemui.globalactions.GlobalActionsDialogLite$Action)
  (r23v13 com.android.systemui.globalactions.GlobalActionsDialogLite$Action)
 binds: [B:62:0x01ce, B:58:0x01c0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void createActionItems() {
        /*
            Method dump skipped, instruction units count: 1401
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.globalactions.GlobalActionsDialogLite.createActionItems():void");
    }

    public final void destroy() {
        this.mBroadcastDispatcher.unregisterReceiver(this.mBroadcastReceiver);
        this.mGlobalSettings.unregisterContentObserverSync(this.mAirplaneModeObserver);
        this.mGlobalSettings.unregisterContentObserverSync(this.mGlobalActionsTimeoutObserver);
        this.mConfigurationController.removeCallback(this);
        if (!this.mShowSilentToggle) {
            return;
        }
        RingerModeLiveData ringerModeLiveData = this.mRingerModeTracker.ringerMode;
        ringerModeLiveData.getClass();
        LiveData.assertMainThread("removeObservers");
        Iterator it = ringerModeLiveData.mObservers.iterator();
        while (true) {
            SafeIterableMap.AscendingIterator ascendingIterator = (SafeIterableMap.AscendingIterator) it;
            if (!ascendingIterator.hasNext()) {
                return;
            }
            Map.Entry entry = (Map.Entry) ascendingIterator.next();
            if (((LiveData.ObserverWrapper) entry.getValue()).isAttachedTo(this)) {
                ringerModeLiveData.removeObserver((Observer) entry.getKey());
            }
        }
    }

    @Override // com.android.systemui.plugins.GlobalActionsPanelPlugin.Callbacks
    public final void dismissGlobalActionsMenu() {
        removeMessages(0);
        sendEmptyMessage(0);
    }

    public final UserInfo getCurrentUser() {
        return ((UserTrackerImpl) this.mUserTracker).getUserInfo();
    }

    public String[] getDefaultActions() {
        return this.mResources.getStringArray(R.array.config_keep_warming_services);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.mLifecycle;
    }

    public int getMaxShownPowerItems() {
        return this.mResources.getInteger(com.android.wm.shell.R.integer.power_menu_lite_max_rows) * this.mResources.getInteger(com.android.wm.shell.R.integer.power_menu_lite_max_columns);
    }

    public String[] getRestartActions() {
        return this.mResources.getStringArray(1057095686);
    }

    public boolean isTv() {
        return this.mIsTv;
    }

    public BugReportAction makeBugReportActionForTesting() {
        return new BugReportAction();
    }

    public EmergencyDialerAction makeEmergencyDialerActionForTesting() {
        return new EmergencyDialerAction();
    }

    public ScreenshotAction makeScreenshotActionForTesting() {
        return new ScreenshotAction();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        ActionsDialogLite actionsDialogLite = this.mDialog;
        if (actionsDialogLite == null || !actionsDialogLite.isShowing()) {
            return;
        }
        int i = configuration.smallestScreenWidthDp;
        if (i == this.mSmallestScreenWidthDp && configuration.orientation == this.mOrientation) {
            return;
        }
        this.mSmallestScreenWidthDp = i;
        this.mOrientation = configuration.orientation;
        ActionsDialogLite actionsDialogLite2 = this.mDialog;
        actionsDialogLite2.mOnRefreshCallback.run();
        GlobalActionsPopupMenu globalActionsPopupMenu = actionsDialogLite2.mOverflowPopup;
        if (globalActionsPopupMenu != null) {
            globalActionsPopupMenu.dismiss();
        }
        Dialog dialog = actionsDialogLite2.mPowerOptionsDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        Dialog dialog2 = actionsDialogLite2.mRestartOptionsDialog;
        if (dialog2 != null) {
            dialog2.dismiss();
        }
        Dialog dialog3 = actionsDialogLite2.mUsersDialog;
        if (dialog3 != null) {
            dialog3.dismiss();
        }
        actionsDialogLite2.mGlobalActionsLayout.updateList();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.mDialog == dialogInterface) {
            this.mDialog = null;
        }
        this.mUiEventLogger.log(GlobalActionsEvent.GA_POWER_MENU_CLOSE);
        this.mWindowManagerFuncs.onGlobalActionsHidden();
        this.mLifecycle.setCurrentState(Lifecycle.State.CREATED);
        StateFlowImpl stateFlowImpl = this.mInteractor.repository._isVisible;
        Boolean bool = Boolean.FALSE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        ((UserTrackerImpl) this.mUserTracker).removeCallback(this.mOnUserSwitched);
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        this.mMetricsLogger.visible(1568);
        this.mUiEventLogger.log(GlobalActionsEvent.GA_POWER_MENU_OPEN);
        StateFlowImpl stateFlowImpl = this.mInteractor.repository._isVisible;
        Boolean bool = Boolean.TRUE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
    }

    public final void refreshSilentMode() {
        if (this.mHasVibrator) {
            return;
        }
        boolean z = this.mRingerModeTracker.ringerMode.getValue().intValue() != 2;
        ((AirplaneModeAction) this.mSilentModeAction).mState = z ? ToggleState.On : ToggleState.Off;
    }

    public void rescheduleBurninTimeout(int i) {
        if (i > 0) {
            removeMessages(2);
            sendEmptyMessageDelayed(2, i);
        }
    }

    public void setZeroDialogPressDelayForTesting() {
        this.mDialogPressDelay = 0;
    }

    public boolean shouldDisplayBugReport(UserInfo userInfo) {
        return (userInfo == null || !userInfo.isAdmin() || this.mSecureSettings.getIntForUser(0, "bugreport_in_power_menu", userInfo.id) == 0) ? false : true;
    }

    public boolean shouldDisplayEmergency() {
        return this.mHasTelephonyCalling;
    }

    public boolean shouldDisplayLockdown(UserInfo userInfo) {
        if (userInfo == null) {
            return false;
        }
        int i = userInfo.id;
        if (!((KeyguardStateControllerImpl) this.mKeyguardStateController).mSecure) {
            return false;
        }
        int strongAuthForUser = this.mLockPatternUtils.getStrongAuthForUser(i);
        return strongAuthForUser == 0 || strongAuthForUser == 4;
    }

    public boolean shouldShowAction(Action action) {
        if (this.mKeyguardShowing && !action.showDuringKeyguard()) {
            return false;
        }
        if (this.mDeviceProvisioned || action.showBeforeProvisioning()) {
            return action.shouldShow();
        }
        return false;
    }

    public final void showOrHideDialog(boolean z, boolean z2, Expandable expandable, int i) {
        Context context;
        this.mKeyguardShowing = z;
        this.mDeviceProvisioned = z2;
        ActionsDialogLite actionsDialogLite = this.mDialog;
        if (actionsDialogLite != null && actionsDialogLite.isShowing()) {
            this.mWindowManagerFuncs.onGlobalActionsShown();
            this.mDialog.dismiss();
            this.mDialog = null;
            return;
        }
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            try {
                context = ((DisplayWindowPropertiesRepositoryImpl) this.mDisplayWindowPropertiesRepositoryLazy.get()).get(i, 2017).context;
            } catch (Exception unused) {
                InvocationLightsView$$ExternalSyntheticOutline0.m(i, "Couldn't get context for displayId=", "GlobalActionsDialogLite");
                context = this.mContext;
            }
        } else {
            if (i != 0) {
                Log.e("GlobalActionsDialogLite", "Asked for the displayId=" + i + " context but returning default display one as ShadeWindowGoesAround flag is disabled.");
            }
            context = this.mContext;
        }
        Context context2 = context;
        createActionItems();
        this.mAdapter = new MyAdapter();
        this.mOverflowAdapter = new MyUsersAdapter(this, 1);
        this.mPowerAdapter = new MyUsersAdapter(this, 2);
        this.mRestartAdapter = new MyRestartOptionsAdapter();
        int i2 = 0;
        this.mUsersAdapter = new MyUsersAdapter(this, i2);
        MyAdapter myAdapter = this.mAdapter;
        MyUsersAdapter myUsersAdapter = this.mOverflowAdapter;
        SysuiColorExtractor sysuiColorExtractor = this.mSysuiColorExtractor;
        LightBarControllerImpl lightBarControllerImpl = this.mLightBarController;
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        TopUiController topUiController = this.mTopUiController;
        StatusBarWindowController statusBarWindowController = (StatusBarWindowController) this.mStatusBarWindowControllerStore.forDisplay(context2.getDisplayId());
        GlobalActionsDialogLite$$ExternalSyntheticLambda0 globalActionsDialogLite$$ExternalSyntheticLambda0 = new GlobalActionsDialogLite$$ExternalSyntheticLambda0(i2);
        globalActionsDialogLite$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ActionsDialogLite actionsDialogLite2 = new ActionsDialogLite(context2, myAdapter, myUsersAdapter, sysuiColorExtractor, lightBarControllerImpl, keyguardStateController, topUiController, statusBarWindowController, globalActionsDialogLite$$ExternalSyntheticLambda0, this.mKeyguardShowing, this.mPowerAdapter, this.mRestartAdapter, this.mUsersAdapter, this.mUiEventLogger, this.mShadeController, this.mKeyguardUpdateMonitor, this.mLockPatternUtils, this.mSelectedUserInteractor) { // from class: com.android.systemui.globalactions.GlobalActionsDialogLite.4
            {
                super(com.android.wm.shell.R.style.Theme_SystemUI_Dialog_GlobalActionsLite, context2, false);
                new Binder();
                GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda8 globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda8 = new GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda8();
                globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda8.f$0 = this;
                VarHandle.storeStoreFence();
                this.mOnBackInvokedCallback = globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda8;
                this.mGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.globalactions.GlobalActionsDialogLite.ActionsDialogLite.1
                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                    public final boolean onDown(MotionEvent motionEvent) {
                        return true;
                    }

                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                        if (f2 <= 0.0f || Math.abs(f2) <= Math.abs(f) || motionEvent == null) {
                            return false;
                        }
                        float y = motionEvent.getY();
                        AnonymousClass4 anonymousClass4 = this.this$0;
                        if (y > ((StatusBarWindowControllerImpl) anonymousClass4.mStatusBarWindowController).mBarHeight) {
                            return false;
                        }
                        ActionsDialogLite.m2294$$Nest$mopenShadeAndDismiss(anonymousClass4);
                        return true;
                    }

                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                        if (f2 >= 0.0f || f2 <= f || motionEvent == null) {
                            return false;
                        }
                        float y = motionEvent.getY();
                        AnonymousClass4 anonymousClass4 = this.this$0;
                        if (y > ((StatusBarWindowControllerImpl) anonymousClass4.mStatusBarWindowController).mBarHeight) {
                            return false;
                        }
                        ActionsDialogLite.m2294$$Nest$mopenShadeAndDismiss(anonymousClass4);
                        return true;
                    }

                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                    public final boolean onSingleTapUp(MotionEvent motionEvent) {
                        this.this$0.mUiEventLogger.log(GlobalActionsEvent.GA_CLOSE_TAP_OUTSIDE);
                        cancel();
                        return false;
                    }
                };
                ((ActionsDialogLite) this).mContext = context2;
                this.mAdapter = myAdapter;
                this.mOverflowAdapter = myUsersAdapter;
                this.mPowerOptionsAdapter = myUsersAdapter;
                this.mRestartOptionsAdapter = myRestartOptionsAdapter;
                this.mUsersAdapter = myUsersAdapter;
                this.mColorExtractor = sysuiColorExtractor;
                this.mLightBarController = lightBarControllerImpl;
                this.mKeyguardStateController = keyguardStateController;
                this.mTopUiController = topUiController;
                this.mStatusBarWindowController = statusBarWindowController;
                this.mOnRefreshCallback = globalActionsDialogLite$$ExternalSyntheticLambda0;
                this.mKeyguardShowing = z;
                this.mUiEventLogger = uiEventLogger;
                this.mShadeController = shadeController;
                this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
                this.mLockPatternUtils = lockPatternUtils;
                this.mGestureDetector = new GestureDetector(context2, this.mGestureListener);
                this.mSelectedUserInteractor = selectedUserInteractor;
            }

            @Override // android.app.Dialog, android.view.Window.Callback
            public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
                GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
                globalActionsDialogLite.rescheduleBurninTimeout(globalActionsDialogLite.mGlobalActionDialogTimeout);
                return super.dispatchTouchEvent(motionEvent);
            }
        };
        actionsDialogLite2.setOnDismissListener(this);
        actionsDialogLite2.setOnShowListener(this);
        this.mDialog = actionsDialogLite2;
        refreshSilentMode();
        this.mAirplaneModeOn.mState = this.mAirplaneState;
        this.mAdapter.notifyDataSetChanged();
        this.mLifecycle.setCurrentState(Lifecycle.State.RESUMED);
        WindowManager.LayoutParams attributes = this.mDialog.getWindow().getAttributes();
        attributes.setTitle("GlobalActionsDialogLite");
        attributes.layoutInDisplayCutoutMode = 3;
        this.mDialog.getWindow().setAttributes(attributes);
        this.mDialog.getWindow().addFlags(LineageHardwareManager.FEATURE_COLOR_BALANCE);
        DialogTransitionAnimator.Controller controllerM = expandable != null ? ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0.m(58, "global_actions", expandable) : null;
        ((UserTrackerImpl) this.mUserTracker).addCallback(this.mOnUserSwitched, this.mBackgroundExecutor);
        if (controllerM != null) {
            this.mDialogTransitionAnimator.show(this.mDialog, controllerM, false);
        } else {
            this.mDialog.show();
        }
        this.mWindowManagerFuncs.onGlobalActionsShown();
        rescheduleBurninTimeout(this.mGlobalActionDialogTimeout);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class MyUsersAdapter extends BaseAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ GlobalActionsDialogLite this$0;

        public /* synthetic */ MyUsersAdapter(GlobalActionsDialogLite globalActionsDialogLite, int i) {
            this.$r8$classId = i;
            this.this$0 = globalActionsDialogLite;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            switch (this.$r8$classId) {
                case 0:
                    return this.this$0.mUsersItems.size();
                case 1:
                    return this.this$0.mOverflowItems.size();
                default:
                    return this.this$0.mPowerItems.size();
            }
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            switch (this.$r8$classId) {
                case 0:
                    return (Action) this.this$0.mUsersItems.get(i);
                case 1:
                    return (Action) this.this$0.mOverflowItems.get(i);
                default:
                    return getItem(i);
            }
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            switch (this.$r8$classId) {
            }
            return i;
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            TextView textView = null;
            int i2 = 1;
            switch (this.$r8$classId) {
                case 0:
                    Action action = (Action) this.this$0.mUsersItems.get(i);
                    if (action == null) {
                        RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "No users action found at position: ", "GlobalActionsDialogLite");
                        return null;
                    }
                    if (view == null) {
                        view = LayoutInflater.from(this.this$0.mContext).inflate(com.android.wm.shell.R.layout.global_actions_grid_item_lite, viewGroup, false);
                    }
                    GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0 globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0 = new GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0(2);
                    globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0.f$0 = this;
                    globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0.f$1 = i;
                    VarHandle.storeStoreFence();
                    view.setOnClickListener(globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0);
                    ImageView imageView = (ImageView) view.findViewById(R.id.icon);
                    TextView textView2 = (TextView) view.findViewById(R.id.message);
                    textView2.setSelected(true);
                    imageView.setImageDrawable(action.getIcon(this.this$0.mContext));
                    imageView.setColorFilter(0);
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    if (action.getMessage() != null) {
                        textView2.setText(action.getMessage());
                    } else {
                        textView2.setText(action.getMessageResId());
                    }
                    return view;
                case 1:
                    Action action2 = (Action) this.this$0.mOverflowItems.get(i);
                    if (action2 == null) {
                        RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "No overflow action found at position: ", "GlobalActionsDialogLite");
                    } else {
                        if (view == null) {
                            view = LayoutInflater.from(this.this$0.mContext).inflate(com.android.wm.shell.R.layout.controls_more_item, viewGroup, false);
                        }
                        textView = (TextView) view;
                        if (action2.getMessageResId() != 0) {
                            textView.setText(action2.getMessageResId());
                        } else {
                            textView.setText(action2.getMessage());
                        }
                        textView.setTypeface(Typeface.create("variable-label-large-emphasized", 0));
                    }
                    return textView;
                default:
                    Action item = getItem(i);
                    if (item == null) {
                        RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "No power options action found at position: ", "GlobalActionsDialogLite");
                        return null;
                    }
                    if (view == null) {
                        view = LayoutInflater.from(this.this$0.mContext).inflate(com.android.wm.shell.R.layout.global_actions_grid_item_lite, viewGroup, false);
                    }
                    GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0 globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda02 = new GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0(i2);
                    globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda02.f$0 = this;
                    globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda02.f$1 = i;
                    VarHandle.storeStoreFence();
                    view.setOnClickListener(globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda02);
                    if (item instanceof LongPressAction) {
                        GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1 globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1 = new GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1(i2);
                        globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1.f$0 = this;
                        globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1.f$1 = i;
                        VarHandle.storeStoreFence();
                        view.setOnLongClickListener(globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1);
                    }
                    ImageView imageView2 = (ImageView) view.findViewById(R.id.icon);
                    TextView textView3 = (TextView) view.findViewById(R.id.message);
                    textView3.setSelected(true);
                    textView3.setTypeface(Typeface.create("variable-label-large-emphasized", 0));
                    imageView2.setImageDrawable(item.getIcon(this.this$0.mContext));
                    imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    if (item.getMessage() != null) {
                        textView3.setText(item.getMessage());
                    } else {
                        textView3.setText(item.getMessageResId());
                    }
                    return view;
            }
        }

        @Override // android.widget.Adapter
        public Action getItem(int i) {
            return (Action) this.this$0.mPowerItems.get(i);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AirplaneModeAction implements Action {
        public final /* synthetic */ int $r8$classId;
        public final int mDisabledIconResid;
        public final int mDisabledStatusMessageResId;
        public final int mEnabledIconResId;
        public final int mEnabledStatusMessageResId;
        public ToggleState mState;
        public final /* synthetic */ GlobalActionsDialogLite this$0;

        public AirplaneModeAction(int i, int i2, int i3, int i4) {
            this.mState = ToggleState.Off;
            this.mEnabledIconResId = i;
            this.mDisabledIconResid = i2;
            this.mEnabledStatusMessageResId = i3;
            this.mDisabledStatusMessageResId = i4;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final View create(Context context, View view, ViewGroup viewGroup, LayoutInflater layoutInflater) {
            View viewInflate = layoutInflater.inflate(com.android.wm.shell.R.layout.global_actions_grid_item_lite, viewGroup, false);
            viewInflate.setId(View.generateViewId());
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.icon);
            TextView textView = (TextView) viewInflate.findViewById(R.id.message);
            textView.setTypeface(Typeface.create("variable-label-large-emphasized", 0));
            boolean zIsEnabled = isEnabled();
            textView.setText(getMessageResId());
            textView.setEnabled(zIsEnabled);
            textView.setSelected(true);
            if (imageView != null) {
                ToggleState toggleState = this.mState;
                imageView.setImageDrawable(context.getDrawable((toggleState == ToggleState.On || toggleState == ToggleState.TurningOn) ? this.mEnabledIconResId : this.mDisabledIconResid));
                imageView.setEnabled(zIsEnabled);
            }
            viewInflate.setEnabled(zIsEnabled);
            return viewInflate;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final Drawable getIcon(Context context) {
            ToggleState toggleState = this.mState;
            return context.getDrawable((toggleState == ToggleState.On || toggleState == ToggleState.TurningOn) ? this.mEnabledIconResId : this.mDisabledIconResid);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final CharSequence getMessage() {
            return null;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final int getMessageResId() {
            ToggleState toggleState = this.mState;
            return (toggleState == ToggleState.On || toggleState == ToggleState.TurningOn) ? this.mEnabledStatusMessageResId : this.mDisabledStatusMessageResId;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean isEnabled() {
            return !this.mState.inTransition();
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            if (this.mState.inTransition()) {
                Log.w("GlobalActionsDialogLite", "shouldn't be able to toggle when in transition");
            }
            boolean z = this.mState != ToggleState.On;
            switch (this.$r8$classId) {
                case 0:
                    GlobalActionsDialogLite globalActionsDialogLite = this.this$0;
                    if (globalActionsDialogLite.mHasTelephonyCalling && ((Boolean) TelephonyProperties.in_ecm_mode().orElse(Boolean.FALSE)).booleanValue()) {
                        globalActionsDialogLite.mIsWaitingForEcmExit = true;
                        Intent intent = new Intent("android.telephony.action.SHOW_NOTICE_ECM_BLOCK_OTHERS", (Uri) null);
                        intent.addFlags(268435456);
                        globalActionsDialogLite.mContext.startActivity(intent);
                    } else {
                        GlobalActionsDialogLite.m2291$$Nest$mchangeAirplaneModeSystemSetting(globalActionsDialogLite, z);
                    }
                    break;
                default:
                    GlobalActionsDialogLite globalActionsDialogLite2 = this.this$0;
                    if (!z) {
                        globalActionsDialogLite2.mAudioManager.setRingerMode(2);
                    } else {
                        globalActionsDialogLite2.mAudioManager.setRingerMode(0);
                    }
                    break;
            }
            switch (this.$r8$classId) {
                case 0:
                    GlobalActionsDialogLite globalActionsDialogLite3 = this.this$0;
                    if (globalActionsDialogLite3.mHasTelephonyCalling && !((Boolean) TelephonyProperties.in_ecm_mode().orElse(Boolean.FALSE)).booleanValue()) {
                        ToggleState toggleState = z ? ToggleState.TurningOn : ToggleState.TurningOff;
                        this.mState = toggleState;
                        globalActionsDialogLite3.mAirplaneState = toggleState;
                    }
                    break;
                default:
                    this.mState = z ? ToggleState.On : ToggleState.Off;
                    break;
            }
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            switch (this.$r8$classId) {
            }
            return false;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showDuringKeyguard() {
            switch (this.$r8$classId) {
            }
            return true;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AirplaneModeAction(GlobalActionsDialogLite globalActionsDialogLite, int i) {
            this(com.android.wm.shell.R.drawable.ic_lock_airplane_mode_enabled, com.android.wm.shell.R.drawable.ic_lock_airplane_mode_disabled, R.string.gpsVerifYes, R.string.gpsVerifNo);
            this.$r8$classId = i;
            switch (i) {
                case 1:
                    this.this$0 = globalActionsDialogLite;
                    this(R.drawable.ic_btn_round_more_normal, R.drawable.ic_btn_round_more_disabled, R.string.global_actions_toggle_airplane_mode, R.string.global_actions_airplane_mode_on_status);
                    break;
                default:
                    this.this$0 = globalActionsDialogLite;
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SilentModeTriStateAction implements Action, View.OnClickListener {
        public static final int[] ITEM_IDS = {R.id.overflow_menu_presenter, R.id.overlay, R.id.overlay_display_window_texture};
        public AudioManager mAudioManager;
        public AnonymousClass2 mHandler;

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final View create(Context context, View view, ViewGroup viewGroup, LayoutInflater layoutInflater) {
            View viewInflate = layoutInflater.inflate(R.layout.global_actions_silent_mode, viewGroup, false);
            int ringerMode = this.mAudioManager.getRingerMode();
            int i = 0;
            while (i < 3) {
                View viewFindViewById = viewInflate.findViewById(ITEM_IDS[i]);
                viewFindViewById.setSelected(ringerMode == i);
                viewFindViewById.setTag(Integer.valueOf(i));
                viewFindViewById.setOnClickListener(this);
                i++;
            }
            return viewInflate;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final Drawable getIcon(Context context) {
            return null;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final CharSequence getMessage() {
            return null;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final int getMessageResId() {
            return 0;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean isEnabled() {
            return true;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (view.getTag() instanceof Integer) {
                this.mAudioManager.setRingerMode(((Integer) view.getTag()).intValue());
                sendEmptyMessageDelayed(0, 300L);
            }
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return false;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showDuringKeyguard() {
            return true;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
        }
    }
}
