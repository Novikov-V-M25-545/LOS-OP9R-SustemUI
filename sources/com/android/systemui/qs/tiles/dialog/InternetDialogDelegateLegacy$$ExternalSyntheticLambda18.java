package com.android.systemui.qs.tiles.dialog;

import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda18 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ InternetDialogDelegateLegacy$$ExternalSyntheticLambda18(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                String str = (String) this.f$0;
                TextView textView = (TextView) this.f$1;
                if (!TextUtils.isEmpty(str)) {
                    textView.setText(Html.fromHtml(str, 0));
                    textView.setBreakStrategy(0);
                    textView.setTextAppearance(R.style.TextAppearance_InternetDialog_Active);
                }
                break;
            case 1:
                ((ImageView) this.f$0).setImageDrawable((Drawable) this.f$1);
                break;
            default:
                InternetDialogDelegateLegacy internetDialogDelegateLegacy = (InternetDialogDelegateLegacy) this.f$1;
                String str2 = (String) this.f$0;
                internetDialogDelegateLegacy.getClass();
                if (!TextUtils.isEmpty(str2)) {
                    internetDialogDelegateLegacy.mMobileSummaryText.setText(Html.fromHtml(str2, 0));
                    internetDialogDelegateLegacy.mMobileSummaryText.setBreakStrategy(0);
                    internetDialogDelegateLegacy.mMobileSummaryText.setVisibility(0);
                } else {
                    internetDialogDelegateLegacy.mMobileSummaryText.setVisibility(8);
                }
                break;
        }
    }
}
