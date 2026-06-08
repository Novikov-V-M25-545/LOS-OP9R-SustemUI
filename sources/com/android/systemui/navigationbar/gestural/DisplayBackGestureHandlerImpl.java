package com.android.systemui.navigationbar.gestural;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Region;
import android.util.Log;
import android.view.IWindowManager;
import android.view.WindowManager;
import com.android.systemui.shared.system.InputChannelCompat$InputEventReceiver;
import com.android.systemui.shared.system.InputMonitorCompat;
import com.android.systemui.statusbar.phone.ConfigurationControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.concurrency.UiThreadContext;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplayBackGestureHandlerImpl {
    public ConfigurationControllerImpl configurationController;
    public DisplayBackGestureHandlerImpl$configurationListener$1 configurationListener;
    public Context context;
    public int displayId;
    public Point displaySize;
    public BackPanelController edgeBackPlugin;
    public Region excludeRegion;
    public DisplayBackGestureHandlerImpl$gestureExclusionListener$1 gestureExclusionListener;
    public InputChannelCompat$InputEventReceiver inputEventReceiver;
    public InputMonitorCompat inputMonitorCompat;
    public Function1 onInputEvent;
    public UiThreadContext uiThreadContext;
    public WindowManager windowManager;
    public IWindowManager windowManagerService;

    public final WindowManager.LayoutParams createLayoutParams() {
        Resources resources = this.context.getResources();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(resources.getDimensionPixelSize(R.dimen.navigation_edge_panel_width), resources.getDimensionPixelSize(R.dimen.navigation_edge_panel_height), 2024, 280, -3);
        layoutParams.accessibilityTitle = this.context.getString(R.string.nav_bar_edge_panel);
        layoutParams.windowAnimations = 0;
        layoutParams.privateFlags |= 2097168;
        layoutParams.setTitle("DisplayBackGestureHandler " + this.displayId);
        layoutParams.setFitInsetsTypes(0);
        layoutParams.setTrustedOverlay();
        return layoutParams;
    }

    public final void dispose() {
        this.inputEventReceiver.dispose();
        this.inputMonitorCompat.dispose();
        this.edgeBackPlugin.onDestroy();
        this.configurationController.removeCallback((ConfigurationController.ConfigurationListener) this.configurationListener);
        try {
            this.windowManagerService.unregisterSystemGestureExclusionListener(this.gestureExclusionListener, this.displayId);
        } catch (Exception e) {
            Log.e("DisplayBackGestureHandler", "Failed to unregister window manager callbacks", e);
        }
    }
}
