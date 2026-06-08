package com.android.systemui.keyguard.ui.binder;

import android.util.Size;
import android.view.View;
import com.android.keyguard.logging.KeyguardQuickAffordancesLogger;
import com.android.systemui.animation.Expandable$Companion$fromView$1;
import com.android.systemui.animation.view.LaunchableImageView;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordanceViewBinder {
    public final FalsingManager falsingManager;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass90 hapticsViewModelFactory;
    public final KeyguardQuickAffordancesLogger logger;
    public final VibratorHelper vibratorHelper;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ConfigurationBasedDimensions {
        public Size buttonSizePx;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ConfigurationBasedDimensions) && Intrinsics.areEqual(this.buttonSizePx, ((ConfigurationBasedDimensions) obj).buttonSizePx);
        }

        public final int hashCode() {
            return this.buttonSizePx.hashCode();
        }

        public final String toString() {
            return "ConfigurationBasedDimensions(buttonSizePx=" + this.buttonSizePx + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OnClickListener implements View.OnClickListener {
        public FalsingManager falsingManager;
        public KeyguardQuickAffordanceViewModel viewModel;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel;
            String str;
            if (this.falsingManager.isFalseTap(1) || (str = (keyguardQuickAffordanceViewModel = this.viewModel).configKey) == null) {
                return;
            }
            Function1 function1 = keyguardQuickAffordanceViewModel.onClicked;
            Expandable$Companion$fromView$1 expandable$Companion$fromView$1 = new Expandable$Companion$fromView$1();
            expandable$Companion$fromView$1.$view = view;
            VarHandle.storeStoreFence();
            function1.invoke(new KeyguardQuickAffordanceViewModel.OnClickedParameters(str, expandable$Companion$fromView$1, keyguardQuickAffordanceViewModel.slotId));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OnLongClickListener implements View.OnLongClickListener {
        public FalsingManager falsingManager;
        public KeyguardQuickAffordanceHapticViewModel hapticsViewModel;
        public KeyguardQuickAffordanceOnTouchListener onTouchListener;
        public KeyguardQuickAffordanceViewModel viewModel;

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            FalsingManager falsingManager = this.falsingManager;
            if (falsingManager != null && falsingManager.isFalseLongTap(2)) {
                return true;
            }
            KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel = this.viewModel;
            String str = keyguardQuickAffordanceViewModel.configKey;
            if (str != null) {
                this.hapticsViewModel.longPressed = true;
                Function1 function1 = keyguardQuickAffordanceViewModel.onClicked;
                Expandable$Companion$fromView$1 expandable$Companion$fromView$1 = new Expandable$Companion$fromView$1();
                expandable$Companion$fromView$1.$view = view;
                VarHandle.storeStoreFence();
                function1.invoke(new KeyguardQuickAffordanceViewModel.OnClickedParameters(str, expandable$Companion$fromView$1, keyguardQuickAffordanceViewModel.slotId));
            }
            this.onTouchListener.cancel();
            return true;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClickUseDefaultHapticFeedback(View view) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public /* synthetic */ RepeatWhenAttachedKt$repeatWhenAttached$1 $disposableHandle;
        public /* synthetic */ LaunchableImageView $view;

        public final void destroy() {
            this.$view.setOnApplyWindowInsetsListener(null);
            this.$disposableHandle.dispose();
        }
    }

    public KeyguardQuickAffordanceViewBinder(FalsingManager falsingManager, VibratorHelper vibratorHelper, KeyguardQuickAffordancesLogger keyguardQuickAffordancesLogger, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass90 anonymousClass90) {
        this.falsingManager = falsingManager;
        this.vibratorHelper = vibratorHelper;
        this.logger = keyguardQuickAffordancesLogger;
        this.hapticsViewModelFactory = anonymousClass90;
    }

    public final AnonymousClass1 bind(LaunchableImageView launchableImageView, Flow flow, Flow flow2, Function1 function1) {
        Size size = new Size(launchableImageView.getResources().getDimensionPixelSize(R.dimen.keyguard_affordance_fixed_width), launchableImageView.getResources().getDimensionPixelSize(R.dimen.keyguard_affordance_fixed_height));
        ConfigurationBasedDimensions configurationBasedDimensions = new ConfigurationBasedDimensions();
        configurationBasedDimensions.buttonSizePx = size;
        VarHandle.storeStoreFence();
        RepeatWhenAttachedKt$repeatWhenAttached$1 repeatWhenAttachedKt$repeatWhenAttached$1RepeatWhenAttached$default = RepeatWhenAttachedKt.repeatWhenAttached$default(launchableImageView, null, new KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1(flow, this, launchableImageView, this.hapticsViewModelFactory.create(), function1, flow2, StateFlowKt.MutableStateFlow(configurationBasedDimensions), null), 3);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$view = launchableImageView;
        anonymousClass1.$disposableHandle = repeatWhenAttachedKt$repeatWhenAttached$1RepeatWhenAttached$default;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
