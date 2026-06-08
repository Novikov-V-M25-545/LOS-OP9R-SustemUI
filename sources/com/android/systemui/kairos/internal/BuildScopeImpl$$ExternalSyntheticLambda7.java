package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.MutableEvents;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ BuildScopeImpl f$0;
    public /* synthetic */ NameData f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BuildScopeImpl buildScopeImpl = this.f$0;
        NameData nameData = this.f$1;
        Network network = buildScopeImpl.getNetwork();
        MutableEvents mutableEvents = new MutableEvents();
        mutableEvents.network = network;
        mutableEvents.nameData = nameData;
        mutableEvents.impl = (InputNode) obj;
        TaggingKt.forceInit(nameData);
        mutableEvents.storage = new AtomicReference(null);
        VarHandle.storeStoreFence();
        BuildScopeImpl$events$1$1 buildScopeImpl$events$1$1 = new BuildScopeImpl$events$1$1();
        buildScopeImpl$events$1$1.$events = mutableEvents;
        VarHandle.storeStoreFence();
        return new Pair(mutableEvents, buildScopeImpl$events$1$1);
    }
}
