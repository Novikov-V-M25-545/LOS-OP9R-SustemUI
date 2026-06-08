package com.android.settingslib.bluetooth.hearingdevices;

import android.bluetooth.AudioInputControl;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientVolumeController$$ExternalSyntheticLambda4 implements Predicate {
    public /* synthetic */ AmbientVolumeController f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        AudioInputControl audioInputControl = (AudioInputControl) obj;
        this.f$0.getClass();
        return (audioInputControl.getAudioInputType() == 7) && (audioInputControl.getGainMode() == 2 || audioInputControl.getGainMode() == 0) && (audioInputControl.getAudioInputStatus() == 1);
    }
}
