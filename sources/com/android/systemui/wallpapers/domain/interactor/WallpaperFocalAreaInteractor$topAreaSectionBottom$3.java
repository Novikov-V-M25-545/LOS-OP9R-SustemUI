package com.android.systemui.wallpapers.domain.interactor;

import com.android.systemui.customization.clocks.R$dimen;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class WallpaperFocalAreaInteractor$topAreaSectionBottom$3 extends SuspendLambda implements Function3 {
    /* synthetic */ float F$0;
    /* synthetic */ int I$0;
    int label;
    final /* synthetic */ WallpaperFocalAreaInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WallpaperFocalAreaInteractor$topAreaSectionBottom$3(WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = wallpaperFocalAreaInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj).floatValue();
        int iIntValue = ((Number) obj2).intValue();
        WallpaperFocalAreaInteractor$topAreaSectionBottom$3 wallpaperFocalAreaInteractor$topAreaSectionBottom$3 = new WallpaperFocalAreaInteractor$topAreaSectionBottom$3(this.this$0, (Continuation) obj3);
        wallpaperFocalAreaInteractor$topAreaSectionBottom$3.F$0 = fFloatValue;
        wallpaperFocalAreaInteractor$topAreaSectionBottom$3.I$0 = iIntValue;
        return wallpaperFocalAreaInteractor$topAreaSectionBottom$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float dimensionPixelSize = this.F$0;
        int i = this.I$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            dimensionPixelSize += this.this$0.context.getResources().getDimensionPixelSize(R$dimen.enhanced_smartspace_height);
        }
        return new Float(dimensionPixelSize);
    }
}
