package androidx.compose.runtime;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.SequenceBuilderIterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ComposePausableCompositionException$operationsSequence$1 extends RestrictedSuspendLambda implements Function2 {
    int I$0;
    int I$1;
    int I$2;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ComposePausableCompositionException this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposePausableCompositionException$operationsSequence$1(ComposePausableCompositionException composePausableCompositionException, Continuation continuation) {
        super(continuation);
        this.this$0 = composePausableCompositionException;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ComposePausableCompositionException$operationsSequence$1 composePausableCompositionException$operationsSequence$1 = new ComposePausableCompositionException$operationsSequence$1(this.this$0, continuation);
        composePausableCompositionException$operationsSequence$1.L$0 = obj;
        return composePausableCompositionException$operationsSequence$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ComposePausableCompositionException$operationsSequence$1) create((SequenceBuilderIterator) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SequenceBuilderIterator sequenceBuilderIterator;
        int i;
        int i2;
        int i3;
        String strM;
        int i4;
        int i5;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i6 = this.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            sequenceBuilderIterator = (SequenceBuilderIterator) this.L$0;
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$2;
            i2 = this.I$1;
            i3 = this.I$0;
            sequenceBuilderIterator = (SequenceBuilderIterator) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (i3 >= Math.min(this.this$0.lastOperation, this.this$0.operations._size)) {
            return Unit.INSTANCE;
        }
        int i7 = i3 + 1;
        int i8 = this.this$0.operations.get(i3);
        switch (i8) {
            case 0:
                strM = "up";
                break;
            case 1:
                strM = "down " + this.this$0.instances.get(i2);
                i2++;
                break;
            case 2:
                strM = "remove " + this.this$0.operations.get(i7) + ' ' + this.this$0.operations.get(i3 + 2);
                i7 = i3 + 3;
                break;
            case 3:
                strM = "move " + this.this$0.operations.get(i7) + ' ' + this.this$0.operations.get(i3 + 2) + ' ' + this.this$0.operations.get(i3 + 3);
                i7 = i3 + 4;
                break;
            case 4:
                strM = "clear";
                break;
            case 5:
                i4 = i3 + 2;
                i5 = i2 + 1;
                strM = "insertBottomUp " + this.this$0.operations.get(i7) + ' ' + this.this$0.instances.get(i2);
                i7 = i4;
                i2 = i5;
                break;
            case 6:
                i4 = i3 + 2;
                i5 = i2 + 1;
                strM = "insertTopDown " + this.this$0.operations.get(i7) + ' ' + this.this$0.instances.get(i2);
                i7 = i4;
                i2 = i5;
                break;
            case 7:
                int i9 = i2 + 1;
                Object obj2 = this.this$0.instances.get(i2);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, obj2);
                i2 += 2;
                strM = "apply " + ((Function2) obj2) + ' ' + this.this$0.instances.get(i9);
                break;
            case 8:
                strM = "reuse " + this.this$0.reused.get(i);
                i++;
                break;
            default:
                strM = SubMenuBuilder$$ExternalSyntheticOutline0.m(i8, "unknown op: ");
                break;
        }
        this.L$0 = sequenceBuilderIterator;
        this.I$0 = i7;
        this.I$1 = i2;
        this.I$2 = i;
        this.label = 1;
        sequenceBuilderIterator.yield(i3 + ": " + strM, this);
        return coroutineSingletons;
    }
}
