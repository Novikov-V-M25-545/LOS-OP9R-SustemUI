package com.android.systemui.screenrecord;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordPermissionContentManager$initRecordOptionsView$6 implements View.OnTouchListener {
    public static final ScreenRecordPermissionContentManager$initRecordOptionsView$6 INSTANCE = new ScreenRecordPermissionContentManager$initRecordOptionsView$6();

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return motionEvent.getAction() == 2;
    }
}
