package com.android.systemui.keyguard.data.quickaffordance;

import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.shared.quickaffordance.ActivationState;
import com.android.systemui.statusbar.policy.FlashlightController$FlashlightListener;
import com.android.wm.shell.R;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlashlightQuickAffordanceConfig$lockScreenState$1$flashlightCallback$1 implements FlashlightController$FlashlightListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ FlashlightQuickAffordanceConfig this$0;

    @Override // com.android.systemui.statusbar.policy.FlashlightController$FlashlightListener
    public final void onFlashlightAvailabilityChanged(boolean z) {
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) this.$$this$conflatedCallbackFlow)._channel.mo2676trySendJP2dKIU(!z ? KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE : this.this$0.flashlightController.isEnabled() ? new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.qs_flashlight_icon_on, new ContentDescription.Resource(R.string.quick_settings_flashlight_label)), ActivationState.Active.INSTANCE) : new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.qs_flashlight_icon_off, new ContentDescription.Resource(R.string.quick_settings_flashlight_label)), ActivationState.Inactive.INSTANCE));
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "FlashlightQuickAffordanceConfig", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController$FlashlightListener
    public final void onFlashlightChanged(boolean z) {
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) this.$$this$conflatedCallbackFlow)._channel.mo2676trySendJP2dKIU(z ? new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.qs_flashlight_icon_on, new ContentDescription.Resource(R.string.quick_settings_flashlight_label)), ActivationState.Active.INSTANCE) : new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.qs_flashlight_icon_off, new ContentDescription.Resource(R.string.quick_settings_flashlight_label)), ActivationState.Inactive.INSTANCE));
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "FlashlightQuickAffordanceConfig", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController$FlashlightListener
    public final void onFlashlightError() {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.qs_flashlight_icon_off, new ContentDescription.Resource(R.string.quick_settings_flashlight_label)), ActivationState.Inactive.INSTANCE));
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "FlashlightQuickAffordanceConfig", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }
}
