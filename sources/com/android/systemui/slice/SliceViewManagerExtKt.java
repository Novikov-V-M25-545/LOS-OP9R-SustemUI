package com.android.systemui.slice;

import android.net.Uri;
import androidx.slice.SliceViewManager;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SliceViewManagerExtKt {

    /* JADX INFO: renamed from: com.android.systemui.slice.SliceViewManagerExtKt$sliceForUri$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Uri $sliceUri;
        final /* synthetic */ SliceViewManager $this_sliceForUri;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SliceViewManager sliceViewManager, Uri uri, Continuation continuation) {
            super(2, continuation);
            this.$this_sliceForUri = sliceViewManager;
            this.$sliceUri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_sliceForUri, this.$sliceUri, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x007f, code lost:
        
            if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r6, r7) == r1) goto L15;
         */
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
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = r7.L$0
                kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r7.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L31
                if (r2 == r4) goto L25
                if (r2 != r3) goto L1d
                java.lang.Object r0 = r7.L$2
                androidx.slice.Slice r0 = (androidx.slice.Slice) r0
                java.lang.Object r7 = r7.L$1
                androidx.slice.SliceViewManager$SliceCallback r7 = (androidx.slice.SliceViewManager.SliceCallback) r7
                kotlin.ResultKt.throwOnFailure(r8)
                goto L82
            L1d:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L25:
                java.lang.Object r2 = r7.L$2
                androidx.slice.Slice r2 = (androidx.slice.Slice) r2
                java.lang.Object r2 = r7.L$1
                androidx.slice.SliceViewManager$SliceCallback r2 = (androidx.slice.SliceViewManager.SliceCallback) r2
                kotlin.ResultKt.throwOnFailure(r8)
                goto L5a
            L31:
                kotlin.ResultKt.throwOnFailure(r8)
                com.android.systemui.slice.SliceViewManagerExtKt$sliceForUri$1$callback$1 r2 = new com.android.systemui.slice.SliceViewManagerExtKt$sliceForUri$1$callback$1
                r2.<init>()
                r2.$$this$conflatedCallbackFlow = r0
                java.lang.invoke.VarHandle.storeStoreFence()
                androidx.slice.SliceViewManager r8 = r7.$this_sliceForUri
                android.net.Uri r6 = r7.$sliceUri
                androidx.slice.Slice r8 = r8.bindSlice(r6)
                r7.L$0 = r0
                r7.L$1 = r2
                r7.L$2 = r5
                r7.label = r4
                r4 = r0
                kotlinx.coroutines.channels.ProducerCoroutine r4 = (kotlinx.coroutines.channels.ProducerCoroutine) r4
                kotlinx.coroutines.channels.BufferedChannel r4 = r4._channel
                java.lang.Object r8 = r4.send(r8, r7)
                if (r8 != r1) goto L5a
                goto L81
            L5a:
                androidx.slice.SliceViewManager r8 = r7.$this_sliceForUri
                android.net.Uri r4 = r7.$sliceUri
                r8.registerSliceCallback(r4, r2)
                androidx.slice.SliceViewManager r8 = r7.$this_sliceForUri
                android.net.Uri r4 = r7.$sliceUri
                com.android.systemui.slice.SliceViewManagerExtKt$sliceForUri$1$$ExternalSyntheticLambda0 r6 = new com.android.systemui.slice.SliceViewManagerExtKt$sliceForUri$1$$ExternalSyntheticLambda0
                r6.<init>()
                r6.f$0 = r8
                r6.f$1 = r4
                r6.f$2 = r2
                java.lang.invoke.VarHandle.storeStoreFence()
                r7.L$0 = r5
                r7.L$1 = r5
                r7.L$2 = r5
                r7.label = r3
                java.lang.Object r7 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r6, r7)
                if (r7 != r1) goto L82
            L81:
                return r1
            L82:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.slice.SliceViewManagerExtKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final Flow sliceForUri(SliceViewManager sliceViewManager, Uri uri) {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(sliceViewManager, uri, null));
    }
}
