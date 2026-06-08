package com.android.systemui.statusbar.gesture;

import android.view.InputEvent;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class GenericGestureDetector$startGestureListening$1$1 implements InputChannelCompat$InputEventListener {
    public /* synthetic */ GenericGestureDetector $tmp0;

    @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
    public final void onInputEvent(InputEvent inputEvent) {
        this.$tmp0.onInputEvent(inputEvent);
    }
}
