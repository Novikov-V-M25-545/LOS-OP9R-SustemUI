package com.android.systemui.accessibility.data.repository;

import com.android.app.tracing.FlowTracing;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AccessibilityRepositoryImpl$isTouchExplorationEnabled$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AccessibilityRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityRepositoryImpl$isTouchExplorationEnabled$1(AccessibilityRepositoryImpl accessibilityRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = accessibilityRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AccessibilityRepositoryImpl$isTouchExplorationEnabled$1 accessibilityRepositoryImpl$isTouchExplorationEnabled$1 = new AccessibilityRepositoryImpl$isTouchExplorationEnabled$1(this.this$0, continuation);
        accessibilityRepositoryImpl$isTouchExplorationEnabled$1.L$0 = obj;
        return accessibilityRepositoryImpl$isTouchExplorationEnabled$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AccessibilityRepositoryImpl$isTouchExplorationEnabled$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AccessibilityRepositoryImpl$isTouchExplorationEnabled$1$listener$1 accessibilityRepositoryImpl$isTouchExplorationEnabled$1$listener$1 = new AccessibilityRepositoryImpl$isTouchExplorationEnabled$1$listener$1(1, producerScope, ProducerScope.class, "trySend", "trySend-JP2dKIU(Ljava/lang/Object;)Ljava/lang/Object;", 8);
            AccessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_TouchExplorationStateChangeListener$0 accessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_TouchExplorationStateChangeListener$0 = new AccessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_TouchExplorationStateChangeListener$0();
            accessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_TouchExplorationStateChangeListener$0.function = accessibilityRepositoryImpl$isTouchExplorationEnabled$1$listener$1;
            VarHandle.storeStoreFence();
            AccessibilityRepositoryImpl accessibilityRepositoryImpl = this.this$0;
            accessibilityRepositoryImpl.manager.addTouchExplorationStateChangeListener(accessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_TouchExplorationStateChangeListener$0, accessibilityRepositoryImpl.bgHandler);
            ProducerCoroutine producerCoroutine = (ProducerCoroutine) producerScope;
            producerCoroutine.mo2676trySendJP2dKIU(Boolean.valueOf(this.this$0.manager.isTouchExplorationEnabled()));
            FlowTracing flowTracing = FlowTracing.INSTANCE;
            AccessibilityRepositoryImpl accessibilityRepositoryImpl2 = this.this$0;
            AccessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0 accessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0 = new AccessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0(2);
            accessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0.f$0 = accessibilityRepositoryImpl2;
            accessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0.f$1 = accessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_TouchExplorationStateChangeListener$0;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowTracing.tracedAwaitClose(producerCoroutine, "AccessibilityRepository", accessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
