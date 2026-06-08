package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.Maybe;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletableDeferredImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScheduledAction {
    public CompletableDeferredImpl onResult;
    public Function1 onStartTransaction;
    public Maybe result;

    public final void completed() {
        CompletableDeferredImpl completableDeferredImpl = this.onResult;
        Maybe maybe = this.result;
        if (maybe instanceof Maybe.Present) {
            completableDeferredImpl.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(((Maybe.Present) maybe).value);
        }
        this.result = Maybe.Absent.INSTANCE;
    }
}
