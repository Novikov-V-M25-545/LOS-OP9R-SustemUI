package com.android.systemui.navigationbar.gestural;

import android.view.InputEvent;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplayBackGestureHandlerImpl$inputEventReceiver$1 implements InputChannelCompat$InputEventListener {
    public /* synthetic */ DisplayBackGestureHandlerImpl this$0;

    @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
    public final void onInputEvent(InputEvent inputEvent) {
        Function1 function1 = this.this$0.onInputEvent;
        inputEvent.getClass();
        function1.invoke(inputEvent);
    }
}
