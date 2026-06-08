package com.android.systemui.statusbar.notification;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SourceType$Companion$from$1 {
    public /* synthetic */ String $name;

    public static SourceType$Companion$from$1 from(String str) {
        SourceType$Companion$from$1 sourceType$Companion$from$1 = new SourceType$Companion$from$1();
        sourceType$Companion$from$1.$name = str;
        VarHandle.storeStoreFence();
        return sourceType$Companion$from$1;
    }

    public final String toString() {
        return this.$name;
    }
}
