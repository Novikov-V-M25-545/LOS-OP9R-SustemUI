package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.Maybe;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda14 implements Function0 {
    public /* synthetic */ AtomicReference f$0;
    public /* synthetic */ ContextScope f$1;
    public /* synthetic */ BuildScopeImpl f$2;
    public /* synthetic */ Events f$3;
    public /* synthetic */ NameData f$4;
    public /* synthetic */ Output f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AtomicReference atomicReference = this.f$0;
        ContextScope contextScope = this.f$1;
        BuildScopeImpl buildScopeImpl = this.f$2;
        Events events = this.f$3;
        NameData fullNameTag = this.f$4;
        Output output = this.f$5;
        if (atomicReference.get() != null) {
            CoroutineScopeKt.cancel(contextScope, null);
        } else {
            String[] strArr = {"truncateToScope"};
            if (!TaggingKt.TaggingEnabled) {
                fullNameTag = NameTaggingDisabled.INSTANCE;
            } else if (!(fullNameTag instanceof NameTaggingDisabled)) {
                if (!(fullNameTag instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr)), ((FullNameTag) fullNameTag).operatorName);
            }
            StateScopeImpl stateScopeImpl = buildScopeImpl.stateScope;
            Init init = EventsKt.getInit(stateScopeImpl.truncateToScope(events, fullNameTag));
            EvalScope evalScope = stateScopeImpl.evalScope;
            ActivationResult activationResultActivate = ((EventsImpl) init.connect(evalScope)).activate(evalScope, output.schedulable);
            if (activationResultActivate != null) {
                NodeConnection nodeConnection = activationResultActivate.connection;
                boolean z = activationResultActivate.needsEval;
                output.upstream = nodeConnection;
                if (!atomicReference.compareAndSet(null, Maybe.Present.m2299boximpl(output))) {
                    buildScopeImpl.scheduleDeactivation(output);
                } else if (z) {
                    output.schedule(evalScope);
                }
            } else {
                CoroutineScopeKt.cancel(contextScope, null);
            }
        }
        return Unit.INSTANCE;
    }
}
