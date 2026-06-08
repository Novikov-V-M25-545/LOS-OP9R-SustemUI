package com.android.systemui.keyguard.data.quickaffordance;

import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.Favorites;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.wm.shell.R;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$callback$1 implements ControlsListingController.ControlsListingCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ HomeControlsKeyguardQuickAffordanceConfig this$0;

    @Override // com.android.systemui.controls.management.ControlsListingController.ControlsListingCallback
    public final void onServicesUpdated(List list) {
        Object visible;
        HomeControlsKeyguardQuickAffordanceConfig homeControlsKeyguardQuickAffordanceConfig = this.this$0;
        ControlsComponent controlsComponent = homeControlsKeyguardQuickAffordanceConfig.component;
        ControlsComponent controlsComponent2 = homeControlsKeyguardQuickAffordanceConfig.component;
        List allStructures = ((ControlsController) controlsComponent.controlsController.orElse(null)) != null ? Favorites.getAllStructures() : null;
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        boolean z = controlsComponent2.featureEnabled;
        boolean z2 = false;
        boolean z3 = allStructures != null && (allStructures.isEmpty() ^ true);
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((ControlsServiceInfo) it.next()).panelActivity != null) {
                    z2 = true;
                    break;
                }
            }
        }
        boolean zIsEmpty = list.isEmpty();
        controlsComponent2.controlsTileResourceConfiguration.getClass();
        ControlsComponent.Visibility visibility = controlsComponent2.getVisibility();
        if (z && ((z3 || z2) && !zIsEmpty && visibility == ControlsComponent.Visibility.AVAILABLE)) {
            controlsComponent2.controlsTileResourceConfiguration.getClass();
            visible = new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.controls_icon, new ContentDescription.Resource(R.string.quick_controls_title)));
        } else {
            visible = KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
        }
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(visible);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "HomeControlsKeyguardQuickAffordanceConfig", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }
}
