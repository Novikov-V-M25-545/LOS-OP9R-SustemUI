package com.android.systemui.notetask;

import android.os.Build;
import android.util.Log;
import java.util.function.BiConsumer;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoteTaskBubblesController$areBubblesAvailable$2$1$2 implements BiConsumer {
    public /* synthetic */ CoroutineScope $$this$withContext;
    public /* synthetic */ SafeContinuation $continuation;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        Throwable th = (Throwable) obj2;
        if (th != null) {
            CoroutineScope coroutineScope = this.$$this$withContext;
            boolean z = Build.IS_DEBUGGABLE;
            String simpleName = Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName();
            if (simpleName == null) {
                simpleName = "";
            }
            if (z) {
                Log.printlns(0, 3, simpleName, "Failed to query Bubbles as system user.", th);
            }
        }
        this.$continuation.resumeWith(Boolean.valueOf(bool != null ? bool.booleanValue() : false));
    }
}
