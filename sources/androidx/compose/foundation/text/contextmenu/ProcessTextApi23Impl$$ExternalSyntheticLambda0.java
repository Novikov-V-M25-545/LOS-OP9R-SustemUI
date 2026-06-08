package androidx.compose.foundation.text.contextmenu;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ProcessTextApi23Impl$$ExternalSyntheticLambda0 implements Function1 {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r8) {
        /*
            r7 = this;
            android.content.Context r8 = (android.content.Context) r8
            android.content.pm.PackageManager r7 = r8.getPackageManager()
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            java.lang.String r1 = "android.intent.action.PROCESS_TEXT"
            android.content.Intent r0 = r0.setAction(r1)
            java.lang.String r1 = "text/plain"
            android.content.Intent r0 = r0.setType(r1)
            r1 = 0
            java.util.List r7 = r7.queryIntentActivities(r0, r1)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = r7.size()
            r0.<init>(r2)
            int r2 = r7.size()
        L2a:
            if (r1 >= r2) goto L57
            java.lang.Object r3 = r7.get(r1)
            r4 = r3
            android.content.pm.ResolveInfo r4 = (android.content.pm.ResolveInfo) r4
            java.lang.String r5 = r8.getPackageName()
            android.content.pm.ActivityInfo r6 = r4.activityInfo
            java.lang.String r6 = r6.packageName
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L51
            android.content.pm.ActivityInfo r4 = r4.activityInfo
            boolean r5 = r4.exported
            if (r5 == 0) goto L54
            java.lang.String r4 = r4.permission
            if (r4 == 0) goto L51
            int r4 = r8.checkSelfPermission(r4)
            if (r4 != 0) goto L54
        L51:
            r0.add(r3)
        L54:
            int r1 = r1 + 1
            goto L2a
        L57:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.contextmenu.ProcessTextApi23Impl$$ExternalSyntheticLambda0.invoke(java.lang.Object):java.lang.Object");
    }
}
