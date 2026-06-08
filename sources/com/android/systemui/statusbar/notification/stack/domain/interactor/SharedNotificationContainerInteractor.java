package com.android.systemui.statusbar.notification.stack.domain.interactor;

import android.content.Context;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SharedNotificationContainerInteractor {
    public final StateFlowImpl _topPosition;
    public final Flow configurationBasedDimensions;
    public final Context context;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 notificationStackChanged;
    public final StateFlowImpl notificationStackChangedDebounced;
    public final StateFlowImpl notificationStackChangedInstant;
    public final Lazy splitShadeStateController;
    public final ReadonlyStateFlow topPosition;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 useExtraShelfSpace;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ConfigurationBasedDimensions {
        public int keyguardSplitShadeTopMargin;
        public int marginBottom;
        public int marginHorizontal;
        public int marginTop;
        public int marginTopLargeScreen;
        public boolean useLargeScreenHeader;
        public boolean useSplitShade;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConfigurationBasedDimensions)) {
                return false;
            }
            ConfigurationBasedDimensions configurationBasedDimensions = (ConfigurationBasedDimensions) obj;
            return this.useSplitShade == configurationBasedDimensions.useSplitShade && this.useLargeScreenHeader == configurationBasedDimensions.useLargeScreenHeader && this.marginHorizontal == configurationBasedDimensions.marginHorizontal && this.marginBottom == configurationBasedDimensions.marginBottom && this.marginTop == configurationBasedDimensions.marginTop && this.marginTopLargeScreen == configurationBasedDimensions.marginTopLargeScreen && this.keyguardSplitShadeTopMargin == configurationBasedDimensions.keyguardSplitShadeTopMargin;
        }

        public final int hashCode() {
            return Integer.hashCode(this.keyguardSplitShadeTopMargin) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.marginTopLargeScreen, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.marginTop, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.marginBottom, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.marginHorizontal, TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.useSplitShade) * 31, 31, this.useLargeScreenHeader), 31), 31), 31), 31);
        }

        public final String toString() {
            boolean z = this.useSplitShade;
            boolean z2 = this.useLargeScreenHeader;
            int i = this.marginHorizontal;
            int i2 = this.marginBottom;
            int i3 = this.marginTop;
            int i4 = this.marginTopLargeScreen;
            int i5 = this.keyguardSplitShadeTopMargin;
            StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("ConfigurationBasedDimensions(useSplitShade=", ", useLargeScreenHeader=", ", marginHorizontal=", z, z2);
            ViewPager$$ExternalSyntheticOutline0.m(sbM, i, ", marginBottom=", i2, ", marginTop=");
            ViewPager$$ExternalSyntheticOutline0.m(sbM, i3, ", marginTopLargeScreen=", i4, ", keyguardSplitShadeTopMargin=");
            return FixedIntInsets$$ExternalSyntheticOutline0.m(sbM, i5, ")");
        }
    }

    public SharedNotificationContainerInteractor(Context context, Lazy lazy, ConfigurationInteractor configurationInteractor, KeyguardInteractor keyguardInteractor, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, Lazy lazy2) {
        this.context = context;
        this.splitShadeStateController = lazy;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Float.valueOf(0.0f));
        this._topPosition = stateFlowImplMutableStateFlow;
        this.topPosition = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(0L);
        this.notificationStackChangedDebounced = stateFlowImplMutableStateFlow2;
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(0L);
        this.notificationStackChangedInstant = stateFlowImplMutableStateFlow3;
        this.notificationStackChanged = FlowKt.flowCombine(FlowKt.debounce(stateFlowImplMutableStateFlow2, 20L), stateFlowImplMutableStateFlow3, new SharedNotificationContainerInteractor$notificationStackChanged$1(3, null));
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = ((ConfigurationInteractorImpl) configurationInteractor).onAnyConfigurationChange;
        SharedNotificationContainerInteractor$special$$inlined$map$1 sharedNotificationContainerInteractor$special$$inlined$map$1 = new SharedNotificationContainerInteractor$special$$inlined$map$1();
        sharedNotificationContainerInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
        sharedNotificationContainerInteractor$special$$inlined$map$1.this$0 = this;
        sharedNotificationContainerInteractor$special$$inlined$map$1.$largeScreenHeaderHelperLazy$inlined = lazy2;
        VarHandle.storeStoreFence();
        this.configurationBasedDimensions = FlowKt.distinctUntilChanged(sharedNotificationContainerInteractor$special$$inlined$map$1);
        this.useExtraShelfSpace = FlowKt.flowCombine(keyguardInteractor.ambientIndicationVisible, deviceEntryUdfpsInteractor.isUdfpsSupported, new SharedNotificationContainerInteractor$useExtraShelfSpace$1(3, null));
    }
}
