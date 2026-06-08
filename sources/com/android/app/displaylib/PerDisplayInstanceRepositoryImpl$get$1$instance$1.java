package com.android.app.displaylib;

import android.os.Trace;
import android.util.Log;
import java.util.function.Function;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PerDisplayInstanceRepositoryImpl$get$1$instance$1 implements Function {
    public /* synthetic */ Ref$BooleanRef $newlyCreated;
    public /* synthetic */ PerDisplayInstanceRepositoryImpl this$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        String str;
        Integer num = (Integer) obj;
        Log.d("PerDisplayInstanceRepo", "<" + this.this$0.debugName + "> creating instance for displayId=" + num + ", as it wasn't available.");
        PerDisplayInstanceRepositoryImpl perDisplayInstanceRepositoryImpl = this.this$0;
        if (Trace.isTagEnabled(4096L)) {
            str = "creating instance of " + perDisplayInstanceRepositoryImpl.debugName + " for displayId=" + num;
        } else {
            str = null;
        }
        boolean z = str != null;
        if (z) {
            str.getClass();
            Trace.traceBegin(4096L, str);
        }
        try {
            Object objCreateInstance = perDisplayInstanceRepositoryImpl.instanceProvider.createInstance(num.intValue());
            if (objCreateInstance == null) {
                Log.e("PerDisplayInstanceRepo", "<" + this.this$0.debugName + "> returning null because createInstance(" + num + ") returned null.");
            }
            this.$newlyCreated.element = true;
            return objCreateInstance;
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
