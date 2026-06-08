package com.android.settingslib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class CardPreference extends Preference implements GroupSectionDividerMixin {
    public CardPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        this.mLayoutResId = R.layout.settingslib_expressive_preference_card;
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.mDividerAllowedBelow = false;
        preferenceViewHolder.mDividerAllowedAbove = false;
        ImageView imageView = (ImageView) preferenceViewHolder.findViewById(android.R.id.icon1);
        imageView.setVisibility(8);
        imageView.setImageDrawable(null);
        imageView.setContentDescription(null);
        CardPreference$onBindViewHolder$1$1 cardPreference$onBindViewHolder$1$1 = new CardPreference$onBindViewHolder$1$1();
        cardPreference$onBindViewHolder$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        imageView.setOnClickListener(cardPreference$onBindViewHolder$1$1);
        imageView.setClickable(false);
    }
}
