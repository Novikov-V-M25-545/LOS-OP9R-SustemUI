package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.widget.preference.menu.R$styleable;
import com.android.wm.shell.R;
import com.google.android.material.button.MaterialButton;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MenuPreference extends Preference implements MenuHandler {
    public MaterialButton menuButton;
    public final int menuResId;
    public final MenuPreference preference;
    public final boolean showIconsInPopupMenu;

    public MenuPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        this.preference = this;
        this.mLayoutResId = SettingsThemeHelper.isExpressiveTheme(context) ? R.layout.settingslib_expressive_preference : R.layout.settingslib_preference;
        this.mWidgetLayoutResId = R.layout.settingslib_expressive_button_menu;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MenuPreference, 0, 0);
            this.menuResId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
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
        this.menuButton = (MaterialButton) preferenceViewHolder.findViewById(R.id.settingslib_menu_button);
        Context context = this.mContext;
        MaterialButton materialButton = this.menuButton;
        if (materialButton != null) {
            MenuHandler$setupMenuButton$1 menuHandler$setupMenuButton$1 = new MenuHandler$setupMenuButton$1();
            menuHandler$setupMenuButton$1.this$0 = this;
            menuHandler$setupMenuButton$1.$context = context;
            VarHandle.storeStoreFence();
            materialButton.setOnClickListener(menuHandler$setupMenuButton$1);
        }
    }
}
