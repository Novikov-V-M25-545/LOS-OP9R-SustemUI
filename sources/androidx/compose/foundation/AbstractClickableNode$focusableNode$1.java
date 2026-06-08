package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class AbstractClickableNode$focusableNode$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void invoke(boolean r19) {
        /*
            r18 = this;
            r0 = r18
            java.lang.Object r0 = r0.receiver
            androidx.compose.foundation.AbstractClickableNode r0 = (androidx.compose.foundation.AbstractClickableNode) r0
            androidx.collection.MutableLongObjectMap r1 = r0.currentKeyPressInteractions
            if (r19 == 0) goto Le
            r0.initializeIndicationAndInteractionSourceIfNeeded()
            return
        Le:
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r0.interactionSource
            r3 = 0
            if (r2 == 0) goto L71
            java.lang.Object[] r2 = r1.values
            long[] r4 = r1.metadata
            int r5 = r4.length
            int r5 = r5 + (-2)
            r6 = 3
            if (r5 < 0) goto L61
            r8 = 0
        L1e:
            r9 = r4[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L5c
            int r11 = r8 - r5
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = 0
        L38:
            if (r13 >= r11) goto L5a
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L56
            int r14 = r8 << 3
            int r14 = r14 + r13
            r14 = r2[r14]
            androidx.compose.foundation.interaction.PressInteraction$Press r14 = (androidx.compose.foundation.interaction.PressInteraction$Press) r14
            kotlinx.coroutines.CoroutineScope r15 = r0.getCoroutineScope()
            androidx.compose.foundation.AbstractClickableNode$onFocusChange$1$1 r7 = new androidx.compose.foundation.AbstractClickableNode$onFocusChange$1$1
            r7.<init>(r0, r14, r3)
            kotlinx.coroutines.BuildersKt.launch$default(r15, r3, r3, r7, r6)
        L56:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L38
        L5a:
            if (r11 != r12) goto L61
        L5c:
            if (r8 == r5) goto L61
            int r8 = r8 + 1
            goto L1e
        L61:
            androidx.compose.foundation.interaction.PressInteraction$Press r2 = r0.indirectTouchPressInteraction
            if (r2 == 0) goto L71
            kotlinx.coroutines.CoroutineScope r4 = r0.getCoroutineScope()
            androidx.compose.foundation.AbstractClickableNode$onFocusChange$2$1 r5 = new androidx.compose.foundation.AbstractClickableNode$onFocusChange$2$1
            r5.<init>(r0, r2, r3)
            kotlinx.coroutines.BuildersKt.launch$default(r4, r3, r3, r5, r6)
        L71:
            r1.clear()
            r0.indirectTouchPressInteraction = r3
            r0.onCancelKeyInput()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AbstractClickableNode$focusableNode$1.invoke(boolean):void");
    }
}
