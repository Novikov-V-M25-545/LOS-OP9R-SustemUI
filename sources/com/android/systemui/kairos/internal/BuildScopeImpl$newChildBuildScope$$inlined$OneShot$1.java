package com.android.systemui.kairos.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BuildScopeImpl$newChildBuildScope$$inlined$OneShot$1 implements Function2 {
    public /* synthetic */ ContextScope $newCoroutineScope$inlined;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        JobImpl jobImpl = (JobImpl) JobKt.getJob(this.$newCoroutineScope$inlined.coroutineContext);
        Unit unit = Unit.INSTANCE;
        jobImpl.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(unit);
        return unit;
    }
}
