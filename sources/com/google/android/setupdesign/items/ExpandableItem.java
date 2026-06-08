package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.wm.shell.R;
import com.google.android.setupdesign.R$styleable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ExpandableItem extends Item implements View.OnClickListener {
    public final boolean canExpanded;
    public boolean isExpanded;

    public ExpandableItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isExpanded = false;
        this.canExpanded = true;
        new AccessibilityDelegateCompat() { // from class: com.google.android.setupdesign.items.ExpandableItem.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.mInfo);
                accessibilityNodeInfoCompat.addAction(ExpandableItem.this.isExpanded ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE : AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                if (i != 262144 && i != 524288) {
                    return super.performAccessibilityAction(view, i, bundle);
                }
                ExpandableItem expandableItem = ExpandableItem.this;
                boolean z = expandableItem.isExpanded;
                boolean z2 = !z;
                if (z == z2) {
                    return true;
                }
                expandableItem.isExpanded = z2;
                expandableItem.notifyItemRangeChanged(0);
                return true;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudExpandableItem);
        typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.google.android.setupdesign.items.Item
    public final int getDefaultLayoutResource() {
        return R.layout.sud_items_expandable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() == R.id.sud_items_expand_button && this.canExpanded) {
            boolean z = this.isExpanded;
            boolean z2 = !z;
            if (z != z2) {
                this.isExpanded = z2;
                notifyItemRangeChanged(0);
            }
            ImageView imageView = (ImageView) view.findViewById(R.id.sud_items_expand_button);
            if (imageView != null) {
                if (this.isExpanded) {
                    imageView.setImageResource(R.drawable.sud_items_collapse_button_icon);
                } else {
                    imageView.setImageResource(R.drawable.sud_items_expand_button_icon);
                }
            }
        }
    }
}
