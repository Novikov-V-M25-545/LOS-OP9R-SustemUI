package androidx.compose.foundation;

import androidx.compose.foundation.DefaultDebugIndication;
import androidx.compose.foundation.interaction.FocusInteraction$Focus;
import androidx.compose.foundation.interaction.FocusInteraction$Unfocus;
import androidx.compose.foundation.interaction.HoverInteraction$Enter;
import androidx.compose.foundation.interaction.HoverInteraction$Exit;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction$Cancel;
import androidx.compose.foundation.interaction.PressInteraction$Press;
import androidx.compose.foundation.interaction.PressInteraction$Release;
import androidx.compose.ui.node.DrawModifierNodeKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ DefaultDebugIndication.DefaultDebugIndicationInstance this$0;

    /* JADX INFO: renamed from: androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ Ref$IntRef $focusCount;
        public /* synthetic */ Ref$IntRef $hoverCount;
        public /* synthetic */ Ref$IntRef $pressCount;
        public /* synthetic */ DefaultDebugIndication.DefaultDebugIndicationInstance this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Interaction interaction = (Interaction) obj;
            Ref$IntRef ref$IntRef = this.$focusCount;
            Ref$IntRef ref$IntRef2 = this.$hoverCount;
            Ref$IntRef ref$IntRef3 = this.$pressCount;
            boolean z = true;
            if (interaction instanceof PressInteraction$Press) {
                ref$IntRef3.element++;
            } else if ((interaction instanceof PressInteraction$Release) || (interaction instanceof PressInteraction$Cancel)) {
                ref$IntRef3.element--;
            } else if (interaction instanceof HoverInteraction$Enter) {
                ref$IntRef2.element++;
            } else if (interaction instanceof HoverInteraction$Exit) {
                ref$IntRef2.element--;
            } else if (interaction instanceof FocusInteraction$Focus) {
                ref$IntRef.element++;
            } else if (interaction instanceof FocusInteraction$Unfocus) {
                ref$IntRef.element--;
            }
            int i = ref$IntRef3.element;
            boolean z2 = false;
            boolean z3 = i > 0;
            boolean z4 = ref$IntRef2.element > 0;
            boolean z5 = ref$IntRef.element > 0;
            DefaultDebugIndication.DefaultDebugIndicationInstance defaultDebugIndicationInstance = this.this$0;
            if (defaultDebugIndicationInstance.isPressed != z3) {
                defaultDebugIndicationInstance.isPressed = z3;
                z2 = true;
            }
            if (defaultDebugIndicationInstance.isHovered != z4) {
                defaultDebugIndicationInstance.isHovered = z4;
                z2 = true;
            }
            if (defaultDebugIndicationInstance.isFocused != z5) {
                defaultDebugIndicationInstance.isFocused = z5;
            } else {
                z = z2;
            }
            if (z) {
                DrawModifierNodeKt.invalidateDraw(defaultDebugIndicationInstance);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1(DefaultDebugIndication.DefaultDebugIndicationInstance defaultDebugIndicationInstance, Continuation continuation) {
        super(2, continuation);
        this.this$0 = defaultDebugIndicationInstance;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        Ref$IntRef ref$IntRef3 = new Ref$IntRef();
        DefaultDebugIndication.DefaultDebugIndicationInstance defaultDebugIndicationInstance = this.this$0;
        SharedFlowImpl sharedFlowImpl = ((MutableInteractionSourceImpl) defaultDebugIndicationInstance.interactionSource).interactions;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$pressCount = ref$IntRef;
        anonymousClass1.$hoverCount = ref$IntRef2;
        anonymousClass1.$focusCount = ref$IntRef3;
        anonymousClass1.this$0 = defaultDebugIndicationInstance;
        VarHandle.storeStoreFence();
        this.label = 1;
        sharedFlowImpl.collect(anonymousClass1, this);
        return coroutineSingletons;
    }
}
