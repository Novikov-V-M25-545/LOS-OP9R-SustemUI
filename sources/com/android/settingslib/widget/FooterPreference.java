package com.android.settingslib.widget;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.net.URISyntaxException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class FooterPreference extends Preference implements GroupSectionDividerMixin, OnScreenWidgetMixin {
    int mIconVisibility;
    View.OnClickListener mLearnMoreListener;
    public FooterLearnMoreSpan mLearnMoreSpan;
    public CharSequence mLearnMoreText;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FooterLearnMoreSpan extends URLSpan {
        public View.OnClickListener mClickListener;

        @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
        public final void onClick(View view) {
            View.OnClickListener onClickListener = this.mClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FooterPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.footerPreferenceStyle, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.expressiveFooterPreferenceTheme});
        if (typedArrayObtainStyledAttributes.getResourceId(0, 0) == 0) {
            context.getTheme().applyStyle(R.style.ThemeOverlay_ExpressiveFooterPreference, false);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.mIconVisibility = 0;
        this.mLayoutResId = R.layout.preference_footer;
        if (getIcon() == null) {
            setIcon(AppCompatResources.getDrawable(R.drawable.settingslib_ic_info_outline_24, context));
            this.mIconResId = R.drawable.settingslib_ic_info_outline_24;
        }
        setOrder(2147483646);
        if (TextUtils.isEmpty(this.mKey)) {
            setKey("footer_preference");
        }
        setSelectable(false);
        this.mPersistent = false;
    }

    public CharSequence getContentDescription() {
        return null;
    }

    @Override // androidx.preference.Preference
    public final CharSequence getSummary() {
        return this.mTitle;
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        URLSpan uRLSpan;
        String url;
        super.onBindViewHolder(preferenceViewHolder);
        TextView textView = (TextView) preferenceViewHolder.itemView.findViewById(android.R.id.title);
        if (textView != null) {
            if (!TextUtils.isEmpty(null)) {
                textView.setContentDescription(null);
            }
            CharSequence charSequence = this.mTitle;
            if (charSequence instanceof Spanned) {
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    SpannableString spannableString = new SpannableString(charSequence);
                    for (ClickableSpan clickableSpan : clickableSpanArr) {
                        if ((clickableSpan instanceof URLSpan) && (url = (uRLSpan = (URLSpan) clickableSpan).getURL()) != null && url.startsWith("intent:")) {
                            int spanStart = spannableString.getSpanStart(uRLSpan);
                            int spanEnd = spannableString.getSpanEnd(uRLSpan);
                            spannableString.removeSpan(uRLSpan);
                            try {
                                final Intent uri = Intent.parseUri(url, 1);
                                spannableString.setSpan(new ClickableSpan() { // from class: com.android.settingslib.widget.FooterPreference.1
                                    @Override // android.text.style.ClickableSpan
                                    public final void onClick(View view) {
                                        FooterPreference.this.mContext.startActivity(uri);
                                    }
                                }, spanStart, spanEnd, 33);
                            } catch (URISyntaxException e) {
                                Log.e("FooterPreference", "Invalid URI ".concat(url), e);
                            }
                        }
                    }
                    textView.setText(spannableString);
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                }
            }
        }
        TextView textView2 = (TextView) preferenceViewHolder.itemView.findViewById(R.id.settingslib_learn_more);
        if (textView2 != null) {
            if (this.mLearnMoreListener != null) {
                textView2.setVisibility(0);
                if (TextUtils.isEmpty(this.mLearnMoreText)) {
                    this.mLearnMoreText = textView2.getText();
                } else {
                    textView2.setText(this.mLearnMoreText);
                }
                SpannableString spannableString2 = new SpannableString(this.mLearnMoreText);
                FooterLearnMoreSpan footerLearnMoreSpan = this.mLearnMoreSpan;
                if (footerLearnMoreSpan != null) {
                    spannableString2.removeSpan(footerLearnMoreSpan);
                }
                View.OnClickListener onClickListener = this.mLearnMoreListener;
                FooterLearnMoreSpan footerLearnMoreSpan2 = new FooterLearnMoreSpan("");
                footerLearnMoreSpan2.mClickListener = onClickListener;
                VarHandle.storeStoreFence();
                this.mLearnMoreSpan = footerLearnMoreSpan2;
                spannableString2.setSpan(footerLearnMoreSpan2, 0, spannableString2.length(), 0);
                textView2.setText(spannableString2);
            } else {
                textView2.setVisibility(8);
            }
        }
        View viewFindViewById = preferenceViewHolder.itemView.findViewById(R.id.icon_frame);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(this.mIconVisibility);
        }
    }

    @Override // androidx.preference.Preference
    public final void setSummary(CharSequence charSequence) {
        setTitle(charSequence);
    }

    @Override // androidx.preference.Preference
    public final void setSummary(int i) {
        setTitle(i);
    }
}
