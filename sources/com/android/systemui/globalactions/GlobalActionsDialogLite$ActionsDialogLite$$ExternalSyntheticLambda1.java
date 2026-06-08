package com.android.systemui.globalactions;

import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.globalactions.GlobalActionsDialogLite;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda1 implements View.OnTouchListener {
    public /* synthetic */ GlobalActionsDialogLite.ActionsDialogLite f$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.f$0.mGestureDetector.onTouchEvent(motionEvent);
        return view.onTouchEvent(motionEvent);
    }
}
