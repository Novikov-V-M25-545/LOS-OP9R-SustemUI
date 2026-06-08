package com.android.systemui.shared.system;

import android.os.Trace;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InputChannelCompat$InputEventReceiver {
    public String mName;
    public AnonymousClass1 mReceiver;

    public final void dispose() {
        dispose();
        StringBuilder sb = new StringBuilder("InputMonitorCompat-");
        String str = this.mName;
        sb.append(str);
        sb.append(" receiver disposed");
        Trace.instant(4L, sb.toString());
        BluetoothUtils$$ExternalSyntheticOutline0.m("Input event receiver for monitor (", str, ") disposed", "InputMonitorCompat");
    }
}
