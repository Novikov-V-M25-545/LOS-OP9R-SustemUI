package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.EffectScope;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BuildScopeImpl$effectScope$1 implements EffectScope {
    public /* synthetic */ ContextScope $childScope;
    public /* synthetic */ BuildScopeImpl this$0;

    @Override // com.android.systemui.kairos.EffectScope
    public final Job launch(CoroutineContext coroutineContext, CoroutineStart coroutineStart, NameData nameData, Function2 function2) {
        return BuildersKt.async(this.$childScope, coroutineContext, coroutineStart, new BuildScopeImpl$effectScope$1$async$1(this.this$0, TaggingKt.toNameData(nameData, "EffectScope.async"), function2, null));
    }
}
