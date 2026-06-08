package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.media.controls.ui.controller.MediaHierarchyManager$setUpListenersAndCallbacks$7;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MediaHierarchyManager$setUpListenersAndCallbacks$11 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ MediaHierarchyManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaHierarchyManager$setUpListenersAndCallbacks$11(MediaHierarchyManager mediaHierarchyManager, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaHierarchyManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaHierarchyManager$setUpListenersAndCallbacks$11(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((MediaHierarchyManager$setUpListenersAndCallbacks$11) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow shadeExpansion = ((ShadeInteractorImpl) this.this$0.shadeInteractor).baseShadeInteractor.getShadeExpansion();
            MediaHierarchyManager mediaHierarchyManager = this.this$0;
            MediaHierarchyManager$setUpListenersAndCallbacks$7.AnonymousClass1 anonymousClass1 = new MediaHierarchyManager$setUpListenersAndCallbacks$7.AnonymousClass1(2);
            anonymousClass1.this$0 = mediaHierarchyManager;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (shadeExpansion.collect(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
