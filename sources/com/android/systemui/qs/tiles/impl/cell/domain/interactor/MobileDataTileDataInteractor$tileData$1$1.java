package com.android.systemui.qs.tiles.impl.cell.domain.interactor;

import com.android.settingslib.graph.SignalDrawable;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.impl.cell.domain.model.MobileDataTileIcon;
import com.android.systemui.qs.tiles.impl.cell.domain.model.MobileDataTileModel;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MobileDataTileDataInteractor$tileData$1$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ MobileDataTileDataInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileDataTileDataInteractor$tileData$1$1(MobileDataTileDataInteractor mobileDataTileDataInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = mobileDataTileDataInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        MobileDataTileDataInteractor$tileData$1$1 mobileDataTileDataInteractor$tileData$1$1 = new MobileDataTileDataInteractor$tileData$1$1(this.this$0, (Continuation) obj3);
        mobileDataTileDataInteractor$tileData$1$1.Z$0 = zBooleanValue;
        mobileDataTileDataInteractor$tileData$1$1.L$0 = (SignalIconModel) obj2;
        return mobileDataTileDataInteractor$tileData$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MobileDataTileIcon resourceIcon;
        boolean z = this.Z$0;
        SignalIconModel signalIconModel = (SignalIconModel) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!z) {
            resourceIcon = new MobileDataTileIcon.ResourceIcon(new Icon.Resource(R.drawable.ic_signal_mobile_data_off, new ContentDescription.Loaded(this.this$0.mobileDataLabel)));
        } else if (signalIconModel instanceof SignalIconModel.Cellular) {
            SignalIconModel.Cellular cellular = (SignalIconModel.Cellular) signalIconModel;
            int state = SignalDrawable.getState(cellular.level, cellular.numberOfLevels, cellular.showExclamationMark);
            MobileDataTileIcon.SignalIcon signalIcon = new MobileDataTileIcon.SignalIcon();
            signalIcon.level = state;
            VarHandle.storeStoreFence();
            resourceIcon = signalIcon;
        } else {
            if (!(signalIconModel instanceof SignalIconModel.Satellite)) {
                throw new NoWhenBranchMatchedException();
            }
            Icon.Resource resource = ((SignalIconModel.Satellite) signalIconModel).icon;
            resourceIcon = new MobileDataTileIcon.ResourceIcon(new Icon.Resource(resource.resId, resource.contentDescription));
        }
        return new MobileDataTileModel(true, z, resourceIcon);
    }
}
