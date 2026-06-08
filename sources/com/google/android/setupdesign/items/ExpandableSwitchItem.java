package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.wm.shell.R;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupdesign.R$styleable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ExpandableSwitchItem extends SwitchItem implements CompoundButton.OnCheckedChangeListener, View.OnClickListener {
    public final CharSequence collapsedSummary;
    public final CharSequence expandedSummary;
    public boolean isExpanded;

    public ExpandableSwitchItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isExpanded = false;
        new AccessibilityDelegateCompat() { // from class: com.google.android.setupdesign.items.ExpandableSwitchItem.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.mInfo);
                accessibilityNodeInfoCompat.addAction(ExpandableSwitchItem.this.isExpanded ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE : AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                if (i != 262144 && i != 524288) {
                    return super.performAccessibilityAction(view, i, bundle);
                }
                ExpandableSwitchItem expandableSwitchItem = ExpandableSwitchItem.this;
                boolean z = expandableSwitchItem.isExpanded;
                boolean z2 = !z;
                if (z == z2) {
                    return true;
                }
                expandableSwitchItem.isExpanded = z2;
                expandableSwitchItem.notifyItemRangeChanged(0);
                return true;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudExpandableSwitchItem);
        this.collapsedSummary = typedArrayObtainStyledAttributes.getText(0);
        this.expandedSummary = typedArrayObtainStyledAttributes.getText(1);
        if (PartnerConfigHelper.isGlifExpressiveEnabled(context)) {
            notifyItemRangeChanged(0);
            typedArrayObtainStyledAttributes.getInt(7, 16);
        } else {
            typedArrayObtainStyledAttributes.getInt(7, 48);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.google.android.setupdesign.items.SwitchItem, com.google.android.setupdesign.items.Item
    public final int getDefaultLayoutResource() {
        return R.layout.sud_items_expandable_switch;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (!PartnerConfigHelper.isGlifExpressiveEnabled(view.getContext())) {
            boolean z = this.isExpanded;
            boolean z2 = !z;
            if (z == z2) {
                return;
            }
            this.isExpanded = z2;
            notifyItemRangeChanged(0);
            return;
        }
        if (view.getId() == R.id.sud_items_summary_container) {
            boolean z3 = this.isExpanded;
            boolean z4 = !z3;
            if (z3 != z4) {
                this.isExpanded = z4;
                notifyItemRangeChanged(0);
            }
            TextView textView = (TextView) view.findViewById(R.id.sud_items_summary);
            if (textView != null) {
                textView.setText(this.isExpanded ? this.expandedSummary : this.collapsedSummary);
            }
            TextView textView2 = (TextView) view.findViewById(R.id.sud_items_more_info);
            if (textView2 != null) {
                if (this.isExpanded) {
                    textView2.setText(R.string.sud_less_info);
                } else {
                    textView2.setText(R.string.sud_more_info);
                }
            }
        }
    }
}
