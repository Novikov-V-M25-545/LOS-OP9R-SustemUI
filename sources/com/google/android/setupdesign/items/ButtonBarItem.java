package com.google.android.setupdesign.items;

import android.content.Context;
import android.util.AttributeSet;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ButtonBarItem extends AbstractItem {
    public final boolean visible;

    public ButtonBarItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new ArrayList();
        this.visible = true;
    }

    @Override // com.google.android.setupdesign.items.AbstractItem, com.google.android.setupdesign.items.AbstractItemHierarchy
    public final int getCount() {
        return this.visible ? 1 : 0;
    }
}
