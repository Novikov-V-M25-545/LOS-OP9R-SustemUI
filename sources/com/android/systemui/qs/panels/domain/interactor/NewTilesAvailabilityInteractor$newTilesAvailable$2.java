package com.android.systemui.qs.panels.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NewTilesAvailabilityInteractor$newTilesAvailable$2 extends SuspendLambda implements Function2 {
    /* synthetic */ int I$0;
    int label;
    final /* synthetic */ NewTilesAvailabilityInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewTilesAvailabilityInteractor$newTilesAvailable$2(NewTilesAvailabilityInteractor newTilesAvailabilityInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = newTilesAvailabilityInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NewTilesAvailabilityInteractor$newTilesAvailable$2 newTilesAvailabilityInteractor$newTilesAvailable$2 = new NewTilesAvailabilityInteractor$newTilesAvailable$2(this.this$0, continuation);
        newTilesAvailabilityInteractor$newTilesAvailable$2.I$0 = ((Number) obj).intValue();
        return newTilesAvailabilityInteractor$newTilesAvailable$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NewTilesAvailabilityInteractor$newTilesAvailable$2) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.this$0.availabilityInteractors.isEmpty()) {
            return FlowKt.flowOf(MapsKt.emptyMap());
        }
        Map map = this.this$0.availabilityInteractors;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Flow flowAvailability = ((QSTileAvailabilityInteractor) entry.getValue()).availability(UserHandle.of(i));
            NewTilesAvailabilityInteractor$newTilesAvailable$2$invokeSuspend$lambda$1$$inlined$map$1 newTilesAvailabilityInteractor$newTilesAvailable$2$invokeSuspend$lambda$1$$inlined$map$1 = new NewTilesAvailabilityInteractor$newTilesAvailable$2$invokeSuspend$lambda$1$$inlined$map$1();
            newTilesAvailabilityInteractor$newTilesAvailable$2$invokeSuspend$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = flowAvailability;
            newTilesAvailabilityInteractor$newTilesAvailable$2$invokeSuspend$lambda$1$$inlined$map$1.$spec$inlined = str;
            VarHandle.storeStoreFence();
            arrayList.add(newTilesAvailabilityInteractor$newTilesAvailable$2$invokeSuspend$lambda$1$$inlined$map$1);
        }
        Flow[] flowArr = (Flow[]) CollectionsKt.toList(arrayList).toArray(new Flow[0]);
        NewTilesAvailabilityInteractor$special$$inlined$map$1 newTilesAvailabilityInteractor$special$$inlined$map$1 = new NewTilesAvailabilityInteractor$special$$inlined$map$1(1);
        newTilesAvailabilityInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowArr;
        VarHandle.storeStoreFence();
        return newTilesAvailabilityInteractor$special$$inlined$map$1;
    }
}
