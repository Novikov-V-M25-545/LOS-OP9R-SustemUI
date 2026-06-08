package com.android.systemui.bouncer.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.android.keyguard.BouncerKeyguardMessageArea;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerMessageView extends LinearLayout {
    public KeyguardMessageAreaController primaryMessage;
    public BouncerKeyguardMessageArea primaryMessageView;
    public KeyguardMessageAreaController secondaryMessage;
    public BouncerKeyguardMessageArea secondaryMessageView;

    public BouncerMessageView(Context context) {
        super(context);
        LinearLayout.inflate(getContext(), R.layout.bouncer_message_view, this);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.primaryMessageView = (BouncerKeyguardMessageArea) findViewById(R.id.bouncer_primary_message_area);
        this.secondaryMessageView = (BouncerKeyguardMessageArea) findViewById(R.id.bouncer_secondary_message_area);
        BouncerKeyguardMessageArea bouncerKeyguardMessageArea = this.primaryMessageView;
        if (bouncerKeyguardMessageArea != null) {
            bouncerKeyguardMessageArea.setTypeface(Typeface.create("variable-title-large-emphasized", 0));
        }
        BouncerKeyguardMessageArea bouncerKeyguardMessageArea2 = this.secondaryMessageView;
        if (bouncerKeyguardMessageArea2 != null) {
            bouncerKeyguardMessageArea2.setTypeface(Typeface.create("variable-title-medium-emphasized", 0));
        }
    }

    public BouncerMessageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LinearLayout.inflate(getContext(), R.layout.bouncer_message_view, this);
    }
}
