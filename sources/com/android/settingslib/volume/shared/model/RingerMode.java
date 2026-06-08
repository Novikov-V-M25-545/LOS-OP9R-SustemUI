package com.android.settingslib.volume.shared.model;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RingerMode {
    public static final Set supportedRingerModes = ArraysKt.toSet(new Integer[]{0, 1, 2, 2});
    public int value;

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ RingerMode m921boximpl(int i) {
        RingerMode ringerMode = new RingerMode();
        ringerMode.value = i;
        VarHandle.storeStoreFence();
        return ringerMode;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static void m922constructorimpl(int i) {
        if (!supportedRingerModes.contains(Integer.valueOf(i))) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Unsupported stream=").toString());
        }
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m923toStringimpl(int i) {
        return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "RingerMode(value=", ")");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof RingerMode) && this.value == ((RingerMode) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return m923toStringimpl(this.value);
    }
}
