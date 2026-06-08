package com.android.systemui.screenshot.proxy;

import android.util.Log;
import java.util.function.BiConsumer;
import kotlin.coroutines.SafeContinuation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotProxyClient$getFocusedDisplay$2$2 implements BiConsumer {
    public /* synthetic */ SafeContinuation $k;
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Integer num = (Integer) obj;
                Throwable th = (Throwable) obj2;
                if (th != null) {
                    Log.wtf("SystemUiProxy", "getFocusedDisplay", th);
                }
                this.$k.resumeWith(Integer.valueOf(num != null ? num.intValue() : 0));
                break;
            default:
                Boolean bool = (Boolean) obj;
                Throwable th2 = (Throwable) obj2;
                if (th2 != null) {
                    Log.wtf("SystemUiProxy", "isNotificationShadeExpanded", th2);
                }
                this.$k.resumeWith(Boolean.valueOf(bool != null ? bool.booleanValue() : false));
                break;
        }
    }
}
