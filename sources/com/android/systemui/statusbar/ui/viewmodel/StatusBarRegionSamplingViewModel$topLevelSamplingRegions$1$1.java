package com.android.systemui.statusbar.ui.viewmodel;

import com.android.internal.view.AppearanceRegion;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class StatusBarRegionSamplingViewModel$topLevelSamplingRegions$1$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        StatusBarRegionSamplingViewModel$topLevelSamplingRegions$1$1 statusBarRegionSamplingViewModel$topLevelSamplingRegions$1$1 = new StatusBarRegionSamplingViewModel$topLevelSamplingRegions$1$1(3, (Continuation) obj3);
        statusBarRegionSamplingViewModel$topLevelSamplingRegions$1$1.L$0 = (AppearanceRegion) obj;
        statusBarRegionSamplingViewModel$topLevelSamplingRegions$1$1.L$1 = (AppearanceRegion) obj2;
        return statusBarRegionSamplingViewModel$topLevelSamplingRegions$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AppearanceRegion appearanceRegion = (AppearanceRegion) this.L$0;
        AppearanceRegion appearanceRegion2 = (AppearanceRegion) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Arrays.asList(appearanceRegion, appearanceRegion2);
    }
}
