package com.android.systemui.development.domain.interactor;

import android.content.pm.UserInfo;
import com.android.systemui.development.data.repository.DevelopmentSettingRepository;
import com.android.systemui.development.data.repository.DevelopmentSettingRepository$isDevelopmentSettingEnabled$$inlined$emitOnStart$1;
import com.android.systemui.development.data.repository.DevelopmentSettingRepository$isDevelopmentSettingEnabled$$inlined$map$1;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BuildNumberInteractor$buildNumber$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ DevelopmentSettingRepository $repository;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildNumberInteractor$buildNumber$1(DevelopmentSettingRepository developmentSettingRepository, Continuation continuation) {
        super(2, continuation);
        this.$repository = developmentSettingRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BuildNumberInteractor$buildNumber$1 buildNumberInteractor$buildNumber$1 = new BuildNumberInteractor$buildNumber$1(this.$repository, continuation);
        buildNumberInteractor$buildNumber$1.L$0 = obj;
        return buildNumberInteractor$buildNumber$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BuildNumberInteractor$buildNumber$1) create((UserInfo) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserInfo userInfo = (UserInfo) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        DevelopmentSettingRepository developmentSettingRepository = this.$repository;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(developmentSettingRepository.settingFlow, new DevelopmentSettingRepository$isDevelopmentSettingEnabled$$inlined$emitOnStart$1(2, null));
        DevelopmentSettingRepository$isDevelopmentSettingEnabled$$inlined$map$1 developmentSettingRepository$isDevelopmentSettingEnabled$$inlined$map$1 = new DevelopmentSettingRepository$isDevelopmentSettingEnabled$$inlined$map$1();
        developmentSettingRepository$isDevelopmentSettingEnabled$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        developmentSettingRepository$isDevelopmentSettingEnabled$$inlined$map$1.this$0 = developmentSettingRepository;
        developmentSettingRepository$isDevelopmentSettingEnabled$$inlined$map$1.$userInfo$inlined = userInfo;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(developmentSettingRepository$isDevelopmentSettingEnabled$$inlined$map$1, developmentSettingRepository.backgroundDispatcher);
    }
}
