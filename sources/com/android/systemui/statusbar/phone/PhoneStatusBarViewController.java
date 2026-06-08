package com.android.systemui.statusbar.phone;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.battery.BatteryMeterView;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.ShadeLogger;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl;
import com.android.systemui.shade.display.StatusBarTouchShadeDisplayPolicy;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.data.repository.StatusBarContentInsetsProviderStore;
import com.android.systemui.statusbar.policy.Clock;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.statusbar.window.StatusBarWindowStateController;
import com.android.systemui.unfold.util.ScopedUnfoldTransitionProgressProvider;
import com.android.systemui.user.ui.viewmodel.StatusBarUserChipViewModel;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.view.ViewUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import javax.inject.Provider;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PhoneStatusBarViewController extends ViewController {
    public BatteryMeterView battery;
    public CentralSurfaces centralSurfaces;
    public Clock clock;
    public Clock clockCenter;
    public Clock clockRight;
    public StatusBarConfigurationController configurationController;
    public PhoneStatusBarViewController$configurationListener$1 configurationListener;
    public DarkIconDispatcher darkIconDispatcher;
    public View endSideContainer;
    public Lazy lazyShadeDisplaysRepository;
    public Lazy lazyStatusBarShadeDisplayPolicy;
    public PanelExpansionInteractor panelExpansionInteractor;
    public ScopedUnfoldTransitionProgressProvider progressProvider;
    public ShadeController shadeController;
    public ShadeLogger shadeLogger;
    public ShadeModeInteractorImpl shadeModeInteractor;
    public ShadeViewController shadeViewController;
    public View startSideContainer;
    public Provider statusBarLongPressGestureDetector;
    public StatusBarWindowControllerStore statusBarWindowControllerStore;
    public StatusBarWindowStateController statusBarWindowStateController;
    public StatusOverlayHoverListenerFactory statusOverlayHoverListenerFactory;
    public ViewUtil viewUtil;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public CentralSurfaces centralSurfaces;
        public DarkIconDispatcher darkIconDispatcher;
        public Lazy lazyShadeDisplaysRepository;
        public Lazy lazyStatusBarShadeDisplayPolicy;
        public PanelExpansionInteractor panelExpansionInteractor;
        public Optional progressProvider;
        public ShadeController shadeController;
        public ShadeLogger shadeLogger;
        public ShadeModeInteractorImpl shadeModeInteractor;
        public ShadeViewController shadeViewController;
        public StatusBarConfigurationController statusBarConfigurationController;
        public StatusBarContentInsetsProviderStore statusBarContentInsetsProviderStore;
        public Provider statusBarLongPressGestureDetector;
        public StatusBarWindowControllerStore statusBarWindowControllerStore;
        public StatusBarWindowStateController statusBarWindowStateController;
        public StatusOverlayHoverListenerFactory statusOverlayHoverListenerFactory;
        public StatusBarUserChipViewModel userChipViewModel;
        public ViewUtil viewUtil;
        public Provider windowRootView;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PhoneStatusBarViewTouchHandler implements Gefingerpoken {
        public List cachedEvents;
        public /* synthetic */ PhoneStatusBarViewController this$0;

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            PhoneStatusBarViewController phoneStatusBarViewController = this.this$0;
            if (motionEvent.getAction() == 0) {
                PhoneStatusBarViewController.access$dispatchEventToShadeDisplayPolicy(phoneStatusBarViewController, motionEvent);
            }
            return phoneStatusBarViewController.shadeViewController.handleExternalInterceptTouch(motionEvent);
        }

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            PhoneStatusBarViewController phoneStatusBarViewController = this.this$0;
            ShadeLogger shadeLogger = phoneStatusBarViewController.shadeLogger;
            ShadeViewController shadeViewController = phoneStatusBarViewController.shadeViewController;
            CentralSurfaces centralSurfaces = phoneStatusBarViewController.centralSurfaces;
            if (phoneStatusBarViewController.statusBarWindowStateController.windowState == 0) {
                ((CentralSurfacesImpl) centralSurfaces).setInteracting(1, !(motionEvent.getAction() == 1 || motionEvent.getAction() == 3) || phoneStatusBarViewController.shadeController.isExpandedVisible());
            }
            if (!((CentralSurfacesImpl) centralSurfaces).mCommandQueue.panelsEnabled()) {
                if (motionEvent.getAction() == 0) {
                    String.format(MutableVectorKt$$ExternalSyntheticOutline0.m((int) motionEvent.getX(), (int) motionEvent.getY(), "onTouchForwardedFromStatusBar: panel disabled, ignoring touch at (", ",", ")"), Arrays.copyOf(new Object[0], 0));
                }
                return false;
            }
            if (motionEvent.getAction() == 0) {
                if (!shadeViewController.isViewEnabled()) {
                    shadeLogger.logMotionEvent(motionEvent, "onTouchForwardedFromStatusBar: panel view disabled");
                    return true;
                }
                if (phoneStatusBarViewController.panelExpansionInteractor.isFullyCollapsed() && motionEvent.getY() < 1.0f) {
                    shadeLogger.logMotionEvent(motionEvent, "top edge touch ignored");
                    return true;
                }
            }
            return shadeViewController.handleExternalTouch(motionEvent);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.PhoneStatusBarViewController$createClickListener$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnTouchListener {
        public /* synthetic */ GestureDetector $gestureDetector;
        public /* synthetic */ Function0 $onClick;
        public /* synthetic */ View $v;
        public /* synthetic */ PhoneStatusBarViewController this$0;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getSource() != 8194) {
                return this.$gestureDetector.onTouchEvent(motionEvent);
            }
            if (motionEvent.getAction() == 1) {
                PhoneStatusBarViewController.access$dispatchEventToShadeDisplayPolicy(this.this$0, motionEvent);
                this.$v.performClick();
                this.$onClick.invoke();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.PhoneStatusBarViewController$onViewAttached$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C07941 implements BooleanSupplier {
        public /* synthetic */ PhoneStatusBarViewController this$0;

        @Override // java.util.function.BooleanSupplier
        public final boolean getAsBoolean() {
            return Objects.nonNull(ShadeWindowGoesAround.FLAG.isTrue() ? (StatusBarTouchShadeDisplayPolicy) ((ShadeDisplaysRepositoryImpl) this.this$0.lazyShadeDisplaysRepository.get()).policy.$$delegate_0.getValue() : null);
        }
    }

    public static final void access$dispatchEventToShadeDisplayPolicy(PhoneStatusBarViewController phoneStatusBarViewController, MotionEvent motionEvent) {
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            ((StatusBarTouchShadeDisplayPolicy) phoneStatusBarViewController.lazyStatusBarShadeDisplayPolicy.get()).onStatusBarOrLauncherTouched(motionEvent, ((PhoneStatusBarView) phoneStatusBarViewController.mView).getWidth());
        }
    }

    public final AnonymousClass1 createClickListener(final View view, final Function0 function0) {
        GestureDetector gestureDetector = new GestureDetector(((PhoneStatusBarView) this.mView).getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.statusbar.phone.PhoneStatusBarViewController$createClickListener$gestureDetector$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                PhoneStatusBarViewController.access$dispatchEventToShadeDisplayPolicy(this.this$0, motionEvent);
                view.performClick();
                function0.invoke();
                return true;
            }
        });
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$v = view;
        anonymousClass1.$onClick = function0;
        anonymousClass1.$gestureDetector = gestureDetector;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0163  */
    @Override // com.android.systemui.util.ViewController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onViewAttached() {
        /*
            Method dump skipped, instruction units count: 529
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.PhoneStatusBarViewController.onViewAttached():void");
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewDetached() {
        DarkIconDispatcher darkIconDispatcher = this.darkIconDispatcher;
        BatteryMeterView batteryMeterView = this.battery;
        if (batteryMeterView == null) {
            batteryMeterView = null;
        }
        darkIconDispatcher.removeDarkReceiver(batteryMeterView);
        Clock clock = this.clock;
        if (clock == null) {
            clock = null;
        }
        darkIconDispatcher.removeDarkReceiver(clock);
        Clock clock2 = this.clockCenter;
        if (clock2 == null) {
            clock2 = null;
        }
        darkIconDispatcher.removeDarkReceiver(clock2);
        Clock clock3 = this.clockRight;
        if (clock3 == null) {
            clock3 = null;
        }
        darkIconDispatcher.removeDarkReceiver(clock3);
        View view = this.startSideContainer;
        if (view == null) {
            view = null;
        }
        view.setOnHoverListener(null);
        View view2 = this.endSideContainer;
        if (view2 == null) {
            view2 = null;
        }
        view2.setOnHoverListener(null);
        ScopedUnfoldTransitionProgressProvider scopedUnfoldTransitionProgressProvider = this.progressProvider;
        if (scopedUnfoldTransitionProgressProvider != null) {
            scopedUnfoldTransitionProgressProvider.setReadyToHandleTransition(false);
        }
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            return;
        }
        StatusBarConfigurationController statusBarConfigurationController = this.configurationController;
        PhoneStatusBarViewController$configurationListener$1 phoneStatusBarViewController$configurationListener$1 = this.configurationListener;
        ConfigurationControllerImpl configurationControllerImpl = (ConfigurationControllerImpl) statusBarConfigurationController;
        configurationControllerImpl.getClass();
        configurationControllerImpl.removeCallback((ConfigurationController.ConfigurationListener) phoneStatusBarViewController$configurationListener$1);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
    }
}
