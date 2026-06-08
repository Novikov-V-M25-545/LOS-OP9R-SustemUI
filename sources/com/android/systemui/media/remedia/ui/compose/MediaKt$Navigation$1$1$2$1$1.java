package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MediaKt$Navigation$1$1$2$1$1 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ MediaKt$Navigation$1$1$sliderDragDelta$1$1 $sliderDragDelta;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaKt$Navigation$1$1$2$1$1(MediaKt$Navigation$1$1$sliderDragDelta$1$1 mediaKt$Navigation$1$1$sliderDragDelta$1$1, Continuation continuation) {
        super(continuation);
        this.$sliderDragDelta = mediaKt$Navigation$1$1$sliderDragDelta$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MediaKt$Navigation$1$1$2$1$1 mediaKt$Navigation$1$1$2$1$1 = new MediaKt$Navigation$1$1$2$1$1(this.$sliderDragDelta, continuation);
        mediaKt$Navigation$1$1$2$1$1.L$0 = obj;
        return mediaKt$Navigation$1$1$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((MediaKt$Navigation$1$1$2$1$1) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002e -> B:12:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.L$0
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r0 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r10.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L1e
            if (r2 != r4) goto L16
            java.lang.Object r2 = r10.L$1
            androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
            kotlin.ResultKt.throwOnFailure(r11)
            goto L31
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1e:
            kotlin.ResultKt.throwOnFailure(r11)
            r2 = r3
        L22:
            androidx.compose.ui.input.pointer.PointerEventPass r11 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
            r10.L$0 = r0
            r10.L$1 = r2
            r10.label = r4
            java.lang.Object r11 = r0.awaitPointerEvent(r11, r10)
            if (r11 != r1) goto L31
            return r1
        L31:
            androidx.compose.ui.input.pointer.PointerEvent r11 = (androidx.compose.ui.input.pointer.PointerEvent) r11
            int r5 = r11.type
            if (r5 != r4) goto L41
            java.util.List r11 = r11.changes
            java.lang.Object r11 = kotlin.collections.CollectionsKt.last(r11)
            r2 = r11
            androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
            goto L22
        L41:
            r6 = 3
            if (r5 != r6) goto L22
            java.util.List r11 = r11.changes
            java.lang.Object r11 = kotlin.collections.CollectionsKt.last(r11)
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
            long r5 = r11.id
            if (r2 == 0) goto L5d
            long r7 = r2.id
            androidx.compose.ui.input.pointer.PointerId r9 = new androidx.compose.ui.input.pointer.PointerId
            r9.<init>()
            r9.value = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            goto L5e
        L5d:
            r9 = r3
        L5e:
            if (r9 != 0) goto L61
            goto L22
        L61:
            long r7 = r9.value
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L68
            goto L22
        L68:
            com.android.systemui.media.remedia.ui.compose.MediaKt$Navigation$1$1$sliderDragDelta$1$1 r5 = r10.$sliderDragDelta
            long r6 = r11.position
            long r8 = r2.position
            long r6 = androidx.compose.ui.geometry.Offset.m383minusMKHz9U(r6, r8)
            r5.value = r6
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt$Navigation$1$1$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
