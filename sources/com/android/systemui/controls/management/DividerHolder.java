package com.android.systemui.controls.management;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DividerHolder extends Holder {
    public View divider;
    public View frame;

    @Override // com.android.systemui.controls.management.Holder
    public final void bindData(ElementWrapper elementWrapper) {
        DividerWrapper dividerWrapper = (DividerWrapper) elementWrapper;
        this.frame.setVisibility(dividerWrapper.showNone ? 0 : 8);
        this.divider.setVisibility(dividerWrapper.showDivider ? 0 : 8);
    }
}
