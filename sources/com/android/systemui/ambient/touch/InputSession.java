package com.android.systemui.ambient.touch;

import android.view.GestureDetector;
import com.android.systemui.shared.system.InputChannelCompat$InputEventReceiver;
import com.android.systemui.shared.system.InputMonitorCompat;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InputSession {
    public GestureDetector mGestureDetector;
    public InputChannelCompat$InputEventReceiver mInputEventReceiver;
    public InputMonitorCompat mInputMonitor;
    public boolean mPilfering;
}
