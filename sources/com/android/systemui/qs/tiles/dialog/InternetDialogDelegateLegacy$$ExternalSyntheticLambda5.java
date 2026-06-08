package com.android.systemui.qs.tiles.dialog;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ InternetDialogDelegateLegacy f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ InternetDialogDelegateLegacy$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                InternetDialogDelegateLegacy internetDialogDelegateLegacy = this.f$0;
                int i = this.f$1;
                TextView textView = (TextView) this.f$2;
                String mobileNetworkSummary = internetDialogDelegateLegacy.mInternetDetailsContentController.getMobileNetworkSummary(i);
                Handler handler = internetDialogDelegateLegacy.mHandler;
                InternetDialogDelegateLegacy$$ExternalSyntheticLambda18 internetDialogDelegateLegacy$$ExternalSyntheticLambda18 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda18(0);
                internetDialogDelegateLegacy$$ExternalSyntheticLambda18.f$0 = mobileNetworkSummary;
                internetDialogDelegateLegacy$$ExternalSyntheticLambda18.f$1 = textView;
                VarHandle.storeStoreFence();
                handler.post(internetDialogDelegateLegacy$$ExternalSyntheticLambda18);
                break;
            default:
                InternetDialogDelegateLegacy internetDialogDelegateLegacy2 = this.f$0;
                int i2 = this.f$1;
                ImageView imageView = (ImageView) this.f$2;
                Drawable signalStrengthDrawable = internetDialogDelegateLegacy2.mInternetDetailsContentController.getSignalStrengthDrawable(i2);
                Handler handler2 = internetDialogDelegateLegacy2.mHandler;
                InternetDialogDelegateLegacy$$ExternalSyntheticLambda18 internetDialogDelegateLegacy$$ExternalSyntheticLambda182 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda18(1);
                internetDialogDelegateLegacy$$ExternalSyntheticLambda182.f$0 = imageView;
                internetDialogDelegateLegacy$$ExternalSyntheticLambda182.f$1 = signalStrengthDrawable;
                VarHandle.storeStoreFence();
                handler2.post(internetDialogDelegateLegacy$$ExternalSyntheticLambda182);
                break;
        }
    }
}
