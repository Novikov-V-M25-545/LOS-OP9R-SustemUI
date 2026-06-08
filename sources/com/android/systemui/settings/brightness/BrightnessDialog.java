package com.android.systemui.settings.brightness;

import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import com.android.systemui.settings.brightness.BrightnessController;
import com.android.systemui.settings.brightness.BrightnessSliderController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.policy.AccessibilityManagerWrapper;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class BrightnessDialog extends ComponentActivity {
    static final int DIALOG_TIMEOUT_MILLIS = 3000;
    public final AccessibilityManagerWrapper mAccessibilityMgr;
    public final BrightnessSliderViewModel.Factory mBrightnessSliderViewModelFactory;
    public ExecutorImpl.ExecutionToken mCancelTimeoutRunnable;
    public final DelayableExecutor mMainExecutor;
    public final ShadeInteractor mShadeInteractor;

    public BrightnessDialog(BrightnessSliderController.Factory factory, BrightnessController.Factory factory2, DelayableExecutor delayableExecutor, AccessibilityManagerWrapper accessibilityManagerWrapper, ShadeInteractor shadeInteractor, BrightnessSliderViewModel.Factory factory3) {
        this.mMainExecutor = delayableExecutor;
        this.mAccessibilityMgr = accessibilityManagerWrapper;
        this.mShadeInteractor = shadeInteractor;
        this.mBrightnessSliderViewModelFactory = factory3;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setGravity(8388659);
        window.clearFlags(2);
        window.requestFeature(1);
        window.getDecorView();
        window.setLayout(-2, -2);
        getTheme().applyStyle(R.style.Theme_SystemUI_QuickSettings, false);
        ComposeView composeView = new ComposeView(this);
        ComposableProvider composableProvider = new ComposableProvider();
        composableProvider.brightnessSliderViewModelFactory = this.mBrightnessSliderViewModelFactory;
        VarHandle.storeStoreFence();
        composeView.setViewCompositionStrategy();
        ComposeDialogComposableProvider$$ExternalSyntheticLambda0 composeDialogComposableProvider$$ExternalSyntheticLambda0 = new ComposeDialogComposableProvider$$ExternalSyntheticLambda0(0);
        composeDialogComposableProvider$$ExternalSyntheticLambda0.f$0 = composableProvider;
        VarHandle.storeStoreFence();
        composeView.setContent$1(ComposableLambdaKt.composableLambdaInstance(-587432128, true, composeDialogComposableProvider$$ExternalSyntheticLambda0));
        composeView.setId(R.id.brightness_dialog_slider);
        setContentView(composeView);
        ((ViewGroup) composeView.getParent()).setClipChildren(false);
        Configuration configuration = getResources().getConfiguration();
        composeView.setVisibility(0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) composeView.getLayoutParams();
        marginLayoutParams.topMargin = 0;
        marginLayoutParams.bottomMargin = 0;
        marginLayoutParams.leftMargin = 0;
        marginLayoutParams.rightMargin = 0;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.rounded_slider_background_padding);
        composeView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        int windowingMode = configuration.windowConfiguration.getWindowingMode();
        if (windowingMode == 6 || windowingMode == 5) {
            marginLayoutParams.topMargin += 50;
        }
        int i = configuration.orientation;
        WindowMetrics currentWindowMetrics = getWindowManager().getCurrentWindowMetrics();
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
        int iWidth = currentWindowMetrics.getBounds().width() - (insetsIgnoringVisibility.right + insetsIgnoringVisibility.left);
        if (i == 2) {
            if (!getIntent().getBooleanExtra("android.intent.extra.BRIGHTNESS_DIALOG_IS_FULL_WIDTH", false)) {
                iWidth /= 2;
            }
            marginLayoutParams.width = iWidth;
        } else if (i == 1) {
            marginLayoutParams.width = iWidth;
        }
        composeView.setLayoutParams(marginLayoutParams);
        Rect rect = new Rect();
        BrightnessDialog$$ExternalSyntheticLambda2 brightnessDialog$$ExternalSyntheticLambda2 = new BrightnessDialog$$ExternalSyntheticLambda2();
        brightnessDialog$$ExternalSyntheticLambda2.f$0 = rect;
        VarHandle.storeStoreFence();
        composeView.addOnLayoutChangeListener(brightnessDialog$$ExternalSyntheticLambda2);
        ShadeInteractorImpl shadeInteractorImpl = (ShadeInteractorImpl) this.mShadeInteractor;
        if (((Boolean) shadeInteractorImpl.baseShadeInteractor.isQsExpanded().getValue()).booleanValue()) {
            finish();
        }
        StateFlow stateFlowIsQsExpanded = shadeInteractorImpl.baseShadeInteractor.isQsExpanded();
        BrightnessDialog$$ExternalSyntheticLambda1 brightnessDialog$$ExternalSyntheticLambda1 = new BrightnessDialog$$ExternalSyntheticLambda1();
        brightnessDialog$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(composeView, stateFlowIsQsExpanded, brightnessDialog$$ExternalSyntheticLambda1);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 25 || i == 24 || i == 164) {
            ExecutorImpl.ExecutionToken executionToken = this.mCancelTimeoutRunnable;
            if (executionToken != null) {
                executionToken.run();
            }
            finish();
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        if (getIntent().getBooleanExtra("android.intent.extra.FROM_BRIGHTNESS_KEY", false)) {
            ExecutorImpl.ExecutionToken executionToken = this.mCancelTimeoutRunnable;
            if (executionToken != null) {
                executionToken.run();
            }
            int recommendedTimeoutMillis = this.mAccessibilityMgr.mAccessibilityManager.getRecommendedTimeoutMillis(3000, 4);
            BrightnessDialog$$ExternalSyntheticLambda0 brightnessDialog$$ExternalSyntheticLambda0 = new BrightnessDialog$$ExternalSyntheticLambda0();
            brightnessDialog$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mCancelTimeoutRunnable = this.mMainExecutor.executeDelayed(brightnessDialog$$ExternalSyntheticLambda0, recommendedTimeoutMillis);
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        MetricsLogger.visible(this, 220);
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        MetricsLogger.hidden(this, 220);
    }
}
