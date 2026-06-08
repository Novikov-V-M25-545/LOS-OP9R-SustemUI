package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.android.wm.shell.R;
import com.google.android.setupdesign.R$styleable;
import com.google.android.setupdesign.span.LinkSpan$OnLinkClickListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class Item extends AbstractItem implements LinkSpan$OnLinkClickListener {
    public CharSequence title;
    public boolean visible;

    public Item(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.visible = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudItem);
        typedArrayObtainStyledAttributes.getBoolean(1, true);
        typedArrayObtainStyledAttributes.getDrawable(0);
        this.title = typedArrayObtainStyledAttributes.getText(4);
        typedArrayObtainStyledAttributes.getText(5);
        typedArrayObtainStyledAttributes.getText(6);
        typedArrayObtainStyledAttributes.getResourceId(2, getDefaultLayoutResource());
        this.visible = typedArrayObtainStyledAttributes.getBoolean(3, true);
        typedArrayObtainStyledAttributes.getColor(8, 0);
        typedArrayObtainStyledAttributes.getInt(7, 16);
        typedArrayObtainStyledAttributes.getBoolean(9, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.google.android.setupdesign.items.AbstractItem, com.google.android.setupdesign.items.AbstractItemHierarchy
    public final int getCount() {
        return this.visible ? 1 : 0;
    }

    public int getDefaultLayoutResource() {
        return R.layout.sud_items_default;
    }

    public final void setVisible(boolean z) {
        if (this.visible == z) {
            return;
        }
        this.visible = z;
        if (z) {
            notifyItemRangeInserted(0, 1);
        } else {
            notifyItemRangeRemoved(0);
        }
    }
}
