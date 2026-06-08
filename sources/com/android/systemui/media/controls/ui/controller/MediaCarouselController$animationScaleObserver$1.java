package com.android.systemui.media.controls.ui.controller;

import android.database.ContentObserver;
import com.android.systemui.media.controls.ui.binder.SeekBarObserver;
import com.android.systemui.util.settings.GlobalSettingsImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCarouselController$animationScaleObserver$1 extends ContentObserver {
    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        MediaPlayerData.INSTANCE.getClass();
        for (MediaControlPanel mediaControlPanel : MediaPlayerData.mediaPlayers.values()) {
            SeekBarObserver seekBarObserver = mediaControlPanel.mSeekBarObserver;
            if (seekBarObserver != null) {
                String string = ((GlobalSettingsImpl) mediaControlPanel.mGlobalSettings).getString("animator_duration_scale");
                float f = 1.0f;
                if (string != null) {
                    try {
                        f = Float.parseFloat(string);
                    } catch (NumberFormatException unused) {
                    }
                }
                seekBarObserver.animationEnabled = f > 0.0f;
            }
        }
    }
}
