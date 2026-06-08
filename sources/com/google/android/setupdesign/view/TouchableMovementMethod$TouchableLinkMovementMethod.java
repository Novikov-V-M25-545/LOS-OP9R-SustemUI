package com.google.android.setupdesign.view;

import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TouchableMovementMethod$TouchableLinkMovementMethod extends LinkMovementMethod {
    public MotionEvent lastEvent;
    public boolean lastEventResult;

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        this.lastEvent = motionEvent;
        boolean zOnTouchEvent = super.onTouchEvent(textView, spannable, motionEvent);
        if (motionEvent.getAction() == 0) {
            this.lastEventResult = Selection.getSelectionStart(spannable) != -1;
            return zOnTouchEvent;
        }
        this.lastEventResult = zOnTouchEvent;
        return zOnTouchEvent;
    }
}
