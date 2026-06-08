package com.android.systemui.qs;

import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LeftRightArrowPressedListener implements View.OnKeyListener, View.OnFocusChangeListener {
    public Integer lastKeyCode;
    public PageIndicator$$ExternalSyntheticLambda0 listener;

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            this.lastKeyCode = null;
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        Integer num;
        if (i != 21 && i != 22) {
            return false;
        }
        if (keyEvent.getAction() != 1 || (num = this.lastKeyCode) == null || i != num.intValue()) {
            if (keyEvent.getRepeatCount() == 0) {
                this.lastKeyCode = Integer.valueOf(i);
            }
            return true;
        }
        PageIndicator$$ExternalSyntheticLambda0 pageIndicator$$ExternalSyntheticLambda0 = this.listener;
        if (pageIndicator$$ExternalSyntheticLambda0 != null) {
            pageIndicator$$ExternalSyntheticLambda0.accept(Integer.valueOf(i));
        }
        this.lastKeyCode = null;
        return true;
    }
}
