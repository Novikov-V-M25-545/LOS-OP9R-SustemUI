package com.android.systemui.statusbar.phone;

import android.content.res.Resources;
import android.view.View;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationControllerStore;
import com.android.systemui.statusbar.policy.ConfigurationController;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusOverlayHoverListenerFactory {
    public ConfigurationController configurationController;
    public PerDisplayRepository displaySubcomponentRepository;
    public Resources resources;
    public StatusBarConfigurationControllerStore statusBarConfigurationControllerStore;

    public final StatusOverlayHoverListener createDarkAwareListener(View view, ReadonlyStateFlow readonlyStateFlow) {
        StatusBarConfigurationController statusBarConfigurationController = (StatusBarConfigurationController) this.statusBarConfigurationControllerStore.forDisplay(view.getContext().getDisplayId());
        if (statusBarConfigurationController == null) {
            return null;
        }
        Resources resources = view.getResources();
        StatusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1 statusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1 = new StatusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1(0);
        statusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        statusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1.this$0 = this;
        statusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1.$view$inlined = view;
        VarHandle.storeStoreFence();
        return new StatusOverlayHoverListener(view, statusBarConfigurationController, resources, statusOverlayHoverListenerFactory$createDarkAwareListener$$inlined$map$1);
    }
}
