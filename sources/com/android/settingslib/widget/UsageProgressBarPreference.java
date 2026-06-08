package com.android.settingslib.widget;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.wm.shell.R;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class UsageProgressBarPreference extends Preference implements GroupSectionDividerMixin {
    public final Pattern mNumberPattern;
    public final int mPercent;

    public UsageProgressBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mNumberPattern = Pattern.compile("[\\d]*[\\٫.,]?[\\d]+");
        this.mPercent = -1;
        this.mLayoutResId = SettingsThemeHelper.isExpressiveTheme(context) ? R.layout.preference_usage_progress_bar_expressive : R.layout.preference_usage_progress_bar;
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        CharSequence charSequence;
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.mDividerAllowedAbove = false;
        preferenceViewHolder.mDividerAllowedBelow = false;
        TextView textView = (TextView) preferenceViewHolder.findViewById(R.id.usage_summary);
        if (TextUtils.isEmpty(null)) {
            charSequence = "";
        } else {
            Matcher matcher = this.mNumberPattern.matcher(null);
            if (matcher.find()) {
                SpannableString spannableString = new SpannableString(null);
                spannableString.setSpan(new TextAppearanceSpan(this.mContext, R.style.TextAppearance_SettingsLib_DisplayLarge_Emphasized), matcher.start(), matcher.end(), 33);
                charSequence = spannableString;
            } else {
                charSequence = null;
            }
        }
        textView.setText(charSequence);
        TextView textView2 = (TextView) preferenceViewHolder.findViewById(R.id.bottom_summary);
        if (TextUtils.isEmpty(null)) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
            textView2.setText((CharSequence) null);
            if (!TextUtils.isEmpty(null)) {
                textView2.setContentDescription(null);
            }
        }
        ProgressBar progressBar = (ProgressBar) preferenceViewHolder.findViewById(android.R.id.progress);
        if (this.mPercent < 0) {
            progressBar.setIndeterminate(true);
        } else {
            progressBar.setIndeterminate(false);
            progressBar.setProgress(this.mPercent);
        }
        FrameLayout frameLayout = (FrameLayout) preferenceViewHolder.findViewById(R.id.custom_content);
        frameLayout.removeAllViews();
        frameLayout.setVisibility(8);
    }
}
