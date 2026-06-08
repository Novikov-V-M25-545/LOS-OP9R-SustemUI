package com.android.systemui.statusbar.gesture;

import android.view.InputEvent;
import android.view.MotionEvent;
import com.android.systemui.settings.DisplayTracker;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GesturePointerEventDetector extends GenericGestureDetector {
    /* JADX WARN: Illegal instructions before constructor call */
    public GesturePointerEventDetector(DisplayTracker displayTracker) {
        String simpleName = Reflection.getOrCreateKotlinClass(GesturePointerEventDetector.class).getSimpleName();
        simpleName.getClass();
        displayTracker.getClass();
        super(simpleName);
    }

    @Override // com.android.systemui.statusbar.gesture.GenericGestureDetector
    public final void onInputEvent(InputEvent inputEvent) {
        if (inputEvent instanceof MotionEvent) {
            onGestureDetected$frameworks__base__packages__SystemUI__android_common__SystemUI_core((MotionEvent) inputEvent);
        }
    }
}
