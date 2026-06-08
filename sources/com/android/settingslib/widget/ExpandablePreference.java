package com.android.settingslib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceViewHolder;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandablePreference extends PreferenceGroup {
    public ImageView expandIcon;
    public boolean isDirty;
    public boolean isExpanded;

    /* JADX INFO: renamed from: com.android.settingslib.widget.ExpandablePreference$onBindViewHolder$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ ExpandablePreference this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ExpandablePreference expandablePreference = this.this$0;
            expandablePreference.isExpanded = !expandablePreference.isExpanded;
            expandablePreference.isDirty = true;
            expandablePreference.updateExpandedState();
            expandablePreference.notifyChanged();
        }
    }

    public ExpandablePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        this.isDirty = true;
        this.mLayoutResId = R.layout.settingslib_expressive_preference;
        this.mWidgetLayoutResId = R.layout.settingslib_widget_expandable_icon;
    }

    @Override // androidx.preference.PreferenceGroup
    public final boolean addPreference(Preference preference) {
        preference.setVisible(this.isExpanded);
        super.addPreference(preference);
        return true;
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.mDividerAllowedAbove = false;
        preferenceViewHolder.mDividerAllowedBelow = false;
        this.expandIcon = (ImageView) preferenceViewHolder.findViewById(R.id.expand_icon);
        updateExpandedState();
        View view = preferenceViewHolder.itemView;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        view.setOnClickListener(anonymousClass1);
    }

    @Override // androidx.preference.PreferenceGroup
    public final void onPrepareAddPreference(Preference preference) {
        preference.setVisible(this.isExpanded);
        super.onPrepareAddPreference(preference);
    }

    public final void updateExpandedState() {
        float f;
        ImageView imageView = this.expandIcon;
        if (imageView != null) {
            boolean z = this.isExpanded;
            if (z) {
                f = 180.0f;
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        if (this.isDirty) {
            Iterator it = RangesKt.until(0, getPreferenceCount()).iterator();
            while (((IntProgressionIterator) it).hasNext) {
                getPreference(((IntIterator) it).nextInt()).setVisible(this.isExpanded);
            }
            this.isDirty = false;
        }
    }
}
