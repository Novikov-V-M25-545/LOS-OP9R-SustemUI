package com.android.settingslib.bluetooth;

import android.media.AudioDeviceAttributes;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class HearingAidAudioRoutingConstants {
    public static final int[] CALL_ROUTING_ATTRIBUTES = {2};
    public static final int[] MEDIA_ROUTING_ATTRIBUTES = {1, 11, 3};
    public static final int[] RINGTONE_ROUTING_ATTRIBUTES = {6};
    public static final int[] NOTIFICATION_ROUTING_ATTRIBUTES = {5};
    public static final AudioDeviceAttributes BUILTIN_SPEAKER = new AudioDeviceAttributes(2, 2, "");
    public static final AudioDeviceAttributes BUILTIN_MIC = new AudioDeviceAttributes(1, 15, "");
}
