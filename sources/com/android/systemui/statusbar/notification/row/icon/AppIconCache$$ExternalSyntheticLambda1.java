package com.android.systemui.statusbar.notification.row.icon;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppIconCache$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Collection f$0;
    public /* synthetic */ AppIconCache f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zContains;
        int i = this.$r8$classId;
        Collection collection = this.f$0;
        String strSubstring = (String) obj;
        switch (i) {
            case 0:
                int iIndexOf$default = StringsKt.indexOf$default(strSubstring, '|', 0, 6);
                if (iIndexOf$default != -1) {
                    strSubstring = strSubstring.substring(0, iIndexOf$default);
                }
                zContains = collection.contains(strSubstring);
                break;
            default:
                int iIndexOf$default2 = StringsKt.indexOf$default(strSubstring, '|', 0, 6);
                if (iIndexOf$default2 != -1) {
                    strSubstring = strSubstring.substring(0, iIndexOf$default2);
                }
                zContains = collection.contains(strSubstring);
                break;
        }
        return Boolean.valueOf(zContains);
    }
}
