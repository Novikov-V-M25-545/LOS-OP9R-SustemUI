package com.android.settingslib.wifi;

import android.content.Context;
import android.content.Intent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class WifiUtils$Companion$checkWepAllowed$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $dialogWindowType;
    final /* synthetic */ Function0 $onAllowed;
    final /* synthetic */ Function1 $onStartActivity;
    final /* synthetic */ String $ssid;
    Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: renamed from: com.android.settingslib.wifi.WifiUtils$Companion$checkWepAllowed$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0 $onAllowed;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.$onAllowed = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$onAllowed, continuation);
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
            this.$onAllowed.invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.wifi.WifiUtils$Companion$checkWepAllowed$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Intent $intent;
        final /* synthetic */ Function1 $onStartActivity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1 function1, Intent intent, Continuation continuation) {
            super(2, continuation);
            this.$onStartActivity = function1;
            this.$intent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$onStartActivity, this.$intent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$onStartActivity.invoke(this.$intent);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WifiUtils$Companion$checkWepAllowed$2(Context context, Function0 function0, int i, String str, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$context = context;
        this.$onAllowed = function0;
        this.$dialogWindowType = i;
        this.$ssid = str;
        this.$onStartActivity = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WifiUtils$Companion$checkWepAllowed$2(this.$context, this.$onAllowed, this.$dialogWindowType, this.$ssid, this.$onStartActivity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WifiUtils$Companion$checkWepAllowed$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b5 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.label
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L2e
            if (r1 == r5) goto L26
            if (r1 == r4) goto L16
            if (r1 != r3) goto L1e
            java.lang.Object r0 = r9.L$1
            android.content.Intent r0 = (android.content.Intent) r0
        L16:
            java.lang.Object r9 = r9.L$0
            android.net.wifi.WifiManager r9 = (android.net.wifi.WifiManager) r9
            kotlin.ResultKt.throwOnFailure(r10)
            return r2
        L1e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L26:
            java.lang.Object r1 = r9.L$0
            android.net.wifi.WifiManager r1 = (android.net.wifi.WifiManager) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L57
        L2e:
            kotlin.ResultKt.throwOnFailure(r10)
            android.content.Context r10 = r9.$context
            java.lang.Class<android.net.wifi.WifiManager> r1 = android.net.wifi.WifiManager.class
            java.lang.Object r10 = r10.getSystemService(r1)
            android.net.wifi.WifiManager r10 = (android.net.wifi.WifiManager) r10
            if (r10 != 0) goto L3f
            goto Lb5
        L3f:
            boolean r1 = r10.isWepSupported()
            if (r1 != r5) goto L75
            r9.L$0 = r6
            r9.label = r5
            kotlinx.coroutines.scheduling.DefaultScheduler r1 = kotlinx.coroutines.Dispatchers.Default
            com.android.settingslib.wifi.WifiUtils$Companion$queryWepAllowed$2 r5 = new com.android.settingslib.wifi.WifiUtils$Companion$queryWepAllowed$2
            r5.<init>(r10, r6)
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r1, r5, r9)
            if (r10 != r0) goto L57
            goto Lb4
        L57:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L75
            kotlinx.coroutines.scheduling.DefaultScheduler r10 = kotlinx.coroutines.Dispatchers.Default
            kotlinx.coroutines.android.HandlerContext r10 = kotlinx.coroutines.internal.MainDispatcherLoader.dispatcher
            com.android.settingslib.wifi.WifiUtils$Companion$checkWepAllowed$2$1 r1 = new com.android.settingslib.wifi.WifiUtils$Companion$checkWepAllowed$2$1
            kotlin.jvm.functions.Function0 r3 = r9.$onAllowed
            r1.<init>(r3, r6)
            r9.L$0 = r6
            r9.label = r4
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r10, r1, r9)
            if (r9 != r0) goto Lb5
            goto Lb4
        L75:
            android.content.Intent r10 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.MAIN"
            r10.<init>(r1)
            int r1 = r9.$dialogWindowType
            java.lang.String r4 = r9.$ssid
            android.content.ComponentName r5 = new android.content.ComponentName
            java.lang.String r7 = "com.android.settings"
            java.lang.String r8 = "com.android.settings.network.WepNetworkDialogActivity"
            r5.<init>(r7, r8)
            r10.setComponent(r5)
            java.lang.String r5 = "dialog_window_type"
            r10.putExtra(r5, r1)
            java.lang.String r1 = "ssid"
            r10.putExtra(r1, r4)
            r1 = 268435456(0x10000000, float:2.524355E-29)
            android.content.Intent r10 = r10.addFlags(r1)
            kotlinx.coroutines.scheduling.DefaultScheduler r1 = kotlinx.coroutines.Dispatchers.Default
            kotlinx.coroutines.android.HandlerContext r1 = kotlinx.coroutines.internal.MainDispatcherLoader.dispatcher
            com.android.settingslib.wifi.WifiUtils$Companion$checkWepAllowed$2$2 r4 = new com.android.settingslib.wifi.WifiUtils$Companion$checkWepAllowed$2$2
            kotlin.jvm.functions.Function1 r5 = r9.$onStartActivity
            r4.<init>(r5, r10, r6)
            r9.L$0 = r6
            r9.L$1 = r6
            r9.label = r3
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r1, r4, r9)
            if (r9 != r0) goto Lb5
        Lb4:
            return r0
        Lb5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.wifi.WifiUtils$Companion$checkWepAllowed$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
