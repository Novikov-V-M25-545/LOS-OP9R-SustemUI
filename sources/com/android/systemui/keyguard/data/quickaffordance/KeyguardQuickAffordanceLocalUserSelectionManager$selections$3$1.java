package com.android.systemui.keyguard.data.quickaffordance;

import android.content.SharedPreferences;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ KeyguardQuickAffordanceLocalUserSelectionManager this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ SharedPreferences.OnSharedPreferenceChangeListener $listener;
        public /* synthetic */ KeyguardQuickAffordanceLocalUserSelectionManager this$0;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            this.this$0.sharedPrefs.unregisterOnSharedPreferenceChangeListener(this.$listener);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1(KeyguardQuickAffordanceLocalUserSelectionManager keyguardQuickAffordanceLocalUserSelectionManager, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardQuickAffordanceLocalUserSelectionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1 keyguardQuickAffordanceLocalUserSelectionManager$selections$3$1 = new KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1(this.this$0, continuation);
        keyguardQuickAffordanceLocalUserSelectionManager$selections$3$1.L$0 = obj;
        return keyguardQuickAffordanceLocalUserSelectionManager$selections$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0086, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r8, r7) == r1) goto L15;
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
            if (r2 == 0) goto L28
            if (r2 == r4) goto L20
            if (r2 != r3) goto L18
            java.lang.Object r7 = r7.L$1
            android.content.SharedPreferences$OnSharedPreferenceChangeListener r7 = (android.content.SharedPreferences.OnSharedPreferenceChangeListener) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L89
        L18:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L20:
            java.lang.Object r2 = r7.L$1
            android.content.SharedPreferences$OnSharedPreferenceChangeListener r2 = (android.content.SharedPreferences.OnSharedPreferenceChangeListener) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6d
        L28:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager r8 = r7.this$0
            com.android.systemui.settings.UserFileManager r2 = r8.userFileManager
            com.android.systemui.settings.UserTracker r5 = r8.userTracker
            com.android.systemui.settings.UserTrackerImpl r5 = (com.android.systemui.settings.UserTrackerImpl) r5
            int r5 = r5.getUserId()
            com.android.systemui.settings.UserFileManagerImpl r2 = (com.android.systemui.settings.UserFileManagerImpl) r2
            java.lang.String r6 = "quick_affordance_selections"
            android.content.SharedPreferences r2 = r2.getSharedPreferences$1(r5, r6)
            r8.sharedPrefs = r2
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1$listener$1 r2 = new com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1$listener$1
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager r8 = r7.this$0
            r2.<init>()
            r2.$$this$conflatedCallbackFlow = r0
            r2.this$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            android.content.SharedPreferences r8 = r8.sharedPrefs
            r8.registerOnSharedPreferenceChangeListener(r2)
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager r8 = r7.this$0
            java.util.Map r8 = r8.getSelections()
            r7.L$0 = r0
            r7.L$1 = r2
            r7.label = r4
            r4 = r0
            kotlinx.coroutines.channels.ProducerCoroutine r4 = (kotlinx.coroutines.channels.ProducerCoroutine) r4
            kotlinx.coroutines.channels.BufferedChannel r4 = r4._channel
            java.lang.Object r8 = r4.send(r8, r7)
            if (r8 != r1) goto L6d
            goto L88
        L6d:
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1$1 r8 = new com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1$1
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager r4 = r7.this$0
            r8.<init>()
            r8.this$0 = r4
            r8.$listener = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r2 = 0
            r7.L$0 = r2
            r7.L$1 = r2
            r7.label = r3
            java.lang.Object r7 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r8, r7)
            if (r7 != r1) goto L89
        L88:
            return r1
        L89:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
