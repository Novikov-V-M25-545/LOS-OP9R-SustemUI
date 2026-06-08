package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardSmartspaceInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSmartspaceViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SmartspaceSection extends KeyguardSection {
    public final Lazy blueprintInteractor;
    public final Context context;
    public LinearLayout dateView;
    public ViewGroup dateViewLargeClock;
    public RepeatWhenAttachedKt$repeatWhenAttached$1 disposableHandle;
    public final KeyguardClockViewModel keyguardClockViewModel;
    public final KeyguardRootViewModel keyguardRootViewModel;
    public final KeyguardSmartspaceInteractor keyguardSmartspaceInteractor;
    public final KeyguardSmartspaceViewModel keyguardSmartspaceViewModel;
    public final KeyguardUnlockAnimationController keyguardUnlockAnimationController;
    public int pastVisibility = -1;
    public final LockscreenSmartspaceController smartspaceController;
    public View smartspaceView;
    public AnonymousClass1 smartspaceVisibilityListener;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.view.layout.sections.SmartspaceSection$addViews$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ViewTreeObserver.OnGlobalLayoutListener {
        public /* synthetic */ SmartspaceSection this$0;

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            int visibility;
            SmartspaceSection smartspaceSection = this.this$0;
            View view = smartspaceSection.smartspaceView;
            if (view == null || smartspaceSection.pastVisibility == (visibility = view.getVisibility())) {
                return;
            }
            StateFlowImpl stateFlowImpl = smartspaceSection.keyguardSmartspaceInteractor.keyguardSmartspaceRepository._bcSmartspaceVisibility;
            Integer numValueOf = Integer.valueOf(visibility);
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, numValueOf);
            smartspaceSection.pastVisibility = visibility;
        }
    }

    public SmartspaceSection(Context context, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, KeyguardSmartspaceInteractor keyguardSmartspaceInteractor, LockscreenSmartspaceController lockscreenSmartspaceController, KeyguardUnlockAnimationController keyguardUnlockAnimationController, Lazy lazy, KeyguardRootViewModel keyguardRootViewModel) {
        this.context = context;
        this.keyguardClockViewModel = keyguardClockViewModel;
        this.keyguardSmartspaceViewModel = keyguardSmartspaceViewModel;
        this.keyguardSmartspaceInteractor = keyguardSmartspaceInteractor;
        this.smartspaceController = lockscreenSmartspaceController;
        this.keyguardUnlockAnimationController = keyguardUnlockAnimationController;
        this.blueprintInteractor = lazy;
        this.keyguardRootViewModel = keyguardRootViewModel;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void addViews(ConstraintLayout constraintLayout) {
        ViewTreeObserver viewTreeObserver;
        KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.keyguardSmartspaceViewModel;
        boolean z = keyguardSmartspaceViewModel.isSmartspaceEnabled;
        boolean z2 = keyguardSmartspaceViewModel.isDateWeatherDecoupled;
        if (z) {
            Context context = this.context;
            LockscreenSmartspaceController lockscreenSmartspaceController = this.smartspaceController;
            this.smartspaceView = lockscreenSmartspaceController.buildAndConnectView(context);
            int i = 0;
            View viewBuildAndConnectDateView = lockscreenSmartspaceController.buildAndConnectDateView(this.context, false);
            this.dateView = viewBuildAndConnectDateView instanceof LinearLayout ? (LinearLayout) viewBuildAndConnectDateView : null;
            View view = this.smartspaceView;
            this.pastVisibility = view != null ? view.getVisibility() : 8;
            constraintLayout.addView(this.smartspaceView);
            View viewBuildAndConnectWeatherView = lockscreenSmartspaceController.buildAndConnectWeatherView(this.context, true);
            View viewBuildAndConnectDateView2 = lockscreenSmartspaceController.buildAndConnectDateView(this.context, true);
            this.dateViewLargeClock = viewBuildAndConnectDateView2 instanceof ViewGroup ? (ViewGroup) viewBuildAndConnectDateView2 : null;
            LinearLayout linearLayout = this.dateView;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            ViewGroup viewGroup = this.dateViewLargeClock;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            constraintLayout.addView(this.dateViewLargeClock);
            if (z2) {
                ViewGroup viewGroup2 = this.dateViewLargeClock;
                int i2 = ((viewGroup2 == null || viewGroup2.getChildCount() != 0) ? 0 : 1) ^ 1;
                ViewGroup viewGroup3 = this.dateViewLargeClock;
                if (viewGroup3 != null) {
                    viewGroup3.addView(viewBuildAndConnectWeatherView, i2);
                }
            }
            if (z2) {
                View viewBuildAndConnectWeatherView2 = lockscreenSmartspaceController.buildAndConnectWeatherView(this.context, false);
                constraintLayout.addView(this.dateView);
                LinearLayout linearLayout2 = this.dateView;
                if (linearLayout2 != null && linearLayout2.getChildCount() == 0) {
                    i = 1;
                }
                int i3 = i ^ 1;
                LinearLayout linearLayout3 = this.dateView;
                if (linearLayout3 != null) {
                    linearLayout3.addView(viewBuildAndConnectWeatherView2, i3);
                }
            }
            View view2 = this.smartspaceView;
            this.keyguardUnlockAnimationController.lockscreenSmartspace = view2;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            this.smartspaceVisibilityListener = anonymousClass1;
            if (view2 == null || (viewTreeObserver = view2.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.addOnGlobalLayoutListener(this.smartspaceVisibilityListener);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0278  */
    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void applyConstraints(androidx.constraintlayout.widget.ConstraintSet r24) {
        /*
            Method dump skipped, instruction units count: 670
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.view.layout.sections.SmartspaceSection.applyConstraints(androidx.constraintlayout.widget.ConstraintSet):void");
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void bindData(ConstraintLayout constraintLayout) {
        KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.keyguardSmartspaceViewModel;
        if (keyguardSmartspaceViewModel.isSmartspaceEnabled) {
            RepeatWhenAttachedKt$repeatWhenAttached$1 repeatWhenAttachedKt$repeatWhenAttached$1 = this.disposableHandle;
            if (repeatWhenAttachedKt$repeatWhenAttached$1 != null) {
                repeatWhenAttachedKt$repeatWhenAttached$1.dispose();
            }
            this.disposableHandle = KeyguardSmartspaceViewBinder.bind(constraintLayout, this.keyguardClockViewModel, keyguardSmartspaceViewModel, (KeyguardBlueprintInteractor) this.blueprintInteractor.get());
        }
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void onRebuildBegin() {
        LockscreenSmartspaceController lockscreenSmartspaceController = this.smartspaceController;
        lockscreenSmartspaceController.suppressDisconnects = true;
        lockscreenSmartspaceController.disconnect();
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void onRebuildEnd() {
        LockscreenSmartspaceController lockscreenSmartspaceController = this.smartspaceController;
        lockscreenSmartspaceController.suppressDisconnects = false;
        lockscreenSmartspaceController.disconnect();
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void removeViews(ConstraintLayout constraintLayout) {
        ViewTreeObserver viewTreeObserver;
        if (this.keyguardSmartspaceViewModel.isSmartspaceEnabled) {
            for (View view : Arrays.asList(this.smartspaceView, this.dateView, this.dateViewLargeClock)) {
                if (view != null && Intrinsics.areEqual(view.getParent(), constraintLayout)) {
                    constraintLayout.removeView(view);
                }
            }
            View view2 = this.smartspaceView;
            if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this.smartspaceVisibilityListener);
            }
            this.smartspaceVisibilityListener = null;
            RepeatWhenAttachedKt$repeatWhenAttached$1 repeatWhenAttachedKt$repeatWhenAttached$1 = this.disposableHandle;
            if (repeatWhenAttachedKt$repeatWhenAttached$1 != null) {
                repeatWhenAttachedKt$repeatWhenAttached$1.dispose();
            }
        }
    }
}
