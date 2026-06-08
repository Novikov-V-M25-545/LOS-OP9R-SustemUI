package com.android.settingslib.widget;

import android.R;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceGroupAdapter;
import androidx.preference.PreferenceScreen;
import androidx.preference.PreferenceViewHolder;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SettingsPreferenceGroupAdapter extends PreferenceGroupAdapter {
    public int mGroupPaddingEnd;
    public int mGroupPaddingStart;
    public Handler mHandler;
    public int[] mItemPositionStates;
    public int mNormalPaddingEnd;
    public int mNormalPaddingStart;
    public PreferenceScreen mPreferenceGroup;
    public SettingsPreferenceGroupAdapter$syncRunnable$1 syncRunnable;
    public static final int[] STATE_SET_SINGLE = {R.attr.state_single};
    public static final int[] STATE_SET_FIRST = {R.attr.state_first};
    public static final int[] STATE_SET_MIDDLE = {R.attr.state_middle};
    public static final int[] STATE_SET_LAST = {R.attr.state_last};
    public static final int[] STATE_SET_SINGLE_HAS_ICON_SPACE = {R.attr.state_single, com.android.wm.shell.R.attr.state_has_icon_space};
    public static final int[] STATE_SET_FIRST_HAS_ICON_SPACE = {R.attr.state_first, com.android.wm.shell.R.attr.state_has_icon_space};
    public static final int[] STATE_SET_MIDDLE_HAS_ICON_SPACE = {R.attr.state_middle, com.android.wm.shell.R.attr.state_has_icon_space};
    public static final int[] STATE_SET_LAST_HAS_ICON_SPACE = {R.attr.state_last, com.android.wm.shell.R.attr.state_has_icon_space};

    @Override // androidx.preference.PreferenceGroupAdapter
    public final void onPreferenceHierarchyChange(Preference preference) {
        SettingsPreferenceGroupAdapter$syncRunnable$1 settingsPreferenceGroupAdapter$syncRunnable$1 = this.syncRunnable;
        Handler handler = this.mHandler;
        super.onPreferenceHierarchyChange(preference);
        if (SettingsThemeHelper.isExpressiveTheme(preference.mContext)) {
            handler.removeCallbacks(settingsPreferenceGroupAdapter$syncRunnable$1);
            handler.post(settingsPreferenceGroupAdapter$syncRunnable$1);
        }
    }

    public final void updatePreferencesList() {
        int i;
        if (SettingsThemeHelper.isExpressiveTheme(this.mPreferenceGroup.mContext)) {
            int[] iArr = this.mItemPositionStates;
            int size = ((ArrayList) this.mVisiblePreferences).size();
            int[] iArr2 = new int[size];
            int i2 = -2;
            int i3 = 0;
            PreferenceGroup preferenceGroup = null;
            while (true) {
                i = R.attr.state_single;
                if (i3 >= size) {
                    break;
                }
                Preference item = getItem(i3);
                item.getClass();
                if ((item instanceof GroupSectionDividerMixin) || (item instanceof PreferenceCategory) || (item instanceof SpacePreference)) {
                    iArr2[i3] = 0;
                } else {
                    PreferenceGroup preferenceGroup2 = item.mParentGroup;
                    boolean z = (item instanceof ExpandablePreference) && ((ExpandablePreference) item).isExpanded;
                    boolean z2 = (preferenceGroup2 instanceof ExpandablePreference) && ((ExpandablePreference) preferenceGroup2).isExpanded;
                    boolean z3 = (Intrinsics.areEqual(preferenceGroup, preferenceGroup2) || preferenceGroup2 == null) ? false : true;
                    if (i2 != i3 - 1 || z || (z3 && !z2)) {
                        if (i2 >= 0) {
                            int i4 = iArr2[i2];
                            if (i4 == 0) {
                                i = 0;
                            } else if (i4 != 16842916) {
                                i = 16842918;
                            }
                            iArr2[i2] = i;
                        }
                        iArr2[i3] = 16842916;
                    } else {
                        iArr2[i3] = 16842917;
                    }
                    i2 = i3;
                    preferenceGroup = preferenceGroup2;
                }
                i3++;
            }
            if (i2 >= 0) {
                int i5 = iArr2[i2];
                if (i5 == 0) {
                    i = 0;
                } else if (i5 != 16842916) {
                    i = 16842918;
                }
                iArr2[i2] = i;
            }
            this.mItemPositionStates = iArr2;
            if (Arrays.equals(iArr2, iArr)) {
                return;
            }
            int[] iArr3 = this.mItemPositionStates;
            int iMin = Math.min(iArr.length, iArr3.length);
            for (int i6 = 0; i6 < iMin; i6++) {
                if (iArr[i6] != iArr3[i6]) {
                    notifyItemChanged(i6);
                }
            }
            int length = iArr3.length - iMin;
            if (length > 0) {
                this.mObservable.notifyItemRangeChanged(iMin, length, null);
            }
        }
    }

    @Override // androidx.preference.PreferenceGroupAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder, int i) {
        int i2;
        Pair pair;
        Pair pair2;
        int[] iArr;
        super.onBindViewHolder(preferenceViewHolder, i);
        if (SettingsThemeHelper.isExpressiveTheme(preferenceViewHolder.itemView.getContext())) {
            View view = preferenceViewHolder.itemView;
            DrawableStateLinearLayout drawableStateLinearLayout = view instanceof DrawableStateLinearLayout ? (DrawableStateLinearLayout) view : null;
            if (drawableStateLinearLayout == null || this.mItemPositionStates[i] == 0) {
                if (i >= 0) {
                    int[] iArr2 = this.mItemPositionStates;
                    if (i < iArr2.length) {
                        switch (iArr2[i]) {
                            case R.attr.state_single:
                                i2 = com.android.wm.shell.R.drawable.settingslib_round_background;
                                break;
                            case R.attr.state_first:
                                i2 = com.android.wm.shell.R.drawable.settingslib_round_background_top;
                                break;
                            case R.attr.state_middle:
                                i2 = com.android.wm.shell.R.drawable.settingslib_round_background_center;
                                break;
                            case R.attr.state_last:
                                i2 = com.android.wm.shell.R.drawable.settingslib_round_background_bottom;
                                break;
                            default:
                                i2 = 0;
                                break;
                        }
                    } else {
                        i2 = 0;
                    }
                } else {
                    i2 = 0;
                }
                int i3 = this.mNormalPaddingEnd;
                int i4 = this.mNormalPaddingStart;
                Preference item = getItem(i);
                int[] iArr3 = this.mItemPositionStates;
                if (i >= iArr3.length) {
                    Log.e("SettingsPrefGroupAdapter", "IndexOutOfBounds: " + ((Object) (item != null ? item.getTitle() : null)) + " in " + i);
                    pair2 = new Pair(0, 0);
                } else {
                    int i5 = iArr3[i];
                    if (item instanceof OnScreenWidgetMixin) {
                        int dimensionPixelSize = item.mContext.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.settingslib_expressive_space_extrasmall4);
                        pair = new Pair(Integer.valueOf(i4 + dimensionPixelSize), Integer.valueOf(i3 + dimensionPixelSize));
                    } else {
                        pair = i5 != 0 ? new Pair(Integer.valueOf(this.mGroupPaddingStart), Integer.valueOf(this.mGroupPaddingEnd)) : new Pair(Integer.valueOf(i4), Integer.valueOf(i3));
                    }
                    pair2 = pair;
                }
                view.setPaddingRelative(((Number) pair2.component1()).intValue(), view.getPaddingTop(), ((Number) pair2.component2()).intValue(), view.getPaddingBottom());
                view.setClipToOutline(i2 != 0);
                view.setBackgroundResource(i2);
                return;
            }
            if (view.getBackground() == null) {
                view.setBackgroundResource(com.android.wm.shell.R.drawable.settingslib_round_background_stateful);
            }
            Drawable background = view.getBackground();
            if (background != null) {
                Rect rect = new Rect();
                background.getPadding(rect);
                view.setPadding(rect.left, rect.top, rect.right, rect.bottom);
            }
            View viewFindViewById = preferenceViewHolder.findViewById(com.android.wm.shell.R.id.icon_frame);
            if (viewFindViewById == null) {
                viewFindViewById = preferenceViewHolder.findViewById(R.id.icon_frame);
            }
            boolean z = (viewFindViewById == null || viewFindViewById.getVisibility() == 8) ? false : true;
            int i6 = this.mItemPositionStates[i];
            switch (i6) {
                case R.attr.state_single:
                    iArr = !z ? STATE_SET_SINGLE : STATE_SET_SINGLE_HAS_ICON_SPACE;
                    break;
                case R.attr.state_first:
                    iArr = !z ? STATE_SET_FIRST : STATE_SET_FIRST_HAS_ICON_SPACE;
                    break;
                case R.attr.state_middle:
                    iArr = !z ? STATE_SET_MIDDLE : STATE_SET_MIDDLE_HAS_ICON_SPACE;
                    break;
                case R.attr.state_last:
                    iArr = !z ? STATE_SET_LAST : STATE_SET_LAST_HAS_ICON_SPACE;
                    break;
                default:
                    throw new IllegalStateException(Integer.valueOf(i6).toString());
            }
            if (Intrinsics.areEqual(drawableStateLinearLayout.extraDrawableState, iArr)) {
                return;
            }
            drawableStateLinearLayout.extraDrawableState = iArr;
            drawableStateLinearLayout.refreshDrawableState();
        }
    }
}
