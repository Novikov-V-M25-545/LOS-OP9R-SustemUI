package com.android.systemui.statusbar.phone;

import android.content.Intent;
import android.net.Uri;
import android.os.SystemProperties;
import android.view.View;
import java.io.StringWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda27 implements View.OnClickListener {
    public /* synthetic */ CentralSurfacesImpl f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        Uri uriReportRejectedTouch = centralSurfacesImpl.mFalsingManager.reportRejectedTouch();
        if (uriReportRejectedTouch == null) {
            return;
        }
        StringWriter stringWriter = new StringWriter();
        stringWriter.write("Build info: ");
        stringWriter.write(SystemProperties.get("ro.build.description"));
        stringWriter.write("\nSerial number: ");
        stringWriter.write(SystemProperties.get("ro.serialno"));
        stringWriter.write("\n");
        centralSurfacesImpl.mActivityStarter.startActivityDismissingKeyguard(Intent.createChooser(new Intent("android.intent.action.SEND").setType("*/*").putExtra("android.intent.extra.SUBJECT", "Rejected touch report").putExtra("android.intent.extra.STREAM", uriReportRejectedTouch).putExtra("android.intent.extra.TEXT", stringWriter.toString()), "Share rejected touch report").addFlags(268435456), true, true, null);
    }
}
