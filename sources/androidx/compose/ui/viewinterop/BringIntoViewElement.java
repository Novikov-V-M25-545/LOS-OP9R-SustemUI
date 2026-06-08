package androidx.compose.ui.viewinterop;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.relocation.BringIntoViewModifierNodeKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BringIntoViewElement extends ModifierNodeElement {
    public Function1 onRequesterReady;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        Function1 function1 = this.onRequesterReady;
        final BringIntoViewNode bringIntoViewNode = new BringIntoViewNode();
        bringIntoViewNode.onRequesterReady = function1;
        bringIntoViewNode.requester = new Function1() { // from class: androidx.compose.ui.viewinterop.BringIntoViewNode$requester$1

            /* JADX INFO: renamed from: androidx.compose.ui.viewinterop.BringIntoViewNode$requester$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass1 extends SuspendLambda implements Function2 {
                final /* synthetic */ Rect $rect;
                int label;
                final /* synthetic */ BringIntoViewNode this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(BringIntoViewNode bringIntoViewNode, Rect rect, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = bringIntoViewNode;
                    this.$rect = rect;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass1(this.this$0, this.$rect, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        BringIntoViewNode bringIntoViewNode = this.this$0;
                        final Rect rect = this.$rect;
                        Function0 function0 = new Function0() { // from class: androidx.compose.ui.viewinterop.BringIntoViewNode.requester.1.1.1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return rect;
                            }
                        };
                        this.label = 1;
                        if (BringIntoViewModifierNodeKt.bringIntoView(bringIntoViewNode, function0, this) == coroutineSingletons) {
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

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Rect rect = (Rect) obj;
                BringIntoViewNode bringIntoViewNode2 = bringIntoViewNode;
                if (bringIntoViewNode2.isAttached) {
                    BuildersKt.launch$default(bringIntoViewNode2.getCoroutineScope(), null, null, new AnonymousClass1(bringIntoViewNode, rect, null), 3);
                }
                return Unit.INSTANCE;
            }
        };
        VarHandle.storeStoreFence();
        return bringIntoViewNode;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof BringIntoViewElement) && this.onRequesterReady == ((BringIntoViewElement) obj).onRequesterReady;
        }
        return true;
    }

    public final int hashCode() {
        return this.onRequesterReady.hashCode();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        BringIntoViewNode bringIntoViewNode = (BringIntoViewNode) node;
        Function1 function1 = this.onRequesterReady;
        bringIntoViewNode.onRequesterReady = function1;
        if (bringIntoViewNode.isAttached) {
            ((AndroidViewHolder$layoutNode$1$coreModifier$4) function1).invoke(bringIntoViewNode.requester);
        }
    }
}
