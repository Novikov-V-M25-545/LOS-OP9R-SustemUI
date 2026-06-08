package com.android.systemui.accessibility;

import android.graphics.Rect;
import java.util.Collections;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WindowMagnificationSettings$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WindowMagnificationSettings f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        WindowMagnificationSettings windowMagnificationSettings = this.f$0;
        switch (i) {
            case 0:
                Rect draggableWindowBounds$1 = windowMagnificationSettings.getDraggableWindowBounds$1();
                if (!windowMagnificationSettings.mDraggableWindowBounds.equals(draggableWindowBounds$1)) {
                    windowMagnificationSettings.mDraggableWindowBounds.set(draggableWindowBounds$1);
                    break;
                }
                break;
            default:
                windowMagnificationSettings.mSettingView.setSystemGestureExclusionRects(Collections.singletonList(new Rect(0, 0, windowMagnificationSettings.mSettingView.getWidth(), windowMagnificationSettings.mSettingView.getHeight())));
                break;
        }
    }
}
