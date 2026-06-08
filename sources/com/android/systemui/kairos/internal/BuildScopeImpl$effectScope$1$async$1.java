package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.CoalescingMutableEvents;
import com.android.systemui.kairos.internal.util.CoroutinesKt$invokeOnCancel$1;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BuildScopeImpl$effectScope$1$async$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ NameData $asyncNameData;
    final /* synthetic */ Function2 $block;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ BuildScopeImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildScopeImpl$effectScope$1$async$1(BuildScopeImpl buildScopeImpl, NameData nameData, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = buildScopeImpl;
        this.$asyncNameData = nameData;
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BuildScopeImpl$effectScope$1$async$1 buildScopeImpl$effectScope$1$async$1 = new BuildScopeImpl$effectScope$1$async$1(this.this$0, this.$asyncNameData, this.$block, continuation);
        buildScopeImpl$effectScope$1$async$1.L$0 = obj;
        return buildScopeImpl$effectScope$1$async$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BuildScopeImpl$effectScope$1$async$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        BuildScopeImpl buildScopeImpl = this.this$0;
        NameData fullNameTag = this.$asyncNameData;
        String[] strArr = {"childEndSignal"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (!(fullNameTag instanceof NameTaggingDisabled)) {
            if (!(fullNameTag instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr)), ((FullNameTag) fullNameTag).operatorName);
        }
        CoalescingMutableEvents coalescingMutableEventsNewStopEmitter = buildScopeImpl.newStopEmitter(fullNameTag);
        BuildScopeImpl$$ExternalSyntheticLambda1 buildScopeImpl$$ExternalSyntheticLambda1 = new BuildScopeImpl$$ExternalSyntheticLambda1(3);
        buildScopeImpl$$ExternalSyntheticLambda1.f$0 = coalescingMutableEventsNewStopEmitter;
        VarHandle.storeStoreFence();
        BuildersKt.launch(coroutineScope, EmptyCoroutineContext.INSTANCE, CoroutineStart.UNDISPATCHED, new CoroutinesKt$invokeOnCancel$1(buildScopeImpl$$ExternalSyntheticLambda1, null));
        this.this$0.stateScope.childStateScope(coalescingMutableEventsNewStopEmitter, this.$asyncNameData);
        NameData nameData = this.$asyncNameData;
        this.this$0.getNetwork();
        TaggingKt.forceInit(nameData);
        BuildScopeImpl$effectScope$1$async$1$scope$1 buildScopeImpl$effectScope$1$async$1$scope$1 = new BuildScopeImpl$effectScope$1$async$1$scope$1();
        buildScopeImpl$effectScope$1$async$1$scope$1.$$delegate_0 = coroutineScope;
        VarHandle.storeStoreFence();
        Function2 function2 = this.$block;
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.L$3 = null;
        this.L$4 = null;
        this.label = 1;
        Object objInvoke = function2.invoke(buildScopeImpl$effectScope$1$async$1$scope$1, this);
        return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
    }
}
