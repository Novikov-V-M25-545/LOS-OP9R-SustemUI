package com.android.settingslib.widget;

import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class SettingsSpinnerPreference extends Preference implements Preference.OnPreferenceClickListener, GroupSectionDividerMixin {
    public final int mOffset;
    public final AnonymousClass2 mOnSelectedListener;
    public int mPosition;
    public boolean mShouldPerformClick;

    /* JADX INFO: renamed from: com.android.settingslib.widget.SettingsSpinnerPreference$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final void sendAccessibilityEvent(View view, int i) {
            if (i == 4) {
                return;
            }
            super.sendAccessibilityEvent(view, i);
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.widget.SettingsSpinnerPreference$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements AdapterView.OnItemSelectedListener {
        public /* synthetic */ SettingsSpinnerPreference this$0;

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
            SettingsSpinnerPreference settingsSpinnerPreference = this.this$0;
            if (settingsSpinnerPreference.mPosition == i) {
                return;
            }
            settingsSpinnerPreference.mPosition = i;
            settingsSpinnerPreference.getClass();
            int i2 = this.this$0.mPosition;
            throw null;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(AdapterView adapterView) {
            this.this$0.getClass();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SettingsSpinnerPreference(android.content.Context r7, android.util.AttributeSet r8) {
        /*
            r6 = this;
            r6.<init>(r7, r8)
            com.android.settingslib.widget.SettingsSpinnerPreference$2 r0 = new com.android.settingslib.widget.SettingsSpinnerPreference$2
            r0.<init>()
            r0.this$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.mOnSelectedListener = r0
            int[] r0 = com.android.settingslib.widget.spinner.R$styleable.SettingsSpinnerPreference
            r1 = 0
            android.content.res.TypedArray r8 = r7.obtainStyledAttributes(r8, r0, r1, r1)
            int r0 = r8.getInteger(r1, r1)
            r1 = 5
            r2 = 4
            r3 = 2
            if (r0 == r3) goto L31
            r4 = 3
            r5 = 2131559040(0x7f0d0280, float:1.8743413E38)
            if (r0 == r4) goto L34
            if (r0 == r2) goto L34
            if (r0 == r1) goto L2d
            r5 = 2131559048(0x7f0d0288, float:1.874343E38)
            goto L34
        L2d:
            r5 = 2131559039(0x7f0d027f, float:1.874341E38)
            goto L34
        L31:
            r5 = 2131559038(0x7f0d027e, float:1.8743409E38)
        L34:
            r6.mLayoutResId = r5
            r4 = 1
            if (r0 == r4) goto L47
            if (r0 == r3) goto L43
            if (r0 == r2) goto L47
            if (r0 == r1) goto L43
            r0 = 2131168073(0x7f070b49, float:1.7950438E38)
            goto L4a
        L43:
            r0 = 2131168071(0x7f070b47, float:1.7950433E38)
            goto L4a
        L47:
            r0 = 2131168072(0x7f070b48, float:1.7950436E38)
        L4a:
            android.content.res.Resources r7 = r7.getResources()
            int r7 = r7.getDimensionPixelSize(r0)
            r6.mOffset = r7
            r8.recycle()
            r6.mOnClickListener = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.widget.SettingsSpinnerPreference.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        Spinner spinner = (Spinner) preferenceViewHolder.findViewById(R.id.spinner);
        if (spinner == null) {
            return;
        }
        spinner.setAdapter((SpinnerAdapter) null);
        spinner.setSelection(this.mPosition);
        spinner.setOnItemSelectedListener(this.mOnSelectedListener);
        spinner.setLongClickable(false);
        spinner.setDropDownVerticalOffset(this.mOffset);
        spinner.setAccessibilityDelegate(new AnonymousClass1());
        if (this.mShouldPerformClick) {
            this.mShouldPerformClick = false;
            spinner.performClick();
        }
        if (TextUtils.isEmpty(null)) {
            return;
        }
        spinner.setContentDescription(null);
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final void onPreferenceClick(Preference preference) {
        this.mShouldPerformClick = true;
        notifyChanged();
    }
}
