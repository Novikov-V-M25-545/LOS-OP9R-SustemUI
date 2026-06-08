package com.android.systemui.scene.domain.resolver;

import com.android.compose.animation.scene.SceneKey;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HomeSceneFamilyResolver$special$$inlined$combine$1 implements Flow {
    public /* synthetic */ Flow[] $flows$inlined;
    public /* synthetic */ HomeSceneFamilyResolver receiver$inlined;

    /* JADX INFO: renamed from: com.android.systemui.scene.domain.resolver.HomeSceneFamilyResolver$special$$inlined$combine$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Function0 {
        public /* synthetic */ Flow[] $flows;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new Object[this.$flows.length];
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.scene.domain.resolver.HomeSceneFamilyResolver$special$$inlined$combine$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends SuspendLambda implements Function3 {
        int I$0;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ HomeSceneFamilyResolver receiver$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Continuation continuation, HomeSceneFamilyResolver homeSceneFamilyResolver) {
            super(3, continuation);
            this.receiver$inlined = homeSceneFamilyResolver;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3((Continuation) obj3, this.receiver$inlined);
            anonymousClass3.L$0 = (FlowCollector) obj;
            anonymousClass3.L$1 = (Object[]) obj2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object[] objArr = (Object[]) this.L$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                Object obj5 = objArr[3];
                Object obj6 = objArr[4];
                Object obj7 = objArr[5];
                boolean zBooleanValue = ((Boolean) objArr[6]).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj7).booleanValue();
                boolean zBooleanValue3 = ((Boolean) obj6).booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj5).booleanValue();
                boolean zBooleanValue5 = ((Boolean) obj3).booleanValue();
                boolean zBooleanValue6 = ((Boolean) obj2).booleanValue();
                HomeSceneFamilyResolver homeSceneFamilyResolver = this.receiver$inlined;
                Set set = HomeSceneFamilyResolver.homeScenes;
                homeSceneFamilyResolver.getClass();
                SceneKey sceneKeyHomeScene = HomeSceneFamilyResolver.homeScene(zBooleanValue6, zBooleanValue5, (Boolean) obj4, zBooleanValue4, zBooleanValue3, zBooleanValue2, zBooleanValue);
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (flowCollector.emit(sceneKeyHomeScene, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow[] flowArr = this.$flows$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$flows = flowArr;
        VarHandle.storeStoreFence();
        Object objCombineInternal = CombineKt.combineInternal(continuation, anonymousClass2, new AnonymousClass3(null, this.receiver$inlined), flowCollector, flowArr);
        return objCombineInternal == CoroutineSingletons.COROUTINE_SUSPENDED ? objCombineInternal : Unit.INSTANCE;
    }
}
