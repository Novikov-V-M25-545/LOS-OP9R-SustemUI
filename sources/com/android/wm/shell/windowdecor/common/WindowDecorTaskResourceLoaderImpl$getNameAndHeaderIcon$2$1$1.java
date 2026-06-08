package com.android.wm.shell.windowdecor.common;

import android.graphics.Bitmap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowDecorTaskResourceLoaderImpl$getNameAndHeaderIcon$2$1$1 implements Function2 {
    public /* synthetic */ SafeContinuation $cont;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        this.$cont.resumeWith(new Pair((CharSequence) obj, (Bitmap) obj2));
        return Unit.INSTANCE;
    }
}
