package com.android.settingslib.volume.shared.model;

import android.media.AudioSystem;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioStream {
    public static final Set supportedStreamTypes = ArraysKt.toSet(new Integer[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11});
    public int value;

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ AudioStream m919boximpl(int i) {
        AudioStream audioStream = new AudioStream();
        audioStream.value = i;
        VarHandle.storeStoreFence();
        return audioStream;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static void m920constructorimpl(int i) {
        if (!supportedStreamTypes.contains(Integer.valueOf(i))) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Unsupported stream=").toString());
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof AudioStream) && this.value == ((AudioStream) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return AudioSystem.streamToString(this.value);
    }
}
