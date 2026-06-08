package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.EffectScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.KairosScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ KairosScope f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ BuildScopeImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                BuildScopeImpl buildScopeImpl = (BuildScopeImpl) this.f$0;
                BuildScopeImpl buildScopeImpl2 = (BuildScopeImpl) this.f$1;
                Output output = (Output) this.f$2;
                Init init = EventsKt.getInit((Events) buildScopeImpl.stateScope.deathSignalLazy.getValue());
                StateScopeImpl stateScopeImpl = buildScopeImpl2.stateScope;
                EventsImpl eventsImpl = (EventsImpl) init.connect(stateScopeImpl.evalScope);
                EvalScope evalScope = stateScopeImpl.evalScope;
                ActivationResult activationResultActivate = eventsImpl.activate(evalScope, output.schedulable);
                if (activationResultActivate != null) {
                    NodeConnection nodeConnection = activationResultActivate.connection;
                    boolean z = activationResultActivate.needsEval;
                    output.upstream = nodeConnection;
                    if (z) {
                        output.schedule(evalScope);
                    }
                }
                break;
            default:
                ((Function2) this.f$0).invoke((EffectScope) this.f$1, this.f$2);
                break;
        }
        return Unit.INSTANCE;
    }
}
