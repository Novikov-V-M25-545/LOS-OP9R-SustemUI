package com.android.systemui.qs.tiles.dialog;

import android.content.Context;
import java.util.Set;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetDetailsContentController$$ExternalSyntheticLambda10 implements Function {
    public /* synthetic */ Set f$0;
    public /* synthetic */ Context f$1;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    @Override // java.util.function.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object apply(java.lang.Object r3) {
        /*
            r2 = this;
            java.util.Set r0 = r2.f$0
            android.content.Context r2 = r2.f$1
            com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$1DisplayInfo r3 = (com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.C1DisplayInfo) r3
            java.lang.CharSequence r1 = r3.originalName
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L75
            android.telephony.SubscriptionInfo r0 = r3.subscriptionInfo
            if (r0 == 0) goto L31
            java.lang.Class<android.telephony.TelephonyManager> r1 = android.telephony.TelephonyManager.class
            java.lang.Object r2 = r2.getSystemService(r1)
            android.telephony.TelephonyManager r2 = (android.telephony.TelephonyManager) r2
            int r0 = r0.getSubscriptionId()
            android.telephony.TelephonyManager r2 = r2.createForSubscriptionId(r0)
            java.lang.String r2 = r2.getLine1Number()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L31
            java.lang.String r2 = android.telephony.PhoneNumberUtils.formatNumber(r2)
            goto L32
        L31:
            r2 = 0
        L32:
            android.text.BidiFormatter r0 = android.text.BidiFormatter.getInstance()
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.LTR
            java.lang.String r2 = r0.unicodeWrap(r2, r1)
            if (r2 == 0) goto L4f
            int r0 = r2.length()
            r1 = 4
            if (r0 <= r1) goto L51
            int r0 = r2.length()
            int r0 = r0 - r1
            java.lang.String r2 = r2.substring(r0)
            goto L51
        L4f:
            java.lang.String r2 = ""
        L51:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L5c
            java.lang.CharSequence r2 = r3.originalName
            r3.uniqueName = r2
            return r3
        L5c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.CharSequence r1 = r3.originalName
            r0.append(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r3.uniqueName = r2
            return r3
        L75:
            java.lang.CharSequence r2 = r3.originalName
            r3.uniqueName = r2
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$$ExternalSyntheticLambda10.apply(java.lang.Object):java.lang.Object");
    }
}
