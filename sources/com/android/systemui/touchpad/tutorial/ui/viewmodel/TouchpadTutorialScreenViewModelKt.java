package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import androidx.compose.foundation.gestures.MouseWheelScrollingLogic$$ExternalSyntheticOutline0;
import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState;
import com.android.systemui.touchpad.tutorial.ui.gesture.GestureState;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TouchpadTutorialScreenViewModelKt {

    /* JADX INFO: renamed from: com.android.systemui.touchpad.tutorial.ui.viewmodel.TouchpadTutorialScreenViewModelKt$mapToTutorialState$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $this_mapToTutorialState;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.touchpad.tutorial.ui.viewmodel.TouchpadTutorialScreenViewModelKt$mapToTutorialState$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C04621 implements FlowCollector {
            public /* synthetic */ FlowCollector $$this$flow;
            public /* synthetic */ Ref$ObjectRef $lastState;

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object finished;
                Pair pair = (Pair) obj;
                GestureState gestureState = (GestureState) pair.component1();
                TutorialAnimationProperties tutorialAnimationProperties = (TutorialAnimationProperties) pair.component2();
                Ref$ObjectRef ref$ObjectRef = this.$lastState;
                TutorialActionState tutorialActionState = (TutorialActionState) ref$ObjectRef.element;
                if (Intrinsics.areEqual(gestureState, GestureState.NotStarted.INSTANCE)) {
                    finished = TutorialActionState.NotStarted.INSTANCE;
                } else if (gestureState instanceof GestureState.InProgress) {
                    float f = ((GestureState.InProgress) gestureState).progress;
                    String str = tutorialAnimationProperties.progressStartMarker;
                    String str2 = tutorialAnimationProperties.progressEndMarker;
                    TutorialActionState.InProgress inProgress = new TutorialActionState.InProgress();
                    inProgress.progress = f;
                    inProgress.startMarker = str;
                    inProgress.endMarker = str2;
                    VarHandle.storeStoreFence();
                    if ((tutorialActionState instanceof TutorialActionState.InProgressAfterError) || (tutorialActionState instanceof TutorialActionState.Error)) {
                        TutorialActionState.InProgressAfterError inProgressAfterError = new TutorialActionState.InProgressAfterError();
                        inProgressAfterError.inProgress = inProgress;
                        VarHandle.storeStoreFence();
                        finished = inProgressAfterError;
                    } else {
                        finished = inProgress;
                    }
                } else if (gestureState instanceof GestureState.Finished) {
                    finished = new TutorialActionState.Finished(tutorialAnimationProperties.successAnimation);
                } else {
                    if (!Intrinsics.areEqual(gestureState, GestureState.Error.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    finished = TutorialActionState.Error.INSTANCE;
                }
                ref$ObjectRef.element = finished;
                Object objEmit = this.$$this$flow.emit(finished, continuation);
                return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Continuation continuation, Flow flow) {
            super(2, continuation);
            this.$this_mapToTutorialState = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation, this.$this_mapToTutorialState);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Ref$ObjectRef ref$ObjectRefM = MouseWheelScrollingLogic$$ExternalSyntheticOutline0.m(obj);
                ref$ObjectRefM.element = TutorialActionState.NotStarted.INSTANCE;
                Flow flow = this.$this_mapToTutorialState;
                C04621 c04621 = new C04621();
                c04621.$lastState = ref$ObjectRefM;
                c04621.$$this$flow = flowCollector;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (flow.collect(c04621, this) == coroutineSingletons) {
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

    public static final SafeFlow mapToTutorialState(Flow flow) {
        return FlowKt.flow(new AnonymousClass1(null, flow));
    }
}
