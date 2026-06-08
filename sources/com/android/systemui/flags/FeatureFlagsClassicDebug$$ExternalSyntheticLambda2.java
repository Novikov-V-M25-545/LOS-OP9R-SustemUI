package com.android.systemui.flags;

import androidx.activity.result.ActivityResultRegistry$register$3$$ExternalSyntheticOutline0;
import java.io.PrintWriter;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FeatureFlagsClassicDebug$$ExternalSyntheticLambda2 implements BiConsumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PrintWriter f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i = this.$r8$classId;
        PrintWriter printWriter = this.f$0;
        String str = (String) obj;
        switch (i) {
            case 0:
                printWriter.println("  sysui_flag_" + str + ": " + ((Boolean) obj2));
                break;
            case 1:
                String str2 = (String) obj2;
                StringBuilder sbM = ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("  sysui_flag_", str, ": [length=");
                sbM.append(str2.length());
                sbM.append("] \"");
                sbM.append(str2);
                sbM.append("\"");
                printWriter.println(sbM.toString());
                break;
            default:
                printWriter.println("  sysui_flag_" + str + ": " + ((Integer) obj2));
                break;
        }
    }
}
