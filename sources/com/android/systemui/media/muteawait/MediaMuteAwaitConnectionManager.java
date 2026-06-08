package com.android.systemui.media.muteawait;

import android.media.AudioDeviceAttributes;
import android.media.AudioManager;
import com.android.settingslib.media.DeviceIconUtil;
import com.android.settingslib.media.LocalMediaManager;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaMuteAwaitConnectionManager {
    public AudioManager audioManager;
    public AudioDeviceAttributes currentMutedDevice;
    public DeviceIconUtil deviceIconUtil;
    public LocalMediaManager localMediaManager;
    public MediaMuteAwaitLogger logger;
    public Executor mainExecutor;
    public MediaMuteAwaitConnectionManager$muteAwaitConnectionChangeListener$1 muteAwaitConnectionChangeListener;
}
