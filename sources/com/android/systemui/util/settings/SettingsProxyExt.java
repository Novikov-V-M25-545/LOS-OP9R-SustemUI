package com.android.systemui.util.settings;

import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SettingsProxyExt {

    /* JADX INFO: renamed from: com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String[] $names;
        final /* synthetic */ UserSettingsProxy $this_observerFlow;
        final /* synthetic */ int $userId;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String[] strArr, UserSettingsProxy userSettingsProxy, int i, Continuation continuation) {
            super(2, continuation);
            this.$names = strArr;
            this.$this_observerFlow = userSettingsProxy;
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$names, this.$this_observerFlow, this.$userId, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0096, code lost:
        
            if (r3 != r1) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0099, code lost:
        
            if (r15 != r1) goto L20;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x009b  */
        /* JADX WARN: Type inference failed for: r12v2 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = r14.L$0
                kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r14.label
                kotlin.Unit r3 = kotlin.Unit.INSTANCE
                r4 = 2
                r5 = 0
                r6 = 1
                if (r2 == 0) goto L43
                if (r2 == r6) goto L23
                if (r2 != r4) goto L1b
                java.lang.Object r14 = r14.L$1
                com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$observer$1 r14 = (com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$observer$1) r14
                kotlin.ResultKt.throwOnFailure(r15)
                return r3
            L1b:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L23:
                int r2 = r14.I$3
                int r7 = r14.I$2
                int r8 = r14.I$1
                int r9 = r14.I$0
                java.lang.Object r10 = r14.L$5
                java.lang.String r10 = (java.lang.String) r10
                java.lang.Object r10 = r14.L$4
                java.lang.String r10 = (java.lang.String) r10
                java.lang.Object r10 = r14.L$3
                com.android.systemui.util.settings.UserSettingsProxy r10 = (com.android.systemui.util.settings.UserSettingsProxy) r10
                java.lang.Object r11 = r14.L$2
                java.lang.String[] r11 = (java.lang.String[]) r11
                java.lang.Object r12 = r14.L$1
                com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$observer$1 r12 = (com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$observer$1) r12
                kotlin.ResultKt.throwOnFailure(r15)
                goto L99
            L43:
                kotlin.ResultKt.throwOnFailure(r15)
                com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$observer$1 r15 = new com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$observer$1
                r15.<init>()
                java.lang.String[] r2 = r14.$names
                com.android.systemui.util.settings.UserSettingsProxy r7 = r14.$this_observerFlow
                int r8 = r14.$userId
                int r9 = r2.length
                r12 = r15
                r11 = r2
                r10 = r7
                r2 = r9
                r7 = r5
                r9 = r8
                r8 = r7
            L59:
                r15 = 0
                if (r7 >= r2) goto L9b
                r13 = r11[r7]
                r14.L$0 = r0
                r14.L$1 = r12
                r14.L$2 = r11
                r14.L$3 = r10
                r14.L$4 = r15
                r14.L$5 = r15
                r14.I$0 = r9
                r14.I$1 = r8
                r14.I$2 = r7
                r14.I$3 = r2
                r14.I$4 = r5
                r14.label = r6
                r10.getClass()
                com.android.systemui.util.settings.UserSettingsProxy$$ExternalSyntheticLambda0 r15 = new com.android.systemui.util.settings.UserSettingsProxy$$ExternalSyntheticLambda0
                r15.<init>()
                r15.f$0 = r10
                r15.f$1 = r13
                r15.f$2 = r12
                r15.f$3 = r9
                java.lang.invoke.VarHandle.storeStoreFence()
                java.lang.String r13 = "registerContentObserverForUser-A"
                java.lang.Object r15 = com.android.systemui.util.settings.SettingsProxy.executeOnSettingsScopeDispatcher$suspendImpl(r10, r13, r15, r14)
                kotlin.coroutines.intrinsics.CoroutineSingletons r13 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                if (r15 != r13) goto L95
                goto L96
            L95:
                r15 = r3
            L96:
                if (r15 != r1) goto L99
                goto Lbd
            L99:
                int r7 = r7 + r6
                goto L59
            L9b:
                com.android.systemui.util.settings.UserSettingsProxy r2 = r14.$this_observerFlow
                com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$$ExternalSyntheticLambda0 r6 = new com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$$ExternalSyntheticLambda0
                r6.<init>(r5)
                r6.f$0 = r2
                r6.f$1 = r12
                java.lang.invoke.VarHandle.storeStoreFence()
                r14.L$0 = r15
                r14.L$1 = r15
                r14.L$2 = r15
                r14.L$3 = r15
                r14.L$4 = r15
                r14.L$5 = r15
                r14.label = r4
                java.lang.Object r14 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r6, r14)
                if (r14 != r1) goto Lbe
            Lbd:
                return r1
            Lbe:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.settings.SettingsProxyExt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.util.settings.SettingsProxyExt$observerFlow$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String[] $names;
        final /* synthetic */ SettingsProxy $this_observerFlow;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String[] strArr, SettingsProxy settingsProxy, Continuation continuation) {
            super(2, continuation);
            this.$names = strArr;
            this.$this_observerFlow = settingsProxy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$names, this.$this_observerFlow, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x008d, code lost:
        
            if (r3 != r1) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0090, code lost:
        
            if (r14 != r1) goto L20;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0092  */
        /* JADX WARN: Type inference failed for: r11v2 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = r13.L$0
                kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r13.label
                kotlin.Unit r3 = kotlin.Unit.INSTANCE
                r4 = 2
                r5 = 0
                r6 = 1
                if (r2 == 0) goto L41
                if (r2 == r6) goto L23
                if (r2 != r4) goto L1b
                java.lang.Object r13 = r13.L$1
                com.android.systemui.util.settings.SettingsProxyExt$observerFlow$2$observer$1 r13 = (com.android.systemui.util.settings.SettingsProxyExt$observerFlow$2$observer$1) r13
                kotlin.ResultKt.throwOnFailure(r14)
                return r3
            L1b:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L23:
                int r2 = r13.I$2
                int r7 = r13.I$1
                int r8 = r13.I$0
                java.lang.Object r9 = r13.L$5
                java.lang.String r9 = (java.lang.String) r9
                java.lang.Object r9 = r13.L$4
                java.lang.String r9 = (java.lang.String) r9
                java.lang.Object r9 = r13.L$3
                com.android.systemui.util.settings.SettingsProxy r9 = (com.android.systemui.util.settings.SettingsProxy) r9
                java.lang.Object r10 = r13.L$2
                java.lang.String[] r10 = (java.lang.String[]) r10
                java.lang.Object r11 = r13.L$1
                com.android.systemui.util.settings.SettingsProxyExt$observerFlow$2$observer$1 r11 = (com.android.systemui.util.settings.SettingsProxyExt$observerFlow$2$observer$1) r11
                kotlin.ResultKt.throwOnFailure(r14)
                goto L90
            L41:
                kotlin.ResultKt.throwOnFailure(r14)
                com.android.systemui.util.settings.SettingsProxyExt$observerFlow$2$observer$1 r14 = new com.android.systemui.util.settings.SettingsProxyExt$observerFlow$2$observer$1
                r14.<init>()
                java.lang.String[] r2 = r13.$names
                com.android.systemui.util.settings.SettingsProxy r7 = r13.$this_observerFlow
                int r8 = r2.length
                r11 = r14
                r10 = r2
                r9 = r7
                r2 = r8
                r7 = r5
                r8 = r7
            L54:
                r14 = 0
                if (r7 >= r2) goto L92
                r12 = r10[r7]
                r13.L$0 = r0
                r13.L$1 = r11
                r13.L$2 = r10
                r13.L$3 = r9
                r13.L$4 = r14
                r13.L$5 = r14
                r13.I$0 = r8
                r13.I$1 = r7
                r13.I$2 = r2
                r13.I$3 = r5
                r13.label = r6
                r9.getClass()
                com.android.systemui.util.settings.SettingsProxy$$ExternalSyntheticLambda1 r14 = new com.android.systemui.util.settings.SettingsProxy$$ExternalSyntheticLambda1
                r14.<init>()
                r14.f$0 = r9
                r14.f$1 = r12
                r14.f$2 = r11
                java.lang.invoke.VarHandle.storeStoreFence()
                java.lang.String r12 = "registerContentObserver-A"
                java.lang.Object r14 = com.android.systemui.util.settings.SettingsProxy.executeOnSettingsScopeDispatcher$suspendImpl(r9, r12, r14, r13)
                kotlin.coroutines.intrinsics.CoroutineSingletons r12 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                if (r14 != r12) goto L8c
                goto L8d
            L8c:
                r14 = r3
            L8d:
                if (r14 != r1) goto L90
                goto Lb4
            L90:
                int r7 = r7 + r6
                goto L54
            L92:
                com.android.systemui.util.settings.SettingsProxy r2 = r13.$this_observerFlow
                com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$$ExternalSyntheticLambda0 r5 = new com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$$ExternalSyntheticLambda0
                r5.<init>(r6)
                r5.f$0 = r2
                r5.f$1 = r11
                java.lang.invoke.VarHandle.storeStoreFence()
                r13.L$0 = r14
                r13.L$1 = r14
                r13.L$2 = r14
                r13.L$3 = r14
                r13.L$4 = r14
                r13.L$5 = r14
                r13.label = r4
                java.lang.Object r13 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r5, r13)
                if (r13 != r1) goto Lb5
            Lb4:
                return r1
            Lb5:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.settings.SettingsProxyExt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static Flow observerFlow(UserSettingsProxy userSettingsProxy, int i, String... strArr) {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(strArr, userSettingsProxy, i, null));
    }

    public static Flow observerFlow(SettingsProxy settingsProxy, String... strArr) {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass2(strArr, settingsProxy, null));
    }
}
