package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.widget.preference.banner.R$styleable;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BannerMessagePreferenceGroup extends PreferenceGroup implements GroupSectionDividerMixin {
    public final List childPreferences;
    public final Drawable collapseIcon;
    public final String collapseKey;
    public SectionButtonPreference collapsePreference;
    public final String collapseTitle;
    public final String expandKey;
    public NumberButtonPreference expandPreference;
    public final String expandTitle;
    public boolean isExpanded;

    public BannerMessagePreferenceGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        this.childPreferences = new ArrayList();
        this.mPersistent = false;
        this.mLayoutResId = R.layout.settingslib_banner_message_preference_group;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BannerMessagePreferenceGroup, 0, 0);
        this.expandKey = typedArrayObtainStyledAttributes.getString(3);
        this.expandTitle = typedArrayObtainStyledAttributes.getString(4);
        this.collapseKey = typedArrayObtainStyledAttributes.getString(1);
        this.collapseTitle = typedArrayObtainStyledAttributes.getString(2);
        this.collapseIcon = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.PreferenceGroup
    public final boolean addPreference(Preference preference) {
        if (!(preference instanceof BannerMessagePreference) || ((ArrayList) this.childPreferences).size() >= 3) {
            return false;
        }
        this.childPreferences.add(preference);
        maybeCreateExpandCollapsePreference();
        NumberButtonPreference numberButtonPreference = this.expandPreference;
        if (numberButtonPreference != null) {
            numberButtonPreference.count = ((ArrayList) this.childPreferences).size() - 1;
            numberButtonPreference.notifyChanged();
        }
        updateExpandCollapsePreference();
        updateChildrenVisibility$1();
        super.addPreference(preference);
        return true;
    }

    public final void maybeCreateExpandCollapsePreference() {
        if (((ArrayList) this.childPreferences).size() >= 2) {
            if (this.expandPreference == null) {
                NumberButtonPreference numberButtonPreference = new NumberButtonPreference(this.mContext, null, 14);
                numberButtonPreference.setKey(this.expandKey);
                numberButtonPreference.setTitle(this.expandTitle);
                numberButtonPreference.count = ((ArrayList) this.childPreferences).size() - 1;
                numberButtonPreference.notifyChanged();
                numberButtonPreference.notifyChanged();
                numberButtonPreference.setOrder(99);
                BannerMessagePreferenceGroup$maybeCreateExpandCollapsePreference$1$1 bannerMessagePreferenceGroup$maybeCreateExpandCollapsePreference$1$1 = new BannerMessagePreferenceGroup$maybeCreateExpandCollapsePreference$1$1();
                bannerMessagePreferenceGroup$maybeCreateExpandCollapsePreference$1$1.this$0 = this;
                VarHandle.storeStoreFence();
                numberButtonPreference.clickListener = bannerMessagePreferenceGroup$maybeCreateExpandCollapsePreference$1$1;
                this.expandPreference = numberButtonPreference;
                super.addPreference(numberButtonPreference);
            }
            if (this.collapsePreference == null) {
                SectionButtonPreference sectionButtonPreference = new SectionButtonPreference(this.mContext, null, 14);
                sectionButtonPreference.setKey(this.collapseKey);
                sectionButtonPreference.setTitle(this.collapseTitle);
                sectionButtonPreference.setIcon(this.collapseIcon);
                sectionButtonPreference.setOrder(100);
                BannerMessagePreferenceGroup$$ExternalSyntheticLambda0 bannerMessagePreferenceGroup$$ExternalSyntheticLambda0 = new BannerMessagePreferenceGroup$$ExternalSyntheticLambda0();
                bannerMessagePreferenceGroup$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                sectionButtonPreference.clickListener = bannerMessagePreferenceGroup$$ExternalSyntheticLambda0;
                sectionButtonPreference.notifyChanged();
                this.collapsePreference = sectionButtonPreference;
                super.addPreference(sectionButtonPreference);
            }
        }
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        maybeCreateExpandCollapsePreference();
        updateExpandCollapsePreference();
        updateChildrenVisibility$1();
    }

    public final void updateChildrenVisibility$1() {
        int size = ((ArrayList) this.childPreferences).size();
        for (int i = 0; i < size; i++) {
            BannerMessagePreference bannerMessagePreference = (BannerMessagePreference) ((ArrayList) this.childPreferences).get(i);
            if (i == 0) {
                bannerMessagePreference.setVisible(true);
            } else {
                bannerMessagePreference.setVisible(this.isExpanded);
            }
        }
    }

    public final void updateExpandCollapsePreference() {
        NumberButtonPreference numberButtonPreference = this.expandPreference;
        boolean z = false;
        if (numberButtonPreference != null) {
            numberButtonPreference.setVisible(!this.isExpanded && ((ArrayList) this.childPreferences).size() > 1);
        }
        SectionButtonPreference sectionButtonPreference = this.collapsePreference;
        if (sectionButtonPreference != null) {
            if (this.isExpanded && ((ArrayList) this.childPreferences).size() > 1) {
                z = true;
            }
            sectionButtonPreference.setVisible(z);
        }
    }
}
