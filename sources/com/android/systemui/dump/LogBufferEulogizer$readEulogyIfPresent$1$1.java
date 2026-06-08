package com.android.systemui.dump;

import java.io.PrintWriter;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LogBufferEulogizer$readEulogyIfPresent$1$1 implements Consumer {
    public /* synthetic */ PrintWriter $pw;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.$pw.println((String) obj);
    }
}
