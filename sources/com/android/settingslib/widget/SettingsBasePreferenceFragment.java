package com.android.settingslib.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceGroupAdapter;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.RecyclerView;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SettingsBasePreferenceFragment extends PreferenceFragmentCompat {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MarginItemDecoration extends RecyclerView.ItemDecoration {
        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            rect.bottom = view.getResources().getDimensionPixelSize(R.dimen.settingslib_expressive_space_extrasmall1);
        }
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public final PreferenceGroupAdapter onCreateAdapter(PreferenceScreen preferenceScreen) {
        if (!SettingsThemeHelper.isExpressiveTheme(requireContext())) {
            return new PreferenceGroupAdapter(preferenceScreen);
        }
        SettingsPreferenceGroupAdapter settingsPreferenceGroupAdapter = new SettingsPreferenceGroupAdapter(preferenceScreen);
        settingsPreferenceGroupAdapter.mPreferenceGroup = preferenceScreen;
        settingsPreferenceGroupAdapter.mItemPositionStates = new int[0];
        settingsPreferenceGroupAdapter.mHandler = new Handler(Looper.getMainLooper());
        SettingsPreferenceGroupAdapter$syncRunnable$1 settingsPreferenceGroupAdapter$syncRunnable$1 = new SettingsPreferenceGroupAdapter$syncRunnable$1();
        settingsPreferenceGroupAdapter$syncRunnable$1.this$0 = settingsPreferenceGroupAdapter;
        VarHandle.storeStoreFence();
        settingsPreferenceGroupAdapter.syncRunnable = settingsPreferenceGroupAdapter$syncRunnable$1;
        Context context = preferenceScreen.mContext;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.settingslib_expressive_space_small1);
        settingsPreferenceGroupAdapter.mNormalPaddingStart = dimensionPixelSize;
        settingsPreferenceGroupAdapter.mGroupPaddingStart = dimensionPixelSize * 2;
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.settingslib_expressive_space_small1);
        settingsPreferenceGroupAdapter.mNormalPaddingEnd = dimensionPixelSize2;
        settingsPreferenceGroupAdapter.mGroupPaddingEnd = dimensionPixelSize2 * 2;
        context.getTheme().resolveAttribute(android.R.attr.selectableItemBackground, new TypedValue(), true);
        settingsPreferenceGroupAdapter.updatePreferencesList();
        VarHandle.storeStoreFence();
        return settingsPreferenceGroupAdapter;
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        if (SettingsThemeHelper.isExpressiveTheme(requireContext())) {
            PreferenceFragmentCompat.DividerDecoration dividerDecoration = this.mDividerDecoration;
            dividerDecoration.mDividerHeight = 0;
            dividerDecoration.mDivider = null;
            dividerDecoration.this$0.mList.invalidateItemDecorations();
            RecyclerView recyclerView = this.mList;
            if (recyclerView != null) {
                recyclerView.addItemDecoration(new MarginItemDecoration());
            }
        }
        return viewOnCreateView;
    }
}
