package com.google.android.setupdesign.items;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ItemGroup extends AbstractItemHierarchy {
    public final List children;
    public int count;
    public boolean dirty;
    public final SparseIntArray hierarchyStart;

    public ItemGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.children = new ArrayList();
        this.hierarchyStart = new SparseIntArray();
        this.count = 0;
        this.dirty = false;
    }

    public final int getChildPosition(AbstractItemHierarchy abstractItemHierarchy) {
        ArrayList arrayList = (ArrayList) this.children;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            if (arrayList.get(i) == abstractItemHierarchy) {
                break;
            }
            i++;
        }
        updateDataIfNeeded();
        if (i == -1) {
            return -1;
        }
        int size2 = ((ArrayList) this.children).size();
        int i2 = -1;
        while (i2 < 0 && i < size2) {
            i2 = this.hierarchyStart.get(i, -1);
            i++;
        }
        if (i2 >= 0) {
            return i2;
        }
        updateDataIfNeeded();
        return this.count;
    }

    @Override // com.google.android.setupdesign.items.AbstractItemHierarchy
    public final int getCount() {
        updateDataIfNeeded();
        return this.count;
    }

    public void onItemRangeInserted(AbstractItemHierarchy abstractItemHierarchy, int i, int i2) {
        this.dirty = true;
        int childPosition = getChildPosition(abstractItemHierarchy);
        if (childPosition >= 0) {
            notifyItemRangeInserted(childPosition + i, i2);
            return;
        }
        Log.e("ItemGroup", "Unexpected child insert " + abstractItemHierarchy);
    }

    public void onItemRangeRemoved(AbstractItemHierarchy abstractItemHierarchy, int i) {
        this.dirty = true;
        int childPosition = getChildPosition(abstractItemHierarchy);
        if (childPosition >= 0) {
            notifyItemRangeRemoved(childPosition + i);
            return;
        }
        Log.e("ItemGroup", "Unexpected child remove " + abstractItemHierarchy);
    }

    public final void updateDataIfNeeded() {
        if (this.dirty) {
            this.count = 0;
            this.hierarchyStart.clear();
            for (int i = 0; i < ((ArrayList) this.children).size(); i++) {
                AbstractItemHierarchy abstractItemHierarchy = (AbstractItemHierarchy) ((ArrayList) this.children).get(i);
                if (abstractItemHierarchy.getCount() > 0) {
                    this.hierarchyStart.put(i, this.count);
                }
                this.count = abstractItemHierarchy.getCount() + this.count;
            }
            this.dirty = false;
        }
    }
}
