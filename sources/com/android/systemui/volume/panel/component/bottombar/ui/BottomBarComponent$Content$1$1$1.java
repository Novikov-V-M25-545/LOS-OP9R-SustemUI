package com.android.systemui.volume.panel.component.bottombar.ui;

import android.content.Intent;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.volume.panel.component.bottombar.ui.viewmodel.BottomBarViewModel;
import com.android.systemui.volume.panel.component.bottombar.ui.viewmodel.BottomBarViewModel$onSettingsClicked$1;
import com.android.systemui.volume.panel.ui.VolumePanelUiEvent;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class BottomBarComponent$Content$1$1$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BottomBarViewModel bottomBarViewModel = (BottomBarViewModel) this.receiver;
        bottomBarViewModel.uiEventLogger.log(VolumePanelUiEvent.VOLUME_PANEL_SOUND_SETTINGS_CLICKED);
        ActivityStarter activityStarter = bottomBarViewModel.activityStarter;
        Intent intent = new Intent("android.settings.SOUND_SETTINGS");
        BottomBarViewModel$onSettingsClicked$1 bottomBarViewModel$onSettingsClicked$1 = new BottomBarViewModel$onSettingsClicked$1();
        bottomBarViewModel$onSettingsClicked$1.this$0 = bottomBarViewModel;
        VarHandle.storeStoreFence();
        activityStarter.startActivityDismissingKeyguard(intent, false, true, false, bottomBarViewModel$onSettingsClicked$1, LineageHardwareManager.FEATURE_COLOR_BALANCE, null, null);
        return Unit.INSTANCE;
    }
}
