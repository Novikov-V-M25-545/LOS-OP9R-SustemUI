package com.android.systemui.navigationbar.gestural;

import android.app.WindowConfiguration;
import android.content.res.Configuration;
import android.graphics.Rect;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplayBackGestureHandlerImpl$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ DisplayBackGestureHandlerImpl this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        WindowConfiguration windowConfiguration;
        Rect maxBounds;
        if (configuration == null || (windowConfiguration = configuration.windowConfiguration) == null || (maxBounds = windowConfiguration.getMaxBounds()) == null) {
            return;
        }
        DisplayBackGestureHandlerImpl displayBackGestureHandlerImpl = this.this$0;
        displayBackGestureHandlerImpl.displaySize.set(maxBounds.width(), maxBounds.height());
        displayBackGestureHandlerImpl.edgeBackPlugin.setDisplaySize(displayBackGestureHandlerImpl.displaySize);
    }
}
