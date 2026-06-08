package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.icu.text.NumberFormat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.widget.preference.menu.R$styleable;
import com.android.wm.shell.R;
import com.google.android.material.button.MaterialButton;
import java.lang.invoke.VarHandle;
import java.util.Locale;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OrderMenuPreference extends Preference implements MenuHandler {
    public final boolean isMenuButtonVisible;
    public MaterialButton menuButton;
    public final int menuResId;
    public final int number;
    public final OrderMenuPreference preference;
    public final boolean showIconsInPopupMenu;

    public OrderMenuPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        this.preference = this;
        this.isMenuButtonVisible = true;
        this.mLayoutResId = R.layout.settingslib_expressive_preference_ordermenu;
        this.mWidgetLayoutResId = R.layout.settingslib_expressive_button_menu;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MenuPreference, 0, 0);
            this.menuResId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            int i = typedArrayObtainStyledAttributes.getInt(1, 0);
            if (this.number != i) {
                this.number = i;
                notifyChanged();
            }
            this.showIconsInPopupMenu = typedArrayObtainStyledAttributes.getBoolean(2, false);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public final int getMenuResId() {
        return this.menuResId;
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public final boolean getShowIconsInPopupMenu() {
        return this.showIconsInPopupMenu;
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.mDividerAllowedBelow = false;
        preferenceViewHolder.mDividerAllowedAbove = false;
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.settingslib_menu_button);
        MaterialButton materialButton = viewFindViewById instanceof MaterialButton ? (MaterialButton) viewFindViewById : null;
        this.menuButton = materialButton;
        materialButton.setVisibility(this.isMenuButtonVisible ? 0 : 8);
        Context context = this.mContext;
        MaterialButton materialButton2 = this.menuButton;
        if (materialButton2 != null) {
            MenuHandler$setupMenuButton$1 menuHandler$setupMenuButton$1 = new MenuHandler$setupMenuButton$1();
            menuHandler$setupMenuButton$1.this$0 = this;
            menuHandler$setupMenuButton$1.$context = context;
            VarHandle.storeStoreFence();
            materialButton2.setOnClickListener(menuHandler$setupMenuButton$1);
        }
        View viewFindViewById2 = preferenceViewHolder.findViewById(R.id.number_frame);
        if (viewFindViewById2 != null) {
            int i = this.number;
            viewFindViewById2.setVisibility((1 > i || i >= 100) ? 8 : 0);
        }
        View viewFindViewById3 = preferenceViewHolder.findViewById(R.id.number);
        TextView textView = viewFindViewById3 instanceof TextView ? (TextView) viewFindViewById3 : null;
        if (textView != null) {
            textView.setText(NumberFormat.getNumberInstance(Locale.getDefault()).format(Integer.valueOf(this.number)));
        }
    }
}
