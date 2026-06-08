package com.android.systemui.statusbar.notification.row;

import android.graphics.drawable.Icon;
import android.util.Size;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class BigPictureIconManager$startFreeImageJob$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Size $drawableSize;
    final /* synthetic */ Icon $icon;
    Object L$0;
    int label;
    final /* synthetic */ BigPictureIconManager this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.BigPictureIconManager$startFreeImageJob$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Pair $drawableAndState;
        int label;
        final /* synthetic */ BigPictureIconManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BigPictureIconManager bigPictureIconManager, Pair pair, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bigPictureIconManager;
            this.$drawableAndState = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$drawableAndState, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BigPictureIconManager.access$applyDrawableAndState(this.this$0, this.$drawableAndState);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BigPictureIconManager$startFreeImageJob$1(BigPictureIconManager bigPictureIconManager, Icon icon, Size size, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bigPictureIconManager;
        this.$icon = icon;
        this.$drawableSize = size;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BigPictureIconManager$startFreeImageJob$1(this.this$0, this.$icon, this.$drawableSize, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BigPictureIconManager$startFreeImageJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r3, r4, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r0 = r6.L$0
            kotlin.Pair r0 = (kotlin.Pair) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L50
        L14:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1c:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L2e
        L20:
            kotlin.ResultKt.throwOnFailure(r7)
            r6.label = r3
            r3 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r3, r6)
            if (r7 != r0) goto L2e
            goto L4f
        L2e:
            com.android.systemui.statusbar.notification.row.BigPictureIconManager r7 = r6.this$0
            android.graphics.drawable.Icon r1 = r6.$icon
            android.util.Size r3 = r6.$drawableSize
            r7.getClass()
            kotlin.Pair r7 = com.android.systemui.statusbar.notification.row.BigPictureIconManager.createPlaceHolder(r1, r3)
            com.android.systemui.statusbar.notification.row.BigPictureIconManager r1 = r6.this$0
            kotlinx.coroutines.CoroutineDispatcher r3 = r1.mainDispatcher
            com.android.systemui.statusbar.notification.row.BigPictureIconManager$startFreeImageJob$1$1 r4 = new com.android.systemui.statusbar.notification.row.BigPictureIconManager$startFreeImageJob$1$1
            r5 = 0
            r4.<init>(r1, r7, r5)
            r6.L$0 = r5
            r6.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r3, r4, r6)
            if (r7 != r0) goto L50
        L4f:
            return r0
        L50:
            com.android.systemui.statusbar.notification.row.BigPictureIconManager r6 = r6.this$0
            r6.getClass()
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.BigPictureIconManager$startFreeImageJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
