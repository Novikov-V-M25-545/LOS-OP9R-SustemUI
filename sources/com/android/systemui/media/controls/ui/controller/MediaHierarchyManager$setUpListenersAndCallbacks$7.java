package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MediaHierarchyManager$setUpListenersAndCallbacks$7 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ MediaHierarchyManager this$0;

    /* JADX INFO: renamed from: com.android.systemui.media.controls.ui.controller.MediaHierarchyManager$setUpListenersAndCallbacks$7$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ MediaHierarchyManager this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    MediaHierarchyManager mediaHierarchyManager = this.this$0;
                    mediaHierarchyManager.skipQqsOnExpansion = zBooleanValue;
                    MediaHierarchyManager.updateDesiredLocation$default(mediaHierarchyManager, false, 3);
                    break;
                case 1:
                    boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                    MediaHierarchyManager mediaHierarchyManager2 = this.this$0;
                    mediaHierarchyManager2.isPrimaryBouncerShowing = zBooleanValue2;
                    mediaHierarchyManager2.updateUserVisibility();
                    break;
                case 2:
                    float fFloatValue = ((Number) obj).floatValue();
                    if (fFloatValue >= 1.0f || fFloatValue <= 0.0f) {
                        this.this$0.setTransitionToFullShadeAmount(fFloatValue);
                    }
                    break;
                case 3:
                    boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                    MediaHierarchyManager mediaHierarchyManager3 = this.this$0;
                    mediaHierarchyManager3.isAnyShadeFullyExpanded = zBooleanValue3;
                    mediaHierarchyManager3.updateUserVisibility();
                    break;
                default:
                    boolean z = ((KeyguardState) obj) == KeyguardState.LOCKSCREEN;
                    MediaHierarchyManager mediaHierarchyManager4 = this.this$0;
                    if (mediaHierarchyManager4.isOnLockscreen != z) {
                        mediaHierarchyManager4.isOnLockscreen = z;
                        mediaHierarchyManager4.updateUserVisibility();
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaHierarchyManager$setUpListenersAndCallbacks$7(MediaHierarchyManager mediaHierarchyManager, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaHierarchyManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaHierarchyManager$setUpListenersAndCallbacks$7(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaHierarchyManager$setUpListenersAndCallbacks$7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowIsQsBypassingShade = ((ShadeInteractorImpl) this.this$0.shadeInteractor).baseShadeInteractor.isQsBypassingShade();
            MediaHierarchyManager mediaHierarchyManager = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = mediaHierarchyManager;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowIsQsBypassingShade.collect(anonymousClass1, this) == coroutineSingletons) {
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
