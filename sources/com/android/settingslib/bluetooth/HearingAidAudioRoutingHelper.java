package com.android.settingslib.bluetooth;

import android.content.Context;
import android.media.AudioDeviceAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.audiopolicy.AudioProductStrategy;
import android.util.Log;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HearingAidAudioRoutingHelper {
    public final AudioManager mAudioManager;

    public HearingAidAudioRoutingHelper(Context context) {
        this.mAudioManager = (AudioManager) context.getSystemService(AudioManager.class);
    }

    public static boolean matchAddress(CachedBluetoothDevice cachedBluetoothDevice, AudioDeviceInfo audioDeviceInfo) {
        String address = audioDeviceInfo.getAddress();
        CachedBluetoothDevice cachedBluetoothDevice2 = cachedBluetoothDevice.mSubDevice;
        Set set = cachedBluetoothDevice.mMemberDevices;
        if (cachedBluetoothDevice.mDevice.getAddress().equals(address)) {
            return true;
        }
        if (cachedBluetoothDevice2 != null && cachedBluetoothDevice2.mDevice.getAddress().equals(address)) {
            return true;
        }
        if (set.isEmpty()) {
            return false;
        }
        Stream stream = set.stream();
        HearingAidAudioRoutingHelper$$ExternalSyntheticLambda0 hearingAidAudioRoutingHelper$$ExternalSyntheticLambda0 = new HearingAidAudioRoutingHelper$$ExternalSyntheticLambda0();
        hearingAidAudioRoutingHelper$$ExternalSyntheticLambda0.f$0 = address;
        VarHandle.storeStoreFence();
        return stream.anyMatch(hearingAidAudioRoutingHelper$$ExternalSyntheticLambda0);
    }

    public List getAudioProductStrategies() {
        return AudioManager.getAudioProductStrategies();
    }

    public final boolean removePreferredDeviceForStrategies(List list) {
        Iterator it = list.iterator();
        boolean zRemovePreferredDeviceForStrategy = true;
        while (it.hasNext()) {
            AudioProductStrategy audioProductStrategy = (AudioProductStrategy) it.next();
            if (this.mAudioManager.getPreferredDeviceForStrategy(audioProductStrategy) != null) {
                zRemovePreferredDeviceForStrategy &= this.mAudioManager.removePreferredDeviceForStrategy(audioProductStrategy);
            }
        }
        return zRemovePreferredDeviceForStrategy;
    }

    public final boolean setPreferredInputDeviceForCalls(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        AudioDeviceAttributes audioDeviceAttributes = null;
        if (cachedBluetoothDevice != null && cachedBluetoothDevice.isHearingDevice()) {
            AudioDeviceInfo[] devices = this.mAudioManager.getDevices(1);
            int length = devices.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                AudioDeviceInfo audioDeviceInfo = devices[i2];
                if (audioDeviceInfo.getType() == 26 && matchAddress(cachedBluetoothDevice, audioDeviceInfo)) {
                    audioDeviceAttributes = new AudioDeviceAttributes(audioDeviceInfo);
                    break;
                }
                i2++;
            }
        }
        if (audioDeviceAttributes == null) {
            Log.w("HearingAidAudioRoutingHelper", "Can not find expected input AudioDeviceAttributes for hearing device: " + cachedBluetoothDevice.mDevice.getAnonymizedAddress());
            return false;
        }
        if (i == 0) {
            return this.mAudioManager.clearPreferredDevicesForCapturePreset(7);
        }
        if (i == 1) {
            this.mAudioManager.clearPreferredDevicesForCapturePreset(7);
            return this.mAudioManager.setPreferredDeviceForCapturePreset(7, audioDeviceAttributes);
        }
        if (i != 2) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Unexpected routingValue: "));
        }
        this.mAudioManager.clearPreferredDevicesForCapturePreset(7);
        return this.mAudioManager.setPreferredDeviceForCapturePreset(7, HearingAidAudioRoutingConstants.BUILTIN_MIC);
    }
}
