package com.android.systemui.mediaprojection.appselector.data;

import java.util.List;
import java.util.function.Consumer;
import kotlin.coroutines.SafeContinuation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShellRecentTaskListProvider$getTasks$2$1 implements Consumer {
    public /* synthetic */ SafeContinuation $continuation;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.$continuation.resumeWith((List) obj);
    }
}
