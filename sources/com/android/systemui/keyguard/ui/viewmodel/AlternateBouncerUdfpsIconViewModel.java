package com.android.systemui.keyguard.ui.viewmodel;

import android.content.Context;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlternateBouncerUdfpsIconViewModel {
    public final ChannelFlowTransformLatest accessibilityDelegateHint;
    public final AlternateBouncerUdfpsIconViewModel$special$$inlined$map$1 alpha;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 bgAlpha;
    public final ChannelFlowTransformLatest bgColor;
    public final Context context;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 fgIconColor;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 fgViewModel;
    public final ChannelFlowTransformLatest iconLocation;
    public final ReadonlyStateFlow isSupported;
    public final StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    public final Flow udfpsSensorBounds;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IconLocation {
        public int bottom;
        public int height;
        public int left;
        public int right;
        public int top;
        public int width;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IconLocation)) {
                return false;
            }
            IconLocation iconLocation = (IconLocation) obj;
            return this.left == iconLocation.left && this.top == iconLocation.top && this.right == iconLocation.right && this.bottom == iconLocation.bottom;
        }

        public final int hashCode() {
            return Integer.hashCode(this.bottom) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.right, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.top, Integer.hashCode(this.left) * 31, 31), 31);
        }

        public final String toString() {
            int i = this.left;
            int i2 = this.top;
            return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "IconLocation(left=", ", top=", ", right="), this.right, ", bottom=", this.bottom, ")");
        }
    }

    public AlternateBouncerUdfpsIconViewModel(Context context, ConfigurationInteractor configurationInteractor, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, DeviceEntryBackgroundViewModel deviceEntryBackgroundViewModel, UdfpsOverlayInteractor udfpsOverlayInteractor, AlternateBouncerViewModel alternateBouncerViewModel, StatusBarKeyguardViewManager statusBarKeyguardViewManager, AccessibilityInteractor accessibilityInteractor) {
        this.context = context;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        ReadonlyStateFlow readonlyStateFlow = deviceEntryUdfpsInteractor.isUdfpsSupported;
        this.isSupported = readonlyStateFlow;
        MutableSharedFlow mutableSharedFlow = alternateBouncerViewModel.transitionToAlternateBouncerProgress;
        AlternateBouncerUdfpsIconViewModel$special$$inlined$map$1 alternateBouncerUdfpsIconViewModel$special$$inlined$map$1 = new AlternateBouncerUdfpsIconViewModel$special$$inlined$map$1(0);
        alternateBouncerUdfpsIconViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = mutableSharedFlow;
        VarHandle.storeStoreFence();
        this.alpha = alternateBouncerUdfpsIconViewModel$special$$inlined$map$1;
        ReadonlyStateFlow readonlyStateFlow2 = udfpsOverlayInteractor.udfpsOverlayParams;
        AlternateBouncerUdfpsIconViewModel$special$$inlined$map$1 alternateBouncerUdfpsIconViewModel$special$$inlined$map$12 = new AlternateBouncerUdfpsIconViewModel$special$$inlined$map$1(2);
        alternateBouncerUdfpsIconViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlow2;
        VarHandle.storeStoreFence();
        this.udfpsSensorBounds = FlowKt.distinctUntilChanged(alternateBouncerUdfpsIconViewModel$special$$inlined$map$12);
        this.iconLocation = FlowKt.transformLatest(readonlyStateFlow, new AlternateBouncerUdfpsIconViewModel$special$$inlined$flatMapLatest$1(this, null));
        this.accessibilityDelegateHint = FlowKt.transformLatest(accessibilityInteractor.isEnabled, new AlternateBouncerUdfpsIconViewModel$special$$inlined$flatMapLatest$2(3, null));
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = ((ConfigurationInteractorImpl) configurationInteractor).onAnyConfigurationChange;
        AlternateBouncerUdfpsIconViewModel$special$$inlined$map$3 alternateBouncerUdfpsIconViewModel$special$$inlined$map$3 = new AlternateBouncerUdfpsIconViewModel$special$$inlined$map$3();
        alternateBouncerUdfpsIconViewModel$special$$inlined$map$3.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
        alternateBouncerUdfpsIconViewModel$special$$inlined$map$3.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(alternateBouncerUdfpsIconViewModel$special$$inlined$map$3, new AlternateBouncerUdfpsIconViewModel$fgIconColor$2(this, null));
        this.fgIconColor = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        this.fgViewModel = FlowKt.flowCombine(flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, udfpsOverlayInteractor.iconPadding, new AlternateBouncerUdfpsIconViewModel$fgViewModel$1(3, null));
        this.bgColor = deviceEntryBackgroundViewModel.color;
        this.bgAlpha = FlowKt.flowOf(Float.valueOf(1.0f));
    }
}
