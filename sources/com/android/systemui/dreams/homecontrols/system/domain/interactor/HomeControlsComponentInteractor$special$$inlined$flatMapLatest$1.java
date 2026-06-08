package com.android.systemui.dreams.homecontrols.system.domain.interactor;

import android.content.pm.UserInfo;
import android.os.UserHandle;
import com.android.systemui.controls.panels.SelectedComponentRepositoryImpl;
import com.android.systemui.controls.panels.SelectedComponentRepositoryImpl$selectedComponentFlow$$inlined$emitOnStart$1;
import com.android.systemui.controls.panels.SelectedComponentRepositoryImpl$selectedComponentFlow$$inlined$map$1;
import com.android.systemui.util.kotlin.SharedPreferencesExt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HomeControlsComponentInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ HomeControlsComponentInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeControlsComponentInteractor$special$$inlined$flatMapLatest$1(HomeControlsComponentInteractor homeControlsComponentInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = homeControlsComponentInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HomeControlsComponentInteractor$special$$inlined$flatMapLatest$1 homeControlsComponentInteractor$special$$inlined$flatMapLatest$1 = new HomeControlsComponentInteractor$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        homeControlsComponentInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        homeControlsComponentInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return homeControlsComponentInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SelectedComponentRepositoryImpl selectedComponentRepositoryImpl = this.this$0.selectedComponentRepository;
            UserHandle userHandle = ((UserInfo) obj2).getUserHandle();
            selectedComponentRepositoryImpl.getClass();
            FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(SharedPreferencesExt.observe(selectedComponentRepositoryImpl.getSharedPreferencesForUser(userHandle.getIdentifier())), new SelectedComponentRepositoryImpl$selectedComponentFlow$$inlined$emitOnStart$1(2, null));
            SelectedComponentRepositoryImpl$selectedComponentFlow$$inlined$map$1 selectedComponentRepositoryImpl$selectedComponentFlow$$inlined$map$1 = new SelectedComponentRepositoryImpl$selectedComponentFlow$$inlined$map$1();
            selectedComponentRepositoryImpl$selectedComponentFlow$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
            selectedComponentRepositoryImpl$selectedComponentFlow$$inlined$map$1.this$0 = selectedComponentRepositoryImpl;
            selectedComponentRepositoryImpl$selectedComponentFlow$$inlined$map$1.$userHandle$inlined = userHandle;
            VarHandle.storeStoreFence();
            Flow flowFlowOn = FlowKt.flowOn(selectedComponentRepositoryImpl$selectedComponentFlow$$inlined$map$1, selectedComponentRepositoryImpl.bgDispatcher);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOn, this) == coroutineSingletons) {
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
