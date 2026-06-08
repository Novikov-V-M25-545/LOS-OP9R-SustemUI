package androidx.compose.foundation.text;

import androidx.collection.MutableObjectList;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class TextLinkScope$LinksComposables$1$3$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ LinkStateInteractionSourceObserver $linkStateObserver;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextLinkScope$LinksComposables$1$3$1(LinkStateInteractionSourceObserver linkStateInteractionSourceObserver, Continuation continuation) {
        super(2, continuation);
        this.$linkStateObserver = linkStateInteractionSourceObserver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TextLinkScope$LinksComposables$1$3$1(this.$linkStateObserver, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextLinkScope$LinksComposables$1$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        LinkStateInteractionSourceObserver linkStateInteractionSourceObserver = this.$linkStateObserver;
        this.label = 1;
        linkStateInteractionSourceObserver.getClass();
        MutableObjectList mutableObjectList = new MutableObjectList();
        SharedFlowImpl sharedFlowImpl = ((MutableInteractionSourceImpl) linkStateInteractionSourceObserver.interactionSource).interactions;
        LinkStateInteractionSourceObserver$collectInteractionsForLinks$2 linkStateInteractionSourceObserver$collectInteractionsForLinks$2 = new LinkStateInteractionSourceObserver$collectInteractionsForLinks$2();
        linkStateInteractionSourceObserver$collectInteractionsForLinks$2.$interactions = mutableObjectList;
        linkStateInteractionSourceObserver$collectInteractionsForLinks$2.this$0 = linkStateInteractionSourceObserver;
        VarHandle.storeStoreFence();
        sharedFlowImpl.collect(linkStateInteractionSourceObserver$collectInteractionsForLinks$2, this);
        return coroutineSingletons;
    }
}
