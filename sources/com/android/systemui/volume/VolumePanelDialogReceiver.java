package com.android.systemui.volume;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.volume.domain.interactor.VolumePanelNavigationInteractor;
import com.android.systemui.volume.domain.model.VolumePanelRoute;
import com.android.systemui.volume.ui.navigation.VolumeNavigator;
import com.android.systemui.volume.ui.navigation.VolumeNavigator$showNewVolumePanel$1;
import com.android.systemui.volume.ui.navigation.VolumeNavigator$showNewVolumePanel$2;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumePanelDialogReceiver extends BroadcastReceiver {
    public final VolumeNavigator volumeNavigator;
    public final VolumePanelNavigationInteractor volumePanelNavigationInteractor;

    public VolumePanelDialogReceiver(VolumeNavigator volumeNavigator, VolumePanelNavigationInteractor volumePanelNavigationInteractor) {
        this.volumeNavigator = volumeNavigator;
        this.volumePanelNavigationInteractor = volumePanelNavigationInteractor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (TextUtils.equals("com.android.systemui.action.LAUNCH_VOLUME_PANEL_DIALOG", intent.getAction()) || TextUtils.equals("android.settings.panel.action.VOLUME", intent.getAction())) {
            VolumeNavigator volumeNavigator = this.volumeNavigator;
            this.volumePanelNavigationInteractor.getClass();
            VolumePanelRoute volumePanelRoute = VolumePanelRoute.COMPOSE_VOLUME_PANEL;
            volumeNavigator.getClass();
            ActivityStarter activityStarter = volumeNavigator.activityStarter;
            VolumeNavigator$showNewVolumePanel$1 volumeNavigator$showNewVolumePanel$1 = new VolumeNavigator$showNewVolumePanel$1();
            volumeNavigator$showNewVolumePanel$1.this$0 = volumeNavigator;
            VarHandle.storeStoreFence();
            activityStarter.dismissKeyguardThenExecute(volumeNavigator$showNewVolumePanel$1, VolumeNavigator$showNewVolumePanel$2.INSTANCE, true);
        }
    }
}
