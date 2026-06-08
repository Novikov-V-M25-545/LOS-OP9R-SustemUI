package com.android.systemui.statusbar.pipeline.shared.ui.view;

import com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2 implements ModernStatusBarViewBinding {
    public /* synthetic */ StateFlowImpl $decorTint;
    public /* synthetic */ StateFlowImpl $iconTint;
    public /* synthetic */ Ref$BooleanRef $isCollecting;
    public /* synthetic */ StackedMobileIconBinder$$ExternalSyntheticLambda0 $shouldBeVisible;
    public /* synthetic */ StateFlowImpl $visibilityState;

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
    public final boolean getShouldIconBeVisible() {
        return ((Boolean) this.$shouldBeVisible.invoke()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
    public final boolean isCollecting() {
        return this.$isCollecting.element;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
    public final void onDecorTintChanged(int i) {
        this.$decorTint.updateState(null, Integer.valueOf(i));
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
    public final void onIconTintChanged(int i, int i2) {
        this.$iconTint.updateState(null, Integer.valueOf(i));
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
    public final void onVisibilityStateChanged(int i) {
        this.$visibilityState.updateState(null, Integer.valueOf(i));
    }
}
