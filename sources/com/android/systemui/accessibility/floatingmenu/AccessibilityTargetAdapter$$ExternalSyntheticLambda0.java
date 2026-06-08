package com.android.systemui.accessibility.floatingmenu;

import android.view.View;
import com.android.internal.accessibility.dialog.AccessibilityTarget;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AccessibilityTargetAdapter$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ AccessibilityTarget f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f$0.onSelected();
    }
}
