package com.android.wm.shell.dagger;

import android.content.Context;
import android.view.WindowManager;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import com.android.wm.shell.shared.bubbles.DeviceConfig;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideBubblePositionerFactory implements Provider {
    public static BubblePositioner provideBubblePositioner(Context context, WindowManager windowManager) {
        DeviceConfig deviceConfigCreate = DeviceConfig.Companion.create(context, windowManager);
        BubblePositioner bubblePositioner = new BubblePositioner();
        bubblePositioner.mBubbleBarLocation = BubbleBarLocation.DEFAULT;
        bubblePositioner.mContext = context;
        bubblePositioner.mDeviceConfig = deviceConfigCreate;
        bubblePositioner.update(deviceConfigCreate);
        return bubblePositioner;
    }
}
