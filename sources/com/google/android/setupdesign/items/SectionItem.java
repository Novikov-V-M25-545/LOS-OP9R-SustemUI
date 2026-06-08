package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.setupdesign.R$styleable;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class SectionItem extends ItemGroup {
    public final SectionHeaderItem header;

    /* JADX WARN: Type inference failed for: r5v3, types: [boolean] */
    public SectionItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudSectionItem);
        CharSequence text = typedArrayObtainStyledAttributes.getText(0);
        typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        SectionHeaderItem sectionHeaderItem = new SectionHeaderItem();
        ArrayList arrayList = new ArrayList();
        sectionHeaderItem.observers = arrayList;
        sectionHeaderItem.visible = true;
        this.header = sectionHeaderItem;
        sectionHeaderItem.title = text;
        sectionHeaderItem.notifyItemRangeChanged(0);
        sectionHeaderItem.setVisible(false);
        this.dirty = true;
        this.children.add(sectionHeaderItem);
        arrayList.add(this);
        ?? r5 = sectionHeaderItem.visible;
        if (r5 > 0) {
            notifyItemRangeInserted(getChildPosition(sectionHeaderItem), r5 == true ? 1 : 0);
        }
        refreshHeader();
    }

    @Override // com.google.android.setupdesign.items.ItemGroup
    public final void onItemRangeInserted(AbstractItemHierarchy abstractItemHierarchy, int i, int i2) {
        super.onItemRangeInserted(abstractItemHierarchy, i, i2);
        refreshHeader();
    }

    @Override // com.google.android.setupdesign.items.ItemGroup
    public final void onItemRangeRemoved(AbstractItemHierarchy abstractItemHierarchy, int i) {
        super.onItemRangeRemoved(abstractItemHierarchy, i);
        refreshHeader();
    }

    public final void refreshHeader() {
        SectionHeaderItem sectionHeaderItem = this.header;
        if (sectionHeaderItem.visible) {
            updateDataIfNeeded();
            if (this.count == 1) {
                sectionHeaderItem.setVisible(false);
                return;
            }
            return;
        }
        updateDataIfNeeded();
        if (this.count <= 0 || sectionHeaderItem.title == null) {
            return;
        }
        sectionHeaderItem.setVisible(true);
    }
}
