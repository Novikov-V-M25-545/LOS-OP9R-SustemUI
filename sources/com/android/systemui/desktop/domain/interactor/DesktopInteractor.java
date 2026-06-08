package com.android.systemui.desktop.domain.interactor;

import android.content.res.Resources;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerExtKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DesktopInteractor {
    public final ReadonlyStateFlow isDesktopForFalsingPurposes;
    public final Resources resources;
    public final ReadonlyStateFlow useDesktopStatusBar;

    public DesktopInteractor(Resources resources, CoroutineScope coroutineScope, ConfigurationController configurationController) {
        this.resources = resources;
        Flow onConfigChanged = ConfigurationControllerExtKt.getOnConfigChanged(configurationController);
        DesktopInteractor$special$$inlined$map$1 desktopInteractor$special$$inlined$map$1 = new DesktopInteractor$special$$inlined$map$1(0);
        desktopInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = onConfigChanged;
        desktopInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isDesktopForFalsingPurposes = FlowKt.stateIn(FlowKt.onStart(desktopInteractor$special$$inlined$map$1, new DesktopInteractor$isDesktopForFalsingPurposes$2(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(resources.getBoolean(R.bool.config_isDesktopForFalsingPurposes)));
        Flow onConfigChanged2 = ConfigurationControllerExtKt.getOnConfigChanged(configurationController);
        DesktopInteractor$special$$inlined$map$1 desktopInteractor$special$$inlined$map$12 = new DesktopInteractor$special$$inlined$map$1(1);
        desktopInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = onConfigChanged2;
        desktopInteractor$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.useDesktopStatusBar = FlowKt.stateIn(FlowKt.onStart(desktopInteractor$special$$inlined$map$12, new DesktopInteractor$useDesktopStatusBar$2(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(resources.getBoolean(R.bool.config_useDesktopStatusBar)));
        resources.getBoolean(R.bool.config_notificationShadeOnTopEnd);
    }
}
