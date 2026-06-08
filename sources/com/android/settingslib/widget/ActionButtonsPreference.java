package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.MenuPopupWindow$$ExternalSyntheticOutline0;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.wm.shell.R;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class ActionButtonsPreference extends Preference implements GroupSectionDividerMixin {
    public final List mBtnBackgroundStyle1;
    public final List mBtnBackgroundStyle2;
    public final List mBtnBackgroundStyle3;
    public final List mBtnBackgroundStyle4;
    public final ButtonInfo mButton1Info;
    public final ButtonInfo mButton2Info;
    public final ButtonInfo mButton3Info;
    public final ButtonInfo mButton4Info;
    public View mDivider1;
    public View mDivider2;
    public View mDivider3;
    public final List mVisibleButtonInfos;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ButtonInfo {
        public LinearLayout mActionLayout;
        public Button mButton;
        public boolean mIsExpressive = false;
        public TextView mTextView;

        public final boolean isVisible() {
            return this.mButton.getVisibility() == 0;
        }

        public final void setUpButton() {
            if (this.mIsExpressive) {
                this.mTextView.setText((CharSequence) null);
                Button button = this.mButton;
                if (button instanceof MaterialButton) {
                    ((MaterialButton) button).setIcon(null);
                }
                this.mButton.setEnabled(true);
                this.mButton.setOnClickListener(null);
                this.mTextView.setOnClickListener(null);
                this.mActionLayout.setEnabled(true);
                this.mActionLayout.setOnClickListener(null);
                LinearLayout linearLayout = this.mActionLayout;
                TextUtils.isEmpty(null);
                linearLayout.setContentDescription(null);
            } else {
                this.mButton.setText((CharSequence) null);
                this.mButton.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                this.mButton.setOnClickListener(null);
                this.mButton.setEnabled(true);
                Button button2 = this.mButton;
                TextUtils.isEmpty(null);
                button2.setContentDescription(null);
            }
            if (TextUtils.isEmpty(null)) {
                this.mButton.setVisibility(8);
                if (this.mIsExpressive) {
                    this.mTextView.setVisibility(8);
                    this.mActionLayout.setVisibility(8);
                    return;
                }
                return;
            }
            this.mButton.setVisibility(0);
            if (this.mIsExpressive) {
                this.mTextView.setVisibility(0);
                this.mActionLayout.setVisibility(0);
            }
        }
    }

    public ActionButtonsPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mButton1Info = new ButtonInfo();
        this.mButton2Info = new ButtonInfo();
        this.mButton3Info = new ButtonInfo();
        this.mButton4Info = new ButtonInfo();
        this.mVisibleButtonInfos = new ArrayList(4);
        ArrayList arrayList = new ArrayList(1);
        this.mBtnBackgroundStyle1 = arrayList;
        ArrayList arrayList2 = new ArrayList(2);
        this.mBtnBackgroundStyle2 = arrayList2;
        ArrayList arrayList3 = new ArrayList(3);
        this.mBtnBackgroundStyle3 = arrayList3;
        ArrayList arrayList4 = new ArrayList(4);
        this.mBtnBackgroundStyle4 = arrayList4;
        this.mLayoutResId = SettingsThemeHelper.isExpressiveTheme(this.mContext) ? R.layout.settingslib_expressive_action_buttons : R.layout.settingslib_action_buttons;
        setSelectable(false);
        Resources resources = this.mContext.getResources();
        fetchDrawableArray(arrayList, resources.obtainTypedArray(R.array.background_style1));
        fetchDrawableArray(arrayList2, resources.obtainTypedArray(R.array.background_style2));
        fetchDrawableArray(arrayList3, resources.obtainTypedArray(R.array.background_style3));
        fetchDrawableArray(arrayList4, resources.obtainTypedArray(R.array.background_style4));
    }

    public static void setupBackgrounds(List list, List list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list2;
            if (i >= arrayList.size()) {
                return;
            }
            ((ButtonInfo) ((ArrayList) list).get(i)).mButton.setBackground((Drawable) arrayList.get(i));
            i++;
        }
    }

    public static void setupRtlBackgrounds(List list, List list2) {
        ArrayList arrayList = (ArrayList) list2;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((ButtonInfo) ((ArrayList) list).get((arrayList.size() - 1) - size)).mButton.setBackground((Drawable) arrayList.get(size));
        }
    }

    public final void fetchDrawableArray(List list, TypedArray typedArray) {
        for (int i = 0; i < typedArray.length(); i++) {
            list.add(this.mContext.getDrawable(typedArray.getResourceId(i, 0)));
        }
    }

    @Override // androidx.preference.Preference
    public final void notifyChanged() {
        super.notifyChanged();
        if (this.mVisibleButtonInfos.isEmpty()) {
            return;
        }
        this.mVisibleButtonInfos.clear();
        updateLayout();
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.mDividerAllowedAbove = false;
        preferenceViewHolder.mDividerAllowedBelow = false;
        this.mButton1Info.mButton = (Button) preferenceViewHolder.findViewById(R.id.button1);
        this.mButton2Info.mButton = (Button) preferenceViewHolder.findViewById(R.id.button2);
        this.mButton3Info.mButton = (Button) preferenceViewHolder.findViewById(R.id.button3);
        this.mButton4Info.mButton = (Button) preferenceViewHolder.findViewById(R.id.button4);
        if (SettingsThemeHelper.isExpressiveTheme(this.mContext)) {
            ButtonInfo buttonInfo = this.mButton1Info;
            buttonInfo.mIsExpressive = true;
            buttonInfo.mTextView = (TextView) preferenceViewHolder.findViewById(R.id.text1);
            this.mButton1Info.mActionLayout = (LinearLayout) preferenceViewHolder.findViewById(R.id.action1);
            ButtonInfo buttonInfo2 = this.mButton2Info;
            buttonInfo2.mIsExpressive = true;
            buttonInfo2.mTextView = (TextView) preferenceViewHolder.findViewById(R.id.text2);
            this.mButton2Info.mActionLayout = (LinearLayout) preferenceViewHolder.findViewById(R.id.action2);
            ButtonInfo buttonInfo3 = this.mButton3Info;
            buttonInfo3.mIsExpressive = true;
            buttonInfo3.mTextView = (TextView) preferenceViewHolder.findViewById(R.id.text3);
            this.mButton3Info.mActionLayout = (LinearLayout) preferenceViewHolder.findViewById(R.id.action3);
            ButtonInfo buttonInfo4 = this.mButton4Info;
            buttonInfo4.mIsExpressive = true;
            buttonInfo4.mTextView = (TextView) preferenceViewHolder.findViewById(R.id.text4);
            this.mButton4Info.mActionLayout = (LinearLayout) preferenceViewHolder.findViewById(R.id.action4);
        }
        this.mDivider1 = preferenceViewHolder.findViewById(R.id.divider1);
        this.mDivider2 = preferenceViewHolder.findViewById(R.id.divider2);
        this.mDivider3 = preferenceViewHolder.findViewById(R.id.divider3);
        this.mButton1Info.setUpButton();
        this.mButton2Info.setUpButton();
        this.mButton3Info.setUpButton();
        this.mButton4Info.setUpButton();
        if (!this.mVisibleButtonInfos.isEmpty()) {
            this.mVisibleButtonInfos.clear();
        }
        updateLayout();
    }

    public final void updateLayout() {
        if (this.mButton1Info.isVisible()) {
            this.mVisibleButtonInfos.add(this.mButton1Info);
        }
        if (this.mButton2Info.isVisible()) {
            this.mVisibleButtonInfos.add(this.mButton2Info);
        }
        if (this.mButton3Info.isVisible()) {
            this.mVisibleButtonInfos.add(this.mButton3Info);
        }
        if (this.mButton4Info.isVisible()) {
            this.mVisibleButtonInfos.add(this.mButton4Info);
        }
        if (SettingsThemeHelper.isExpressiveTheme(this.mContext)) {
            return;
        }
        boolean z = MenuPopupWindow$$ExternalSyntheticOutline0.m(this.mContext) == 1;
        int size = ((ArrayList) this.mVisibleButtonInfos).size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    if (size != 4) {
                        Log.e("ActionButtonPreference", "No visible buttons info, skip background settings.");
                    } else if (z) {
                        setupRtlBackgrounds(this.mVisibleButtonInfos, this.mBtnBackgroundStyle4);
                    } else {
                        setupBackgrounds(this.mVisibleButtonInfos, this.mBtnBackgroundStyle4);
                    }
                } else if (z) {
                    setupRtlBackgrounds(this.mVisibleButtonInfos, this.mBtnBackgroundStyle3);
                } else {
                    setupBackgrounds(this.mVisibleButtonInfos, this.mBtnBackgroundStyle3);
                }
            } else if (z) {
                setupRtlBackgrounds(this.mVisibleButtonInfos, this.mBtnBackgroundStyle2);
            } else {
                setupBackgrounds(this.mVisibleButtonInfos, this.mBtnBackgroundStyle2);
            }
        } else if (z) {
            setupRtlBackgrounds(this.mVisibleButtonInfos, this.mBtnBackgroundStyle1);
        } else {
            setupBackgrounds(this.mVisibleButtonInfos, this.mBtnBackgroundStyle1);
        }
        if (this.mDivider1 != null && this.mButton1Info.isVisible() && this.mButton2Info.isVisible()) {
            this.mDivider1.setVisibility(0);
        }
        if (this.mDivider2 != null && this.mButton3Info.isVisible() && (this.mButton1Info.isVisible() || this.mButton2Info.isVisible())) {
            this.mDivider2.setVisibility(0);
        }
        if (this.mDivider3 == null || ((ArrayList) this.mVisibleButtonInfos).size() <= 1 || !this.mButton4Info.isVisible()) {
            return;
        }
        this.mDivider3.setVisibility(0);
    }
}
