package com.google.android.setupdesign.items;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractItem extends AbstractItemHierarchy {
    public AbstractItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.setupdesign.items.AbstractItemHierarchy
    public int getCount() {
        return 1;
    }
}
