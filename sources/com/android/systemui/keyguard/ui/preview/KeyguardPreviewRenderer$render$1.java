package com.android.systemui.keyguard.ui.preview;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.view.Display;
import android.view.DisplayInfo;
import android.view.LayoutInflater;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.animation.view.LaunchableImageView;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.keyguard.ui.binder.KeyguardPreviewClockViewBinder;
import com.android.systemui.keyguard.ui.binder.KeyguardPreviewSmartspaceViewBinder;
import com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder;
import com.android.systemui.keyguard.ui.view.KeyguardRootView;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultShortcutsSection;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordancesCombinedViewModel;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardPreviewRenderer$render$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardPreviewRenderer this$0;

    public /* synthetic */ KeyguardPreviewRenderer$render$1(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Type inference failed for: r4v32, types: [android.content.BroadcastReceiver, com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer$setUpClock$receiver$1] */
    @Override // java.lang.Runnable
    public final void run() {
        DisplayInfo displayInfo;
        int i = 0;
        switch (this.$r8$classId) {
            case 0:
                Context context = this.this$0.previewViewModel.interactor.repository.previewContext;
                ConstraintLayout constraintLayout = new ConstraintLayout(context);
                final KeyguardPreviewRenderer keyguardPreviewRenderer = this.this$0;
                KeyguardPreviewViewModel keyguardPreviewViewModel = keyguardPreviewRenderer.previewViewModel;
                KeyguardPreviewClockViewModel keyguardPreviewClockViewModel = keyguardPreviewRenderer.clockViewModel;
                KeyguardRootView keyguardRootView = new KeyguardRootView(context, null);
                constraintLayout.addView(keyguardRootView, new FrameLayout.LayoutParams(-1, -1));
                Rect rect = ((UdfpsOverlayParams) keyguardPreviewRenderer.udfpsOverlayInteractor.udfpsOverlayParams.$$delegate_0.getValue()).sensorBounds;
                if (!Intrinsics.areEqual(rect, new Rect())) {
                    View viewInflate = LayoutInflater.from(context).inflate(R.layout.udfps_keyguard_preview, (ViewGroup) keyguardRootView, false);
                    int i2 = KeyguardPreviewClockViewBinder.lockViewId;
                    viewInflate.setId(i2);
                    keyguardRootView.addView(viewInflate);
                    ConstraintSet constraintSet = new ConstraintSet();
                    constraintSet.clone(keyguardRootView);
                    constraintSet.constrainWidth(i2, rect.width());
                    constraintSet.constrainHeight(i2, rect.height());
                    constraintSet.connect(i2, 3, 0, 3, rect.top);
                    constraintSet.connect(i2, 6, 0, 6, rect.left);
                    constraintSet.applyTo(keyguardRootView);
                }
                Float fValueOf = Float.valueOf(1.0f);
                KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel = keyguardPreviewRenderer.quickAffordancesCombinedViewModel;
                KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder = keyguardPreviewRenderer.keyguardQuickAffordanceViewBinder;
                ConstraintSet constraintSet2 = new ConstraintSet();
                constraintSet2.clone(keyguardRootView);
                DefaultShortcutsSection defaultShortcutsSection = keyguardPreviewRenderer.defaultShortcutsSection;
                defaultShortcutsSection.addViews(keyguardRootView);
                defaultShortcutsSection.applyConstraints(constraintSet2);
                constraintSet2.applyTo(keyguardRootView);
                LaunchableImageView launchableImageView = (LaunchableImageView) keyguardRootView.findViewById(R.id.start_button);
                if (launchableImageView != null) {
                    Set set = keyguardPreviewRenderer.shortcutsBindings;
                    Flow flow = keyguardQuickAffordancesCombinedViewModel.startButton;
                    FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf = FlowKt.flowOf(fValueOf);
                    KeyguardPreviewRenderer$$ExternalSyntheticLambda2 keyguardPreviewRenderer$$ExternalSyntheticLambda2 = new KeyguardPreviewRenderer$$ExternalSyntheticLambda2(i);
                    keyguardPreviewRenderer$$ExternalSyntheticLambda2.f$0 = keyguardPreviewRenderer;
                    VarHandle.storeStoreFence();
                    set.add(keyguardQuickAffordanceViewBinder.bind(launchableImageView, flow, flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf, keyguardPreviewRenderer$$ExternalSyntheticLambda2));
                }
                LaunchableImageView launchableImageView2 = (LaunchableImageView) keyguardRootView.findViewById(R.id.end_button);
                int i3 = 1;
                if (launchableImageView2 != null) {
                    Set set2 = keyguardPreviewRenderer.shortcutsBindings;
                    Flow flow2 = keyguardQuickAffordancesCombinedViewModel.endButton;
                    FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf2 = FlowKt.flowOf(fValueOf);
                    KeyguardPreviewRenderer$$ExternalSyntheticLambda2 keyguardPreviewRenderer$$ExternalSyntheticLambda22 = new KeyguardPreviewRenderer$$ExternalSyntheticLambda2(i3);
                    keyguardPreviewRenderer$$ExternalSyntheticLambda22.f$0 = keyguardPreviewRenderer;
                    VarHandle.storeStoreFence();
                    set2.add(keyguardQuickAffordanceViewBinder.bind(launchableImageView2, flow2, flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf2, keyguardPreviewRenderer$$ExternalSyntheticLambda22));
                }
                if (!keyguardPreviewClockViewModel.interactor.repository.shouldHideClock) {
                    ?? r4 = new BroadcastReceiver() { // from class: com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer$setUpClock$receiver$1
                        @Override // android.content.BroadcastReceiver
                        public final void onReceive(Context context2, Intent intent) {
                            ClockController clockController = keyguardPreviewRenderer.clockController.clock;
                            if (clockController != null) {
                                clockController.getSmallClock().getEvents().onTimeTick();
                                clockController.getLargeClock().getEvents().onTimeTick();
                            }
                        }
                    };
                    BroadcastDispatcher broadcastDispatcher = keyguardPreviewRenderer.broadcastDispatcher;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.TIME_TICK");
                    intentFilter.addAction("android.intent.action.TIME_SET");
                    BroadcastDispatcher.registerReceiver$default(broadcastDispatcher, r4, intentFilter, null, null, 0, 60);
                    DisposableHandles disposableHandles = keyguardPreviewRenderer.disposables;
                    KeyguardPreviewRenderer$setUpClock$2 keyguardPreviewRenderer$setUpClock$2 = new KeyguardPreviewRenderer$setUpClock$2();
                    keyguardPreviewRenderer$setUpClock$2.this$0 = keyguardPreviewRenderer;
                    keyguardPreviewRenderer$setUpClock$2.$receiver = r4;
                    VarHandle.storeStoreFence();
                    disposableHandles.plusAssign(keyguardPreviewRenderer$setUpClock$2);
                    LockscreenSmartspaceController lockscreenSmartspaceController = keyguardPreviewRenderer.lockscreenSmartspaceController;
                    if (lockscreenSmartspaceController.isEnabled && lockscreenSmartspaceController.isDateWeatherDecoupled) {
                        ConstraintSet constraintSet3 = new ConstraintSet();
                        constraintSet3.clone(keyguardRootView);
                        keyguardPreviewRenderer.largeDateView = lockscreenSmartspaceController.buildAndConnectDateView(context, true);
                        keyguardPreviewRenderer.smallDateView = lockscreenSmartspaceController.buildAndConnectDateView(context, false);
                        keyguardRootView.addView(keyguardPreviewRenderer.largeDateView);
                        keyguardRootView.addView(keyguardPreviewRenderer.smallDateView);
                        constraintSet3.applyTo(keyguardRootView);
                    }
                    KeyguardPreviewSmartspaceViewBinder.bind(keyguardRootView, keyguardPreviewRenderer.smartspaceViewModel, keyguardPreviewViewModel);
                    KeyguardPreviewClockViewBinder.bind(keyguardRootView, keyguardPreviewClockViewModel, keyguardPreviewRenderer.clockRegistry, new KeyguardPreviewRenderer$setupKeyguardRootView$1(3, keyguardPreviewRenderer, KeyguardPreviewRenderer.class, "updateClockAppearance", "updateClockAppearance(Lcom/android/systemui/plugins/keyguard/ui/clocks/ClockController;Landroid/content/res/Resources;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), keyguardPreviewViewModel.buildPreviewConfig());
                }
                Display display = this.this$0.previewViewModel.interactor.repository.display;
                if (display != null) {
                    displayInfo = new DisplayInfo();
                    display.getDisplayInfo(displayInfo);
                } else {
                    displayInfo = null;
                }
                constraintLayout.measure(View.MeasureSpec.makeMeasureSpec(displayInfo != null ? displayInfo.logicalWidth : this.this$0.windowManager.getCurrentWindowMetrics().getBounds().width(), 1073741824), View.MeasureSpec.makeMeasureSpec(displayInfo != null ? displayInfo.logicalHeight : this.this$0.windowManager.getCurrentWindowMetrics().getBounds().height(), 1073741824));
                constraintLayout.layout(0, 0, constraintLayout.getMeasuredWidth(), constraintLayout.getMeasuredHeight());
                float measuredWidth = this.this$0.previewViewModel.interactor.repository.targetWidth / constraintLayout.getMeasuredWidth();
                float measuredHeight = this.this$0.previewViewModel.interactor.repository.targetHeight / constraintLayout.getMeasuredHeight();
                if (measuredWidth > measuredHeight) {
                    measuredWidth = measuredHeight;
                }
                constraintLayout.setScaleX(measuredWidth);
                constraintLayout.setScaleY(measuredWidth);
                constraintLayout.setPivotX(0.0f);
                constraintLayout.setPivotY(0.0f);
                float f = 2;
                constraintLayout.setTranslationX((this.this$0.previewViewModel.interactor.repository.targetWidth - (constraintLayout.getWidth() * measuredWidth)) / f);
                constraintLayout.setTranslationY((this.this$0.previewViewModel.interactor.repository.targetHeight - (measuredWidth * constraintLayout.getHeight())) / f);
                KeyguardPreviewRenderer keyguardPreviewRenderer2 = this.this$0;
                if (!keyguardPreviewRenderer2.isDestroyed) {
                    SurfaceControlViewHost surfaceControlViewHost = keyguardPreviewRenderer2.host;
                    (surfaceControlViewHost == null ? null : surfaceControlViewHost).setView(constraintLayout, constraintLayout.getMeasuredWidth(), constraintLayout.getMeasuredHeight());
                    break;
                }
                break;
            case 1:
                View view = this.this$0.smallDateView;
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = this.this$0.largeDateView;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                break;
            case 2:
                View view3 = this.this$0.smallDateView;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                View view4 = this.this$0.largeDateView;
                if (view4 != null) {
                    view4.setVisibility(8);
                }
                break;
            default:
                View view5 = this.this$0.smallDateView;
                if (view5 != null) {
                    view5.setVisibility(0);
                }
                View view6 = this.this$0.largeDateView;
                if (view6 != null) {
                    view6.setVisibility(8);
                }
                break;
        }
    }
}
