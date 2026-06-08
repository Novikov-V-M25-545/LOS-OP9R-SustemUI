package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class TextContextMenuToolbarHandlerNode$show$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ TextContextMenuProvider $provider;
    Object L$0;
    int label;
    final /* synthetic */ TextContextMenuToolbarHandlerNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextContextMenuToolbarHandlerNode$show$1(TextContextMenuToolbarHandlerNode textContextMenuToolbarHandlerNode, TextContextMenuProvider textContextMenuProvider, Continuation continuation) {
        super(2, continuation);
        this.this$0 = textContextMenuToolbarHandlerNode;
        this.$provider = textContextMenuProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TextContextMenuToolbarHandlerNode$show$1(this.this$0, this.$provider, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextContextMenuToolbarHandlerNode$show$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x005b, code lost:
    
        if (r7.invoke(r6) == r0) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L30
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L26
            if (r1 == r3) goto L22
            if (r1 == r2) goto L1a
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            java.lang.Object r6 = r6.L$0
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L73
        L22:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5e
        L26:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L2a
            goto L4f
        L2a:
            r7 = move-exception
            goto L61
        L2c:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L2a
            goto L42
        L30:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode r7 = r6.this$0     // Catch: java.lang.Throwable -> L2a
            kotlin.jvm.functions.Function1 r7 = r7.onShow     // Catch: java.lang.Throwable -> L2a
            if (r7 == 0) goto L42
            r6.label = r5     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r7 = r7.invoke(r6)     // Catch: java.lang.Throwable -> L2a
            if (r7 != r0) goto L42
            goto L71
        L42:
            androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider r7 = r6.$provider     // Catch: java.lang.Throwable -> L2a
            androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode r1 = r6.this$0     // Catch: java.lang.Throwable -> L2a
            r6.label = r4     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r7 = r7.showTextContextMenu(r1, r6)     // Catch: java.lang.Throwable -> L2a
            if (r7 != r0) goto L4f
            goto L71
        L4f:
            androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode r7 = r6.this$0
            kotlin.jvm.functions.Function1 r7 = r7.onHide
            if (r7 == 0) goto L5e
            r6.label = r3
            java.lang.Object r6 = r7.invoke(r6)
            if (r6 != r0) goto L5e
            goto L71
        L5e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L61:
            androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode r1 = r6.this$0
            kotlin.jvm.functions.Function1 r1 = r1.onHide
            if (r1 == 0) goto L74
            r6.L$0 = r7
            r6.label = r2
            java.lang.Object r6 = r1.invoke(r6)
            if (r6 != r0) goto L72
        L71:
            return r0
        L72:
            r6 = r7
        L73:
            r7 = r6
        L74:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode$show$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
