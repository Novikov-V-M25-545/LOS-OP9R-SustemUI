package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import com.android.wm.shell.R;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupdesign.R$styleable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class SwitchItem extends Item implements CompoundButton.OnCheckedChangeListener {
    public SwitchItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudSwitchItem);
        typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.google.android.setupdesign.items.Item
    public int getDefaultLayoutResource() {
        return R.layout.sud_items_switch;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (PartnerConfigHelper.isGlifExpressiveEnabled(compoundButton.getContext()) && (compoundButton instanceof MaterialSwitch)) {
            MaterialSwitch materialSwitch = (MaterialSwitch) compoundButton;
            if (z) {
                materialSwitch.thumbIconDrawable = compoundButton.getContext().getDrawable(R.drawable.sud_ic_switch_selector_expressive);
                materialSwitch.refreshThumbDrawable();
            } else {
                materialSwitch.thumbIconDrawable = null;
                materialSwitch.refreshThumbDrawable();
            }
        }
    }
}
