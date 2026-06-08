package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.google.android.setupdesign.R$styleable;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractItemHierarchy {
    public ArrayList observers = new ArrayList();

    public AbstractItemHierarchy(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudAbstractItem);
        typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    public abstract int getCount();

    public final void notifyItemRangeChanged(int i) {
        if (i < 0) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "notifyItemRangeChanged: Invalid position=", "AbstractItemHierarchy");
            return;
        }
        ArrayList arrayList = this.observers;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ItemGroup itemGroup = (ItemGroup) obj;
            int childPosition = itemGroup.getChildPosition(this);
            if (childPosition >= 0) {
                itemGroup.notifyItemRangeChanged(childPosition + i);
            } else {
                Log.e("ItemGroup", "Unexpected child change " + this);
            }
        }
    }

    public final void notifyItemRangeInserted(int i, int i2) {
        if (i < 0) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "notifyItemRangeInserted: Invalid position=", "AbstractItemHierarchy");
            return;
        }
        if (i2 < 0) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i2, "notifyItemRangeInserted: Invalid itemCount=", "AbstractItemHierarchy");
            return;
        }
        ArrayList arrayList = this.observers;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((ItemGroup) obj).onItemRangeInserted(this, i, i2);
        }
    }

    public final void notifyItemRangeRemoved(int i) {
        if (i < 0) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "notifyItemRangeInserted: Invalid position=", "AbstractItemHierarchy");
            return;
        }
        ArrayList arrayList = this.observers;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((ItemGroup) obj).onItemRangeRemoved(this, i);
        }
    }
}
