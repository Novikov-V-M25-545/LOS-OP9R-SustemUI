package com.android.systemui.shade;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.TextView;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.keyguard.AlphaOptimizedLinearLayout;
import com.android.keyguard.CarrierTextManager;
import com.android.settingslib.AccessibilityContentDescriptions;
import com.android.settingslib.mobile.TelephonyIcons;
import com.android.systemui.Dumpable;
import com.android.systemui.battery.BatteryMeterViewController;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.demomode.DemoMode;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.privacy.OngoingPrivacyChip;
import com.android.systemui.privacy.PrivacyItemController;
import com.android.systemui.qs.HeaderPrivacyIconsController;
import com.android.systemui.qs.HeaderPrivacyIconsController$onParentVisible$1;
import com.android.systemui.shade.carrier.CellSignalState;
import com.android.systemui.shade.carrier.ShadeCarrier;
import com.android.systemui.shade.carrier.ShadeCarrierGroup;
import com.android.systemui.shade.carrier.ShadeCarrierGroupController;
import com.android.systemui.shade.carrier.ShadeCarrierGroupController$$ExternalSyntheticLambda0;
import com.android.systemui.shade.carrier.ShadeCarrierGroupController$$ExternalSyntheticLambda3;
import com.android.systemui.shade.carrier.ShadeCarrierGroupController$$ExternalSyntheticLambda4;
import com.android.systemui.shade.carrier.ShadeCarrierGroupControllerLogger;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.connectivity.NetworkControllerImpl;
import com.android.systemui.statusbar.connectivity.ui.MobileContextProvider;
import com.android.systemui.statusbar.data.repository.StatusBarContentInsetsProviderStore;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import com.android.systemui.statusbar.phone.HoverTheme;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.phone.StatusOverlayHoverListener;
import com.android.systemui.statusbar.phone.StatusOverlayHoverListenerFactory;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import com.android.systemui.statusbar.pipeline.StatusBarPipelineFlags;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileUiAdapter;
import com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconsBinder;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SystemStatusIconsLayoutHelper;
import com.android.systemui.statusbar.policy.Clock;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.NextAlarmControllerImpl;
import com.android.systemui.statusbar.policy.VariableDateView;
import com.android.systemui.statusbar.policy.VariableDateViewController;
import com.android.systemui.statusbar.policy.VariableDateViewController$onMeasureListener$1;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.time.SystemClock;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeHeaderController extends ViewController implements Dumpable {
    public static final Intent DEFAULT_CLOCK_INTENT = new Intent("android.intent.action.SHOW_ALARMS");
    public final ActivityStarter activityStarter;
    public List carrierIconSlots;
    public final ShadeHeaderController$updateListeners$1 chipVisibilityListener;
    public final Clock clock;
    public final CombinedShadeHeadersConstraintManagerImpl combinedShadeHeadersConstraintManager;
    public final ConfigurationController configurationController;
    public final ShadeHeaderController$configurationControllerListener$1 configurationControllerListener;
    public final Context context;
    public boolean customizing;
    public DisplayCutout cutout;
    public final TextView date;
    public final DemoModeController demoModeController;
    public final ShadeHeaderController$demoModeReceiver$1 demoModeReceiver;
    public final DumpManager dumpManager;
    public final MotionLayout header;
    public final StatusIconContainer iconContainer;
    public TintedIconManager iconManager;
    public final ShadeHeaderController$insetListener$1 insetListener;
    public boolean largeScreenActive;
    public WindowInsets lastInsets;
    public final ShadeCarrierGroup mShadeCarrierGroup;
    public ShadeCarrierGroupController mShadeCarrierGroupController;
    public final ShadeHeaderController$nextAlarmCallback$1 nextAlarmCallback;
    public final NextAlarmControllerImpl nextAlarmController;
    public PendingIntent nextAlarmIntent;
    public final HeaderPrivacyIconsController privacyIconsController;
    public final QsBatteryModeController qsBatteryModeController;
    public boolean qsDisabled;
    public float qsExpandedFraction;
    public int qsScrollY;
    public boolean qsVisible;
    public final ShadeCarrierGroupController.Builder shadeCarrierGroupControllerBuilder;
    public NotificationPanelViewController$$ExternalSyntheticLambda27 shadeCollapseAction;
    public final Lazy shadeDisplaysRepositoryLazy;
    public float shadeExpandedFraction;
    public final StateFlowImpl showBatteryEstimate;
    public boolean singleCarrier;
    public final StatusBarContentInsetsProviderStore statusBarContentInsetsProviderStore;
    public final StatusBarIconController statusBarIconController;
    public final StatusOverlayHoverListenerFactory statusOverlayHoverListenerFactory;
    public final View systemIconsHoverContainer;
    public final TintedIconManager.Factory tintedIconManagerFactory;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass28 unifiedBatteryViewModelFactory;
    public final VariableDateViewController.Factory variableDateViewControllerFactory;
    public boolean visible;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CustomizerAnimationListener extends AnimatorListenerAdapter {
        public final boolean enteringCustomizing;

        public CustomizerAnimationListener(boolean z) {
            this.enteringCustomizing = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            ShadeHeaderController.this.header.animate().setListener(null);
            if (this.enteringCustomizing) {
                ShadeHeaderController shadeHeaderController = ShadeHeaderController.this;
                if (!shadeHeaderController.customizing) {
                    shadeHeaderController.customizing = true;
                    shadeHeaderController.updateVisibility$1();
                }
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            if (this.enteringCustomizing) {
                return;
            }
            ShadeHeaderController shadeHeaderController = ShadeHeaderController.this;
            if (shadeHeaderController.customizing) {
                shadeHeaderController.customizing = false;
                shadeHeaderController.updateVisibility$1();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.ShadeHeaderController$onInit$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ShadeHeaderController this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.activityStarter.postStartActivityDismissingKeyguard(new Intent("android.intent.action.POWER_USAGE_SUMMARY"), 0);
                    break;
                case 1:
                    this.this$0.launchClockActivity$frameworks__base__packages__SystemUI__android_common__SystemUI_core();
                    break;
                default:
                    NotificationPanelViewController$$ExternalSyntheticLambda27 notificationPanelViewController$$ExternalSyntheticLambda27 = this.this$0.shadeCollapseAction;
                    if (notificationPanelViewController$$ExternalSyntheticLambda27 != null) {
                        notificationPanelViewController$$ExternalSyntheticLambda27.run();
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.ShadeHeaderController$onViewAttached$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnLayoutChangeListener {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            view.setPivotX(view.isLayoutRtl() ? view.getWidth() : 0.0f);
            view.setPivotY(view.getHeight() / 2);
        }
    }

    public ShadeHeaderController(MotionLayout motionLayout, StatusBarIconController statusBarIconController, TintedIconManager.Factory factory, HeaderPrivacyIconsController headerPrivacyIconsController, StatusBarContentInsetsProviderStore statusBarContentInsetsProviderStore, ConfigurationController configurationController, Context context, Lazy lazy, VariableDateViewController.Factory factory2, BatteryMeterViewController batteryMeterViewController, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass28 anonymousClass28, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass29 anonymousClass29, DumpManager dumpManager, ShadeCarrierGroupController.Builder builder, CombinedShadeHeadersConstraintManagerImpl combinedShadeHeadersConstraintManagerImpl, DemoModeController demoModeController, QsBatteryModeController qsBatteryModeController, NextAlarmControllerImpl nextAlarmControllerImpl, ActivityStarter activityStarter, StatusOverlayHoverListenerFactory statusOverlayHoverListenerFactory) {
        super(motionLayout);
        this.header = motionLayout;
        this.statusBarIconController = statusBarIconController;
        this.tintedIconManagerFactory = factory;
        this.privacyIconsController = headerPrivacyIconsController;
        this.statusBarContentInsetsProviderStore = statusBarContentInsetsProviderStore;
        this.configurationController = configurationController;
        this.context = context;
        this.shadeDisplaysRepositoryLazy = lazy;
        this.variableDateViewControllerFactory = factory2;
        this.unifiedBatteryViewModelFactory = anonymousClass28;
        this.dumpManager = dumpManager;
        this.shadeCarrierGroupControllerBuilder = builder;
        this.combinedShadeHeadersConstraintManager = combinedShadeHeadersConstraintManagerImpl;
        this.demoModeController = demoModeController;
        this.qsBatteryModeController = qsBatteryModeController;
        this.nextAlarmController = nextAlarmControllerImpl;
        this.activityStarter = activityStarter;
        this.statusOverlayHoverListenerFactory = statusOverlayHoverListenerFactory;
        this.clock = (Clock) motionLayout.requireViewById(R.id.clock);
        this.date = (TextView) motionLayout.requireViewById(R.id.date);
        this.iconContainer = (StatusIconContainer) motionLayout.requireViewById(R.id.statusIcons);
        this.mShadeCarrierGroup = (ShadeCarrierGroup) motionLayout.requireViewById(R.id.carrier_group);
        this.systemIconsHoverContainer = motionLayout.requireViewById(R.id.hover_system_icons_container);
        this.showBatteryEstimate = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.shadeExpandedFraction = -1.0f;
        this.qsExpandedFraction = -1.0f;
        ShadeHeaderController$insetListener$1 shadeHeaderController$insetListener$1 = new ShadeHeaderController$insetListener$1();
        shadeHeaderController$insetListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.insetListener = shadeHeaderController$insetListener$1;
        ShadeHeaderController$demoModeReceiver$1 shadeHeaderController$demoModeReceiver$1 = new ShadeHeaderController$demoModeReceiver$1();
        shadeHeaderController$demoModeReceiver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.demoModeReceiver = shadeHeaderController$demoModeReceiver$1;
        ShadeHeaderController$updateListeners$1 shadeHeaderController$updateListeners$1 = new ShadeHeaderController$updateListeners$1();
        shadeHeaderController$updateListeners$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.chipVisibilityListener = shadeHeaderController$updateListeners$1;
        ShadeHeaderController$configurationControllerListener$1 shadeHeaderController$configurationControllerListener$1 = new ShadeHeaderController$configurationControllerListener$1();
        shadeHeaderController$configurationControllerListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationControllerListener = shadeHeaderController$configurationControllerListener$1;
        ShadeHeaderController$nextAlarmCallback$1 shadeHeaderController$nextAlarmCallback$1 = new ShadeHeaderController$nextAlarmCallback$1();
        shadeHeaderController$nextAlarmCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.nextAlarmCallback = shadeHeaderController$nextAlarmCallback$1;
    }

    public static final void access$updateColors(ShadeHeaderController shadeHeaderController) {
        shadeHeaderController.clock.setTextAppearance(R.style.TextAppearance_QS_Status);
        shadeHeaderController.date.setTextAppearance(R.style.TextAppearance_QS_Status);
        ShadeCarrierGroup shadeCarrierGroup = shadeHeaderController.mShadeCarrierGroup;
        MotionLayout motionLayout = shadeHeaderController.header;
        int color = motionLayout.getContext().getColor(R.color.shade_header_text_color);
        int color2 = motionLayout.getContext().getColor(R.color.shade_header_text_color_bg);
        ((TextView) shadeCarrierGroup.findViewById(R.id.no_carrier_text)).setTextAppearance(R.style.TextAppearance_QS_Status);
        ((ShadeCarrier) shadeCarrierGroup.findViewById(R.id.carrier1)).updateTextAppearanceAndTint(color, color2);
        ((ShadeCarrier) shadeCarrierGroup.findViewById(R.id.carrier2)).updateTextAppearanceAndTint(color, color2);
        ((ShadeCarrier) shadeCarrierGroup.findViewById(R.id.carrier3)).updateTextAppearanceAndTint(color, color2);
        TintedIconManager tintedIconManager = shadeHeaderController.iconManager;
        if (tintedIconManager == null) {
            tintedIconManager = null;
        }
        tintedIconManager.setTint(motionLayout.getContext().getColor(R.color.shade_header_text_color), motionLayout.getContext().getColor(R.color.shade_header_text_color_bg));
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "visible: ", this.visible);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "shadeExpanded: ", this.qsVisible);
        printWriter.println("shadeExpandedFraction: " + this.shadeExpandedFraction);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "active: ", this.largeScreenActive);
        printWriter.println("qsExpandedFraction: " + this.qsExpandedFraction);
        printWriter.println("qsScrollY: " + this.qsScrollY);
        int i = this.header.mCurrentState;
        printWriter.println("currentState: ".concat(i == R.id.qqs_header_constraint ? "QQS Header" : i == R.id.qs_header_constraint ? "QS Header" : i == R.id.large_screen_header_constraint ? "Large Screen Header" : SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Unknown state ")));
    }

    public final void launchClockActivity$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        PendingIntent pendingIntent = this.nextAlarmIntent;
        ActivityStarter activityStarter = this.activityStarter;
        if (pendingIntent != null) {
            activityStarter.postStartActivityDismissingKeyguard(pendingIntent);
        } else {
            activityStarter.postStartActivityDismissingKeyguard(DEFAULT_CLOCK_INTENT, 0);
        }
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [com.android.systemui.statusbar.policy.VariableDateViewController$intentReceiver$1] */
    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        VariableDateView variableDateView = (VariableDateView) this.date;
        VariableDateViewController.Factory factory = this.variableDateViewControllerFactory;
        SystemClock systemClock = factory.systemClock;
        BroadcastDispatcher broadcastDispatcher = factory.broadcastDispatcher;
        ShadeInteractor shadeInteractor = factory.shadeInteractor;
        ShadeLogger shadeLogger = factory.shadeLogger;
        Handler handler = factory.handler;
        final VariableDateViewController variableDateViewController = new VariableDateViewController(variableDateView);
        variableDateViewController.systemClock = systemClock;
        variableDateViewController.broadcastDispatcher = broadcastDispatcher;
        variableDateViewController.shadeInteractor = shadeInteractor;
        variableDateViewController.shadeLogger = shadeLogger;
        variableDateViewController.timeTickHandler = handler;
        variableDateViewController.datePattern = variableDateView.longerPattern;
        variableDateViewController.lastWidth = Integer.MAX_VALUE;
        variableDateViewController.lastText = "";
        variableDateViewController.currentTime = new Date();
        variableDateViewController.intentReceiver = new BroadcastReceiver() { // from class: com.android.systemui.statusbar.policy.VariableDateViewController$intentReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                String action = intent.getAction();
                if ("android.intent.action.LOCALE_CHANGED".equals(action) || "android.intent.action.TIMEZONE_CHANGED".equals(action)) {
                    VariableDateViewController variableDateViewController2 = variableDateViewController;
                    variableDateViewController2.dateFormat = null;
                    variableDateViewController2.shadeLogger.d("VariableDateViewController received intent to refresh date format");
                }
                Handler handler2 = ((VariableDateView) variableDateViewController.mView).getHandler();
                if (handler2 == null) {
                    variableDateViewController.shadeLogger.d("VariableDateViewController received intent but handler was null");
                    return;
                }
                if ("android.intent.action.TIME_TICK".equals(action) || "android.intent.action.TIME_SET".equals(action) || "android.intent.action.TIMEZONE_CHANGED".equals(action) || "android.intent.action.LOCALE_CHANGED".equals(action)) {
                    VariableDateViewController variableDateViewController3 = variableDateViewController;
                    VariableDateViewController$intentReceiver$1$onReceive$1 variableDateViewController$intentReceiver$1$onReceive$1 = new VariableDateViewController$intentReceiver$1$onReceive$1();
                    variableDateViewController$intentReceiver$1$onReceive$1.$tmp0 = variableDateViewController3;
                    VarHandle.storeStoreFence();
                    handler2.post(variableDateViewController$intentReceiver$1$onReceive$1);
                }
            }
        };
        VariableDateViewController$onMeasureListener$1 variableDateViewController$onMeasureListener$1 = new VariableDateViewController$onMeasureListener$1();
        variableDateViewController$onMeasureListener$1.this$0 = variableDateViewController;
        VarHandle.storeStoreFence();
        variableDateViewController.onMeasureListener = variableDateViewController$onMeasureListener$1;
        VarHandle.storeStoreFence();
        variableDateViewController.init();
        MotionLayout motionLayout = this.header;
        int color = motionLayout.getContext().getColor(R.color.shade_header_text_color);
        int color2 = motionLayout.getContext().getColor(R.color.shade_header_text_color_bg);
        TintedIconManager tintedIconManagerCreate = this.tintedIconManagerFactory.create(this.iconContainer, StatusBarLocation.QS);
        this.iconManager = tintedIconManagerCreate;
        tintedIconManagerCreate.setTint(color, color2);
        SystemStatusIconsLayoutHelper.configurePaddingForNewStatusBarIcons((AlphaOptimizedLinearLayout) this.mView.requireViewById(R.id.statusIcons));
        ComposeView composeView = new ComposeView(this.mView.getContext(), null, 0, 6, null);
        int i = 0;
        ShadeHeaderController$$ExternalSyntheticLambda0 shadeHeaderController$$ExternalSyntheticLambda0 = new ShadeHeaderController$$ExternalSyntheticLambda0(i);
        shadeHeaderController$$ExternalSyntheticLambda0.f$0 = composeView;
        shadeHeaderController$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        composeView.setContent$1(ComposableLambdaKt.composableLambdaInstance(862573779, true, shadeHeaderController$$ExternalSyntheticLambda0));
        ((ViewGroup) this.mView.requireViewById(R.id.hover_system_icons_container)).addView(composeView, -1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        composeView.setOnClickListener(anonymousClass2);
        this.carrierIconSlots = Arrays.asList(motionLayout.getContext().getString(android.R.string.sync_binding_label), motionLayout.getContext().getString(android.R.string.test_harness_mode_notification_title));
        ShadeCarrierGroupController.Builder builder = this.shadeCarrierGroupControllerBuilder;
        builder.getClass();
        ActivityStarter activityStarter = builder.mActivityStarter;
        Handler handler2 = builder.mHandler;
        Looper looper = builder.mLooper;
        ShadeCarrierGroupControllerLogger shadeCarrierGroupControllerLogger = builder.mLogger;
        NetworkControllerImpl networkControllerImpl = builder.mNetworkController;
        CarrierTextManager.Builder builder2 = builder.mCarrierTextControllerBuilder;
        Context context = builder.mContext;
        ShadeCarrierGroupController.SubscriptionManagerSlotIndexResolver subscriptionManagerSlotIndexResolver = builder.mSlotIndexResolver;
        MobileUiAdapter mobileUiAdapter = builder.mMobileUiAdapter;
        MobileContextProvider mobileContextProvider = builder.mMobileContextProvider;
        StatusBarPipelineFlags statusBarPipelineFlags = builder.mStatusBarPipelineFlags;
        ShadeCarrierGroupController shadeCarrierGroupController = new ShadeCarrierGroupController();
        shadeCarrierGroupController.mInfos = new CellSignalState[3];
        View[] viewArr = new View[2];
        shadeCarrierGroupController.mCarrierDividers = viewArr;
        shadeCarrierGroupController.mCarrierGroups = new ShadeCarrier[]{(ShadeCarrier) shadeCarrierGroup.findViewById(R.id.carrier1), (ShadeCarrier) shadeCarrierGroup.findViewById(R.id.carrier2), (ShadeCarrier) shadeCarrierGroup.findViewById(R.id.carrier3)};
        shadeCarrierGroupController.mLastSignalLevel = new int[3];
        shadeCarrierGroupController.mLastSignalLevelDescription = new String[3];
        ShadeCarrierGroupController.AnonymousClass1 anonymousClass1 = new ShadeCarrierGroupController.AnonymousClass1();
        anonymousClass1.this$0 = shadeCarrierGroupController;
        VarHandle.storeStoreFence();
        shadeCarrierGroupController.mSignalCallback = anonymousClass1;
        new ArrayList();
        shadeCarrierGroupController.mContext = context;
        shadeCarrierGroupController.mActivityStarter = activityStarter;
        shadeCarrierGroupController.mBgHandler = handler2;
        shadeCarrierGroupController.mLogger = shadeCarrierGroupControllerLogger;
        shadeCarrierGroupController.mNetworkController = networkControllerImpl;
        shadeCarrierGroupController.mStatusBarPipelineFlags = statusBarPipelineFlags;
        builder2.mShowAirplaneMode = false;
        builder2.mShowMissingSim = false;
        builder2.mDebugLocation = "Shade";
        shadeCarrierGroupController.mCarrierTextManager = builder2.build();
        shadeCarrierGroupController.mSlotIndexResolver = subscriptionManagerSlotIndexResolver;
        ShadeCarrierGroupController$$ExternalSyntheticLambda3 shadeCarrierGroupController$$ExternalSyntheticLambda3 = new ShadeCarrierGroupController$$ExternalSyntheticLambda3();
        shadeCarrierGroupController$$ExternalSyntheticLambda3.f$0 = shadeCarrierGroupController;
        VarHandle.storeStoreFence();
        ShadeCarrierGroup shadeCarrierGroup = this.mShadeCarrierGroup;
        TextView textView = (TextView) shadeCarrierGroup.findViewById(R.id.no_carrier_text);
        shadeCarrierGroupController.mNoSimTextView = textView;
        textView.setOnClickListener(shadeCarrierGroupController$$ExternalSyntheticLambda3);
        ShadeCarrierGroupController$$ExternalSyntheticLambda4 shadeCarrierGroupController$$ExternalSyntheticLambda4 = new ShadeCarrierGroupController$$ExternalSyntheticLambda4();
        shadeCarrierGroupController$$ExternalSyntheticLambda4.f$0 = shadeCarrierGroupController;
        VarHandle.storeStoreFence();
        ShadeCarrierGroupController$$ExternalSyntheticLambda0 shadeCarrierGroupController$$ExternalSyntheticLambda0 = new ShadeCarrierGroupController$$ExternalSyntheticLambda0(1);
        shadeCarrierGroupController$$ExternalSyntheticLambda0.f$0 = shadeCarrierGroupController;
        VarHandle.storeStoreFence();
        ShadeCarrierGroupController.H h = new ShadeCarrierGroupController.H(looper);
        h.mUpdateCarrierInfo = shadeCarrierGroupController$$ExternalSyntheticLambda4;
        h.mUpdateState = shadeCarrierGroupController$$ExternalSyntheticLambda0;
        shadeCarrierGroupController.mMainHandler = h;
        ShadeCarrierGroupController.Callback callback = new ShadeCarrierGroupController.Callback();
        callback.mHandler = h;
        shadeCarrierGroupController.mCallback = callback;
        shadeCarrierGroupController.mMobileContextProvider = mobileContextProvider;
        MobileIconsViewModel mobileIconsViewModel = mobileUiAdapter.mobileIconsViewModel;
        shadeCarrierGroupController.mMobileIconsViewModel = mobileIconsViewModel;
        if (((FeatureFlagsClassicDebug) statusBarPipelineFlags.featureFlags).isEnabledInternal(Flags.NEW_SHADE_CARRIER_GROUP_MOBILE_ICONS)) {
            mobileUiAdapter.shadeCarrierGroupController = shadeCarrierGroupController;
            MobileIconsBinder.bind(shadeCarrierGroup, mobileIconsViewModel);
        }
        viewArr[0] = shadeCarrierGroup.findViewById(R.id.shade_carrier_divider1);
        viewArr[1] = shadeCarrierGroup.findViewById(R.id.shade_carrier_divider2);
        for (int i2 = 0; i2 < 3; i2++) {
            shadeCarrierGroupController.mInfos[i2] = new CellSignalState(false, R.drawable.ic_shade_no_calling_sms, context.getText(R.string.accessibility_no_calling).toString(), "", false);
            shadeCarrierGroupController.mLastSignalLevel[i2] = TelephonyIcons.MOBILE_CALL_STRENGTH_ICONS[0];
            shadeCarrierGroupController.mLastSignalLevelDescription[i2] = context.getText(AccessibilityContentDescriptions.PHONE_SIGNAL_STRENGTH[0]).toString();
            shadeCarrierGroupController.mCarrierGroups[i2].setOnClickListener(shadeCarrierGroupController$$ExternalSyntheticLambda3);
        }
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (shadeCarrierGroupController.mInfos[i4].visible) {
                i3++;
            }
        }
        shadeCarrierGroupController.mIsSingleCarrier = i3 == 1;
        shadeCarrierGroup.setImportantForAccessibility(1);
        ShadeCarrierGroupController.AnonymousClass2 anonymousClass22 = new ShadeCarrierGroupController.AnonymousClass2();
        anonymousClass22.this$0 = shadeCarrierGroupController;
        VarHandle.storeStoreFence();
        shadeCarrierGroup.addOnAttachStateChangeListener(anonymousClass22);
        VarHandle.storeStoreFence();
        this.mShadeCarrierGroupController = shadeCarrierGroupController;
        HeaderPrivacyIconsController headerPrivacyIconsController = this.privacyIconsController;
        OngoingPrivacyChip ongoingPrivacyChip = headerPrivacyIconsController.privacyChip;
        HeaderPrivacyIconsController$onParentVisible$1 headerPrivacyIconsController$onParentVisible$1 = new HeaderPrivacyIconsController$onParentVisible$1();
        headerPrivacyIconsController$onParentVisible$1.this$0 = headerPrivacyIconsController;
        VarHandle.storeStoreFence();
        ongoingPrivacyChip.setOnClickListener(headerPrivacyIconsController$onParentVisible$1);
        headerPrivacyIconsController.setChipVisibility(ongoingPrivacyChip.getVisibility() == 0);
        PrivacyItemController privacyItemController = headerPrivacyIconsController.privacyItemController;
        headerPrivacyIconsController.micCameraIndicatorsEnabled = privacyItemController.privacyConfig.micCameraAvailable;
        privacyItemController.getLocationAvailable();
        headerPrivacyIconsController.updatePrivacyIconSlots();
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.privacyIconsController.chipVisibilityListener = this.chipVisibilityListener;
        updateVisibility$1();
        updateTransition$1();
        updateCarrierGroupPadding();
        this.header.setOnApplyWindowInsetsListener(this.insetListener);
        AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
        Clock clock = this.clock;
        clock.addOnLayoutChangeListener(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        clock.setOnClickListener(anonymousClass2);
        this.dumpManager.registerDumpable(this);
        this.configurationController.addCallback(this.configurationControllerListener);
        this.demoModeController.addCallback((DemoMode) this.demoModeReceiver);
        TintedIconManager tintedIconManager = this.iconManager;
        if (tintedIconManager == null) {
            tintedIconManager = null;
        }
        ((StatusBarIconControllerImpl) this.statusBarIconController).addIconGroup(tintedIconManager);
        this.nextAlarmController.addCallback(this.nextAlarmCallback);
        View view = this.systemIconsHoverContainer;
        StatusOverlayHoverListenerFactory statusOverlayHoverListenerFactory = this.statusOverlayHoverListenerFactory;
        statusOverlayHoverListenerFactory.getClass();
        view.setOnHoverListener(new StatusOverlayHoverListener(view, statusOverlayHoverListenerFactory.configurationController, statusOverlayHoverListenerFactory.resources, FlowKt.flowOf(HoverTheme.LIGHT)));
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.clock.setOnClickListener(null);
        this.privacyIconsController.chipVisibilityListener = null;
        this.dumpManager.unregisterDumpable("ShadeHeaderController");
        this.configurationController.removeCallback(this.configurationControllerListener);
        this.demoModeController.removeCallback((DemoMode) this.demoModeReceiver);
        TintedIconManager tintedIconManager = this.iconManager;
        if (tintedIconManager == null) {
            tintedIconManager = null;
        }
        ((StatusBarIconControllerImpl) this.statusBarIconController).removeIconGroup(tintedIconManager);
        this.nextAlarmController.removeCallback(this.nextAlarmCallback);
        this.systemIconsHoverContainer.setOnHoverListener(null);
    }

    public final void simulateViewDetached$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        onViewDetached();
    }

    public final void updateBatteryMode() {
        Integer numValueOf;
        DisplayCutout displayCutout = this.cutout;
        float f = this.qsExpandedFraction;
        QsBatteryModeController qsBatteryModeController = this.qsBatteryModeController;
        StatusBarContentInsetsProvider statusBarContentInsetsProvider = (StatusBarContentInsetsProvider) qsBatteryModeController.insetsProviderStore.forDisplay(qsBatteryModeController.context.getDisplayId());
        if (f > qsBatteryModeController.fadeInStartFraction) {
            numValueOf = 3;
        } else if (statusBarContentInsetsProvider == null || f >= qsBatteryModeController.fadeOutCompleteFraction) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf((displayCutout == null || ((StatusBarContentInsetsProviderImpl) statusBarContentInsetsProvider).currentRotationHasCornerCutout() || displayCutout.getBoundingRectTop().isEmpty()) ? 3 : 1);
        }
        if (numValueOf != null) {
            UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(numValueOf.intValue() == 3, this.showBatteryEstimate, null);
        }
    }

    public final void updateCarrierGroupPadding() {
        Clock clock = this.clock;
        if (clock.isLaidOut() && !clock.isLayoutRequested()) {
            this.mShadeCarrierGroup.setPaddingRelative((int) (this.mView.getResources().getFloat(R.dimen.qqs_expand_clock_scale) * clock.getWidth()), 0, 0, 0);
        } else {
            ShadeHeaderController$updateCarrierGroupPadding$$inlined$doOnLayout$1 shadeHeaderController$updateCarrierGroupPadding$$inlined$doOnLayout$1 = new ShadeHeaderController$updateCarrierGroupPadding$$inlined$doOnLayout$1();
            shadeHeaderController$updateCarrierGroupPadding$$inlined$doOnLayout$1.this$0 = this;
            VarHandle.storeStoreFence();
            clock.addOnLayoutChangeListener(shadeHeaderController$updateCarrierGroupPadding$$inlined$doOnLayout$1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateConstraintsForInsets(androidx.constraintlayout.motion.widget.MotionLayout r9, android.view.WindowInsets r10) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ShadeHeaderController.updateConstraintsForInsets(androidx.constraintlayout.motion.widget.MotionLayout, android.view.WindowInsets):void");
    }

    public final void updateIgnoredSlots() {
        List<String> list;
        boolean z;
        boolean z2 = this.singleCarrier;
        StatusIconContainer statusIconContainer = this.iconContainer;
        if (z2 || (!this.largeScreenActive && this.qsExpandedFraction < 0.5d)) {
            List list2 = this.carrierIconSlots;
            list = list2 != null ? list2 : null;
            statusIconContainer.getClass();
            Iterator it = list.iterator();
            boolean zRemove = false;
            while (it.hasNext()) {
                zRemove |= statusIconContainer.mIgnoredSlots.remove((String) it.next());
            }
            if (zRemove) {
                statusIconContainer.requestLayout();
                return;
            }
            return;
        }
        List list3 = this.carrierIconSlots;
        list = list3 != null ? list3 : null;
        statusIconContainer.getClass();
        boolean z3 = false;
        for (String str : list) {
            if (statusIconContainer.mIgnoredSlots.contains(str)) {
                z = false;
            } else {
                statusIconContainer.mIgnoredSlots.add(str);
                z = true;
            }
            z3 |= z;
        }
        if (z3) {
            statusIconContainer.requestLayout();
        }
    }

    public final void updatePosition() {
        if (this.largeScreenActive || !this.visible) {
            return;
        }
        Trace.instantForTrack(4096L, "LargeScreenHeaderController", "updatePosition: " + this.qsExpandedFraction);
        this.header.setProgress(this.qsExpandedFraction);
        updateBatteryMode();
    }

    public final void updateQQSPaddings() {
        int dimensionPixelSize = this.mView.getResources().getDimensionPixelSize(R.dimen.status_bar_left_clock_starting_padding);
        int dimensionPixelSize2 = this.mView.getResources().getDimensionPixelSize(R.dimen.status_bar_left_clock_end_padding);
        Clock clock = this.clock;
        clock.setPaddingRelative(dimensionPixelSize, clock.getPaddingTop(), dimensionPixelSize2, clock.getPaddingBottom());
    }

    public final void updateTransition$1() {
        boolean z = this.largeScreenActive;
        MotionLayout motionLayout = this.header;
        if (z) {
            Trace.instantForTrack(4096L, "LargeScreenHeaderController", "Large screen constraints set");
            motionLayout.setTransition(R.id.large_screen_header_transition);
            this.systemIconsHoverContainer.setClickable(true);
            View view = this.systemIconsHoverContainer;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2);
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            view.setOnClickListener(anonymousClass2);
        } else {
            Trace.instantForTrack(4096L, "LargeScreenHeaderController", "Small screen constraints set");
            motionLayout.setTransition(R.id.header_transition);
            this.systemIconsHoverContainer.setOnClickListener(null);
            this.systemIconsHoverContainer.setClickable(false);
        }
        WindowInsets windowInsets = this.lastInsets;
        if (windowInsets != null) {
            updateConstraintsForInsets(motionLayout, windowInsets);
        }
        motionLayout.jumpToState(motionLayout.mBeginState);
        updatePosition();
        if (this.largeScreenActive) {
            return;
        }
        motionLayout.setScrollY(this.qsScrollY);
    }

    public final void updateVisibility$1() {
        int i = 0;
        int i2 = this.qsDisabled ? 8 : (!this.qsVisible || this.customizing) ? 4 : 0;
        MotionLayout motionLayout = this.header;
        if (motionLayout.getVisibility() != i2) {
            motionLayout.setVisibility(i2);
            boolean z = i2 == 0;
            if (this.visible == z) {
                return;
            }
            this.visible = z;
            ShadeCarrierGroupController shadeCarrierGroupController = this.mShadeCarrierGroupController;
            if (shadeCarrierGroupController == null) {
                shadeCarrierGroupController = null;
            }
            if (z != shadeCarrierGroupController.mListening) {
                shadeCarrierGroupController.mListening = z;
                Handler handler = shadeCarrierGroupController.mBgHandler;
                ShadeCarrierGroupController$$ExternalSyntheticLambda0 shadeCarrierGroupController$$ExternalSyntheticLambda0 = new ShadeCarrierGroupController$$ExternalSyntheticLambda0(i);
                shadeCarrierGroupController$$ExternalSyntheticLambda0.f$0 = shadeCarrierGroupController;
                VarHandle.storeStoreFence();
                handler.post(shadeCarrierGroupController$$ExternalSyntheticLambda0);
            }
            if (!this.visible) {
                ShadeCarrierGroupController shadeCarrierGroupController2 = this.mShadeCarrierGroupController;
                if (shadeCarrierGroupController2 == null) {
                    shadeCarrierGroupController2 = null;
                }
                shadeCarrierGroupController2.mOnSingleCarrierChangedListener = null;
                return;
            }
            ShadeCarrierGroupController shadeCarrierGroupController3 = this.mShadeCarrierGroupController;
            if (shadeCarrierGroupController3 == null) {
                shadeCarrierGroupController3 = null;
            }
            this.singleCarrier = shadeCarrierGroupController3.mIsSingleCarrier;
            updateIgnoredSlots();
            ShadeCarrierGroupController shadeCarrierGroupController4 = this.mShadeCarrierGroupController;
            ShadeCarrierGroupController shadeCarrierGroupController5 = shadeCarrierGroupController4 != null ? shadeCarrierGroupController4 : null;
            ShadeHeaderController$updateListeners$1 shadeHeaderController$updateListeners$1 = new ShadeHeaderController$updateListeners$1();
            shadeHeaderController$updateListeners$1.this$0 = this;
            VarHandle.storeStoreFence();
            shadeCarrierGroupController5.mOnSingleCarrierChangedListener = shadeHeaderController$updateListeners$1;
        }
    }
}
