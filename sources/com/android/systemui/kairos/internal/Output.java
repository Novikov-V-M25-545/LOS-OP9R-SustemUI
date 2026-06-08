package com.android.systemui.kairos.internal;

import com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda4;
import com.android.systemui.kairos.internal.Schedulable;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Output {
    public final NameData nameData;
    public final Function0 onDeath;
    public final Function2 onEmit;
    public Object result;
    public final Schedulable.O schedulable;
    public NodeConnection upstream;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NoResult {
        public static final NoResult INSTANCE = new NoResult();
    }

    public Output(NameData nameData, Function0 function0, Function2 function2) {
        this.nameData = nameData;
        this.onDeath = function0;
        this.onEmit = function2;
        TaggingKt.forceInit(nameData);
        Schedulable.O o = new Schedulable.O();
        o.output = this;
        VarHandle.storeStoreFence();
        this.schedulable = o;
        this.result = NoResult.INSTANCE;
    }

    public final void schedule(EvalScope evalScope) {
        NodeConnection nodeConnection = this.upstream;
        if (nodeConnection == null) {
            throw new IllegalStateException("output scheduled with null upstream");
        }
        this.result = nodeConnection.directUpstream.getPushEvent(evalScope);
        evalScope.scheduleOutput(this);
    }

    public final String toString() {
        return super.toString() + "[" + this.nameData + "]";
    }

    public /* synthetic */ Output(NameData nameData, Function2 function2) {
        this(nameData, new AnimatedDialog$$ExternalSyntheticLambda4(), function2);
    }
}
