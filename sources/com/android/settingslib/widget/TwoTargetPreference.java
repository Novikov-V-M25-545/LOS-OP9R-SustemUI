package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class TwoTargetPreference extends Preference {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwoTargetPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.expressiveTwoTargetPreferenceTheme});
        if (typedArrayObtainStyledAttributes.getResourceId(0, 0) == 0) {
            context.getTheme().applyStyle(R.style.ThemeOverlay_ExpressiveTwoTargetPreference, false);
        }
        typedArrayObtainStyledAttributes.recycle();
        init$3(context);
    }

    public int getSecondTargetResId() {
        return 0;
    }

    public final void init$3(Context context) {
        this.mLayoutResId = SettingsThemeHelper.isExpressiveTheme(context) ? R.layout.settingslib_expressive_preference_two_target : R.layout.preference_two_target;
        context.getResources().getDimensionPixelSize(R.dimen.two_target_pref_small_icon_size);
        context.getResources().getDimensionPixelSize(R.dimen.two_target_pref_medium_icon_size);
        int secondTargetResId = getSecondTargetResId();
        if (secondTargetResId != 0) {
            this.mWidgetLayoutResId = secondTargetResId;
        }
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.two_target_divider);
        View viewFindViewById2 = preferenceViewHolder.findViewById(android.R.id.widget_frame);
        boolean zShouldHideSecondTarget = shouldHideSecondTarget();
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(zShouldHideSecondTarget ? 8 : 0);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(zShouldHideSecondTarget ? 8 : 0);
        }
    }

    public boolean shouldHideSecondTarget() {
        return getSecondTargetResId() == 0;
    }
}
