package com.android.systemui.display.ui.viewmodel;

import android.widget.CompoundButton;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ConnectingDisplayViewModel$showNewDialog$delegate$1 implements CompoundButton.OnCheckedChangeListener {
    public /* synthetic */ Ref$BooleanRef $saveChoice;

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.$saveChoice.element = z;
    }
}
