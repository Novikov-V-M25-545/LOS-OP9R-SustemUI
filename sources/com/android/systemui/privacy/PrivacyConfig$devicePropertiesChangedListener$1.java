package com.android.systemui.privacy;

import android.provider.DeviceConfig;
import com.android.systemui.privacy.PrivacyConfig;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyConfig$devicePropertiesChangedListener$1 implements DeviceConfig.OnPropertiesChangedListener {
    public /* synthetic */ PrivacyConfig this$0;

    public final void onPropertiesChanged(DeviceConfig.Properties properties) {
        if ("privacy".equals(properties.getNamespace())) {
            if (properties.getKeyset().contains("camera_mic_icons_enabled")) {
                this.this$0.micCameraAvailable = properties.getBoolean("camera_mic_icons_enabled", true);
                PrivacyConfig privacyConfig = this.this$0;
                Iterator it = privacyConfig.callbacks.iterator();
                while (it.hasNext()) {
                    PrivacyConfig.Callback callback = (PrivacyConfig.Callback) ((WeakReference) it.next()).get();
                    if (callback != null) {
                        callback.onFlagMicCameraChanged(privacyConfig.micCameraAvailable);
                    }
                }
            }
            if (properties.getKeyset().contains("media_projection_indicators_enabled")) {
                this.this$0.mediaProjectionAvailable = properties.getBoolean("media_projection_indicators_enabled", true);
                Iterator it2 = this.this$0.callbacks.iterator();
                while (it2.hasNext()) {
                    PrivacyConfig.Callback callback2 = (PrivacyConfig.Callback) ((WeakReference) it2.next()).get();
                    if (callback2 != null) {
                        callback2.onFlagMediaProjectionChanged();
                    }
                }
            }
        }
    }
}
