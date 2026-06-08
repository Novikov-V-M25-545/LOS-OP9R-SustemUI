package com.android.systemui.keyboard.backlight.ui.viewmodel;

import com.android.systemui.keyboard.backlight.domain.interactor.KeyboardBacklightInteractor;
import com.android.systemui.statusbar.policy.AccessibilityManagerWrapper;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BacklightDialogViewModel {
    public final ChannelFlowTransformLatest dialogContent;

    public BacklightDialogViewModel(KeyboardBacklightInteractor keyboardBacklightInteractor, AccessibilityManagerWrapper accessibilityManagerWrapper) {
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(keyboardBacklightInteractor.backlight);
        BacklightDialogViewModel$special$$inlined$map$1 backlightDialogViewModel$special$$inlined$map$1 = new BacklightDialogViewModel$special$$inlined$map$1();
        backlightDialogViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull;
        VarHandle.storeStoreFence();
        this.dialogContent = FlowKt.transformLatest(backlightDialogViewModel$special$$inlined$map$1, new BacklightDialogViewModel$timeout$$inlined$flatMapLatest$1(null, accessibilityManagerWrapper.mAccessibilityManager.getRecommendedTimeoutMillis(3000, 1), null));
    }
}
