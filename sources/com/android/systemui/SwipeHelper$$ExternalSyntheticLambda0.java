package com.android.systemui;

import android.animation.Animator;
import android.view.View;
import java.io.PrintWriter;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SwipeHelper$$ExternalSyntheticLambda0 implements BiConsumer {
    public /* synthetic */ PrintWriter f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        PrintWriter printWriter = this.f$0;
        printWriter.append((CharSequence) "  ").print((View) obj);
        printWriter.append((CharSequence) ": ").println((Animator) obj2);
    }
}
