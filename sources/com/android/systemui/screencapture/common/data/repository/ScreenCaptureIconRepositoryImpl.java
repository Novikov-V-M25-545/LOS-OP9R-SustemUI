package com.android.systemui.screencapture.common.data.repository;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.UserInfo;
import android.os.UserManager;
import com.android.systemui.shared.system.PackageManagerWrapper;
import javax.inject.Provider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureIconRepositoryImpl {
    public final CoroutineContext bgContext;
    public final Context context;
    public final Provider iconFactoryProvider;
    public final PackageManager packageManager;
    public final PackageManagerWrapper packageManagerWrapper;
    public final UserManager userManager;

    /* JADX INFO: renamed from: com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepositoryImpl$getIconTypeForUser$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenCaptureIconRepositoryImpl.this.new AnonymousClass2(this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UserInfo userInfo = ScreenCaptureIconRepositoryImpl.this.userManager.getUserInfo(this.$userId);
            return new Integer(userInfo.isCloneProfile() ? 2 : userInfo.isManagedProfile() ? 1 : userInfo.isPrivateProfile() ? 3 : 0);
        }
    }

    public ScreenCaptureIconRepositoryImpl(CoroutineContext coroutineContext, Context context, UserManager userManager, PackageManagerWrapper packageManagerWrapper, PackageManager packageManager, Provider provider) {
        this.bgContext = coroutineContext;
        this.context = context;
        this.userManager = userManager;
        this.packageManagerWrapper = packageManagerWrapper;
        this.packageManager = packageManager;
        this.iconFactoryProvider = provider;
    }

    public final Object getIconTypeForUser(int i, Continuation continuation) {
        return BuildersKt.withContext(this.bgContext, new AnonymousClass2(i, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: loadIcon-BWLJW6A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m2537loadIconBWLJW6A(android.content.ComponentName r11, int r12, boolean r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepositoryImpl$loadIcon$1
            if (r0 == 0) goto L13
            r0 = r14
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepositoryImpl$loadIcon$1 r0 = (com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepositoryImpl$loadIcon$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepositoryImpl$loadIcon$1 r0 = new com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepositoryImpl$loadIcon$1
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r10 = r0.L$0
            android.content.ComponentName r10 = (android.content.ComponentName) r10
            kotlin.ResultKt.throwOnFailure(r14)
            goto L52
        L2b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L33:
            kotlin.ResultKt.throwOnFailure(r14)
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepositoryImpl$loadIcon$2 r4 = new com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepositoryImpl$loadIcon$2
            r9 = 0
            r5 = r10
            r6 = r11
            r7 = r12
            r8 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            r10 = 0
            r0.L$0 = r10
            r0.I$0 = r7
            r0.Z$0 = r8
            r0.label = r3
            kotlin.coroutines.CoroutineContext r10 = r5.bgContext
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r10, r4, r0)
            if (r14 != r1) goto L52
            return r1
        L52:
            kotlin.Result r14 = (kotlin.Result) r14
            java.lang.Object r10 = r14.m2650unboximpl()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepositoryImpl.m2537loadIconBWLJW6A(android.content.ComponentName, int, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
