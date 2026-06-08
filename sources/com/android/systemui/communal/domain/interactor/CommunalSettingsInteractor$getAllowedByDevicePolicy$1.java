package com.android.systemui.communal.domain.interactor;

import android.content.IntentFilter;
import android.content.pm.UserInfo;
import android.os.UserHandle;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.communal.data.repository.CommunalSettingsRepositoryImpl;
import com.android.systemui.communal.data.repository.CommunalSettingsRepositoryImpl$getAllowedByDevicePolicy$$inlined$emitOnStart$1;
import com.android.systemui.communal.data.repository.CommunalSettingsRepositoryImpl$getAllowedByDevicePolicy$$inlined$map$1;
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
final class CommunalSettingsInteractor$getAllowedByDevicePolicy$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ UserInfo $user;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ CommunalSettingsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalSettingsInteractor$getAllowedByDevicePolicy$1(CommunalSettingsInteractor communalSettingsInteractor, UserInfo userInfo, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communalSettingsInteractor;
        this.$user = userInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CommunalSettingsInteractor$getAllowedByDevicePolicy$1 communalSettingsInteractor$getAllowedByDevicePolicy$1 = new CommunalSettingsInteractor$getAllowedByDevicePolicy$1(this.this$0, this.$user, continuation);
        communalSettingsInteractor$getAllowedByDevicePolicy$1.Z$0 = ((Boolean) obj).booleanValue();
        return communalSettingsInteractor$getAllowedByDevicePolicy$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((CommunalSettingsInteractor$getAllowedByDevicePolicy$1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!z) {
            return FlowKt.flowOf(Boolean.FALSE);
        }
        CommunalSettingsRepositoryImpl communalSettingsRepositoryImpl = this.this$0.repository;
        UserInfo userInfo = this.$user;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(BroadcastDispatcher.broadcastFlow$default(communalSettingsRepositoryImpl.broadcastDispatcher, new IntentFilter("android.app.action.DEVICE_POLICY_MANAGER_STATE_CHANGED"), UserHandle.ALL, 12), new CommunalSettingsRepositoryImpl$getAllowedByDevicePolicy$$inlined$emitOnStart$1(2, null));
        CommunalSettingsRepositoryImpl$getAllowedByDevicePolicy$$inlined$map$1 communalSettingsRepositoryImpl$getAllowedByDevicePolicy$$inlined$map$1 = new CommunalSettingsRepositoryImpl$getAllowedByDevicePolicy$$inlined$map$1();
        communalSettingsRepositoryImpl$getAllowedByDevicePolicy$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        communalSettingsRepositoryImpl$getAllowedByDevicePolicy$$inlined$map$1.this$0 = communalSettingsRepositoryImpl;
        communalSettingsRepositoryImpl$getAllowedByDevicePolicy$$inlined$map$1.$user$inlined = userInfo;
        VarHandle.storeStoreFence();
        return communalSettingsRepositoryImpl$getAllowedByDevicePolicy$$inlined$map$1;
    }
}
