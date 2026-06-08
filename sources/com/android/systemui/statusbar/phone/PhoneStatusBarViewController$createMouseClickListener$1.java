package com.android.systemui.statusbar.phone;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PhoneStatusBarViewController$createMouseClickListener$1 implements View.OnTouchListener {
    public /* synthetic */ Function0 $onClick;
    public /* synthetic */ PhoneStatusBarViewController this$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getSource() != 8194) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            PhoneStatusBarViewController.access$dispatchEventToShadeDisplayPolicy(this.this$0, motionEvent);
            view.performClick();
            this.$onClick.invoke();
        }
        return true;
    }
}
