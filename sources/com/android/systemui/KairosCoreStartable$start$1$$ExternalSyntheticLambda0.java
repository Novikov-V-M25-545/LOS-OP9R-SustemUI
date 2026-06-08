package com.android.systemui;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Set;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KairosCoreStartable$start$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Set f$0;
    public /* synthetic */ KairosCoreStartable f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Set set = this.f$0;
        KairosCoreStartable kairosCoreStartable = this.f$1;
        BuildScope buildScope = (BuildScope) obj;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((KairosActivatable) it.next()).activate(buildScope);
        }
        PartialNameTag partialNameTagNameTag = TaggingKt.nameTag("KairosCoreStartable::notifyStarted");
        KairosCoreStartable$start$1$$ExternalSyntheticLambda1 kairosCoreStartable$start$1$$ExternalSyntheticLambda1 = new KairosCoreStartable$start$1$$ExternalSyntheticLambda1();
        kairosCoreStartable$start$1$$ExternalSyntheticLambda1.f$0 = kairosCoreStartable;
        VarHandle.storeStoreFence();
        return BuildScopeKt.effect(buildScope, TaggingKt.toNameData(partialNameTagNameTag, "BuildScope.effect"), EmptyCoroutineContext.INSTANCE, kairosCoreStartable$start$1$$ExternalSyntheticLambda1);
    }
}
