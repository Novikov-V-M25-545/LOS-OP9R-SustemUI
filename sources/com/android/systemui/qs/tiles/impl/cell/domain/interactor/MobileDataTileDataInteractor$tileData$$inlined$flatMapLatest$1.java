package com.android.systemui.qs.tiles.impl.cell.domain.interactor;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.impl.cell.domain.model.MobileDataTileIcon;
import com.android.systemui.qs.tiles.impl.cell.domain.model.MobileDataTileModel;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor;
import com.android.wm.shell.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileDataTileDataInteractor$tileData$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ MobileDataTileDataInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileDataTileDataInteractor$tileData$$inlined$flatMapLatest$1(MobileDataTileDataInteractor mobileDataTileDataInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = mobileDataTileDataInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MobileDataTileDataInteractor$tileData$$inlined$flatMapLatest$1 mobileDataTileDataInteractor$tileData$$inlined$flatMapLatest$1 = new MobileDataTileDataInteractor$tileData$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        mobileDataTileDataInteractor$tileData$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        mobileDataTileDataInteractor$tileData$$inlined$flatMapLatest$1.L$1 = obj2;
        return mobileDataTileDataInteractor$tileData$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj2;
            FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(mobileIconInteractor == null ? FlowKt.flowOf(new MobileDataTileModel(false, false, new MobileDataTileIcon.ResourceIcon(new Icon.Resource(R.drawable.ic_mobile_4_4_bar, new ContentDescription.Loaded(this.this$0.mobileDataLabel))))) : FlowKt.flowCombine(mobileIconInteractor.isDataEnabled(), mobileIconInteractor.getSignalLevelIcon(), new MobileDataTileDataInteractor$tileData$1$1(this.this$0, null)), new MobileDataTileDataInteractor$tileData$1$2(this.this$0, null));
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, this) == coroutineSingletons) {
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
