package com.android.settingslib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.wm.shell.R;
import com.google.android.material.button.MaterialButtonToggleGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SegmentedButtonPreference extends Preference implements GroupSectionDividerMixin {
    public final Map buttonEnableData;
    public MaterialButtonToggleGroup buttonGroup;
    public final List buttonLabels;
    public final Map buttonSetupData;
    public final Map buttonVisibilityData;
    public final int checkedIndex;

    public SegmentedButtonPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        this.buttonLabels = new ArrayList();
        this.buttonSetupData = new LinkedHashMap();
        this.buttonVisibilityData = new LinkedHashMap();
        this.buttonEnableData = new LinkedHashMap();
        this.checkedIndex = -1;
        this.mLayoutResId = R.layout.settingslib_expressive_preference_segmentedbutton;
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        View childAt;
        View childAt2;
        View childAt3;
        MaterialButtonToggleGroup materialButtonToggleGroup;
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.mDividerAllowedBelow = false;
        preferenceViewHolder.mDividerAllowedAbove = false;
        this.buttonGroup = (MaterialButtonToggleGroup) preferenceViewHolder.findViewById(R.id.button_group);
        this.buttonLabels.add(0, (TextView) preferenceViewHolder.findViewById(R.id.button_1_text));
        this.buttonLabels.add(1, (TextView) preferenceViewHolder.findViewById(R.id.button_2_text));
        this.buttonLabels.add(2, (TextView) preferenceViewHolder.findViewById(R.id.button_3_text));
        this.buttonLabels.add(3, (TextView) preferenceViewHolder.findViewById(R.id.button_4_text));
        if (!this.buttonSetupData.isEmpty() && (materialButtonToggleGroup = this.buttonGroup) != null) {
            materialButtonToggleGroup.setVisibility(0);
        }
        Iterator it = this.buttonSetupData.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ((Number) entry.getKey()).intValue();
            Pair pair = (Pair) entry.getValue();
            if (pair.getSecond() != null) {
                throw new ClassCastException();
            }
            throw new NoWhenBranchMatchedException();
        }
        Iterator it2 = this.buttonVisibilityData.entrySet().iterator();
        while (true) {
            int i = 8;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entry2 = (Map.Entry) it2.next();
            int iIntValue = ((Number) entry2.getKey()).intValue();
            boolean zBooleanValue = ((Boolean) entry2.getValue()).booleanValue();
            MaterialButtonToggleGroup materialButtonToggleGroup2 = this.buttonGroup;
            if (materialButtonToggleGroup2 != null && (childAt3 = materialButtonToggleGroup2.getChildAt(iIntValue)) != null) {
                childAt3.setVisibility(!zBooleanValue ? 8 : 0);
            }
            View view = (View) ((ArrayList) this.buttonLabels).get(iIntValue);
            if (zBooleanValue) {
                i = 0;
            }
            view.setVisibility(i);
        }
        for (Map.Entry entry3 : this.buttonEnableData.entrySet()) {
            int iIntValue2 = ((Number) entry3.getKey()).intValue();
            boolean zBooleanValue2 = ((Boolean) entry3.getValue()).booleanValue();
            MaterialButtonToggleGroup materialButtonToggleGroup3 = this.buttonGroup;
            if (materialButtonToggleGroup3 != null && (childAt2 = materialButtonToggleGroup3.getChildAt(iIntValue2)) != null) {
                childAt2.setEnabled(zBooleanValue2);
            }
        }
        MaterialButtonToggleGroup materialButtonToggleGroup4 = this.buttonGroup;
        if (materialButtonToggleGroup4 != null) {
            materialButtonToggleGroup4.onButtonCheckedListeners.clear();
            int i2 = this.checkedIndex;
            MaterialButtonToggleGroup materialButtonToggleGroup5 = this.buttonGroup;
            if (materialButtonToggleGroup5 == null || (childAt = materialButtonToggleGroup5.getChildAt(i2)) == null) {
                MaterialButtonToggleGroup materialButtonToggleGroup6 = this.buttonGroup;
                if (materialButtonToggleGroup6 != null) {
                    materialButtonToggleGroup6.updateCheckedIds(new HashSet());
                    return;
                }
                return;
            }
            if (childAt.getId() == -1 || childAt.getVisibility() == 8) {
                MaterialButtonToggleGroup materialButtonToggleGroup7 = this.buttonGroup;
                if (materialButtonToggleGroup7 != null) {
                    materialButtonToggleGroup7.updateCheckedIds(new HashSet());
                    return;
                }
                return;
            }
            MaterialButtonToggleGroup materialButtonToggleGroup8 = this.buttonGroup;
            if (materialButtonToggleGroup8 != null) {
                materialButtonToggleGroup8.checkInternal(childAt.getId(), true);
            }
        }
    }
}
