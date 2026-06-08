package com.android.systemui.screenshot.data.repository;

import android.os.UserManager;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ProfileTypeRepositoryImpl {
    public final CoroutineDispatcher background;
    public final Map cache = new LinkedHashMap();
    public final MutexImpl mutex = MutexKt.Mutex(false);
    public final UserManager userManager;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl$getProfileType$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ProfileTypeRepositoryImpl.this.getProfileType(0, this);
        }
    }

    public ProfileTypeRepositoryImpl(UserManager userManager, CoroutineDispatcher coroutineDispatcher) {
        this.userManager = userManager;
        this.background = coroutineDispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getProfileType(int r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl$getProfileType$1 r0 = (com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl$getProfileType$1 r0 = new com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl$getProfileType$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L3d
            if (r2 != r4) goto L35
            int r9 = r0.I$0
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L32
            goto L89
        L32:
            r8 = move-exception
            goto La2
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3d:
            int r9 = r0.I$1
            int r2 = r0.I$0
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.sync.Mutex r5 = (kotlinx.coroutines.sync.Mutex) r5
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r9
            r9 = r2
            goto L61
        L4b:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.sync.MutexImpl r10 = r8.mutex
            r0.L$0 = r10
            r0.I$0 = r9
            r0.I$1 = r3
            r0.label = r5
            java.lang.Object r2 = r10.lock(r0)
            if (r2 != r1) goto L5f
            goto L87
        L5f:
            r5 = r10
            r10 = r3
        L61:
            java.util.Map r2 = r8.cache     // Catch: java.lang.Throwable -> L9b
            java.lang.Integer r7 = new java.lang.Integer     // Catch: java.lang.Throwable -> L9b
            r7.<init>(r9)     // Catch: java.lang.Throwable -> L9b
            java.lang.Object r2 = r2.get(r7)     // Catch: java.lang.Throwable -> L9b
            com.android.systemui.screenshot.data.model.ProfileType r2 = (com.android.systemui.screenshot.data.model.ProfileType) r2     // Catch: java.lang.Throwable -> L9b
            if (r2 != 0) goto L9e
            kotlinx.coroutines.CoroutineDispatcher r2 = r8.background     // Catch: java.lang.Throwable -> L9b
            com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl$getProfileType$2$1 r7 = new com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl$getProfileType$2$1     // Catch: java.lang.Throwable -> L9b
            r7.<init>(r8, r9, r6)     // Catch: java.lang.Throwable -> L9b
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L9b
            r0.I$0 = r9     // Catch: java.lang.Throwable -> L9b
            r0.I$1 = r10     // Catch: java.lang.Throwable -> L9b
            r0.I$2 = r3     // Catch: java.lang.Throwable -> L9b
            r0.label = r4     // Catch: java.lang.Throwable -> L9b
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r2, r7, r0)     // Catch: java.lang.Throwable -> L9b
            if (r10 != r1) goto L88
        L87:
            return r1
        L88:
            r0 = r5
        L89:
            r1 = r10
            com.android.systemui.screenshot.data.model.ProfileType r1 = (com.android.systemui.screenshot.data.model.ProfileType) r1     // Catch: java.lang.Throwable -> L32
            java.util.Map r8 = r8.cache     // Catch: java.lang.Throwable -> L32
            java.lang.Integer r2 = new java.lang.Integer     // Catch: java.lang.Throwable -> L32
            r2.<init>(r9)     // Catch: java.lang.Throwable -> L32
            r8.put(r2, r1)     // Catch: java.lang.Throwable -> L32
            r2 = r10
            com.android.systemui.screenshot.data.model.ProfileType r2 = (com.android.systemui.screenshot.data.model.ProfileType) r2     // Catch: java.lang.Throwable -> L32
            r5 = r0
            goto L9e
        L9b:
            r8 = move-exception
            r0 = r5
            goto La2
        L9e:
            r5.unlock(r6)
            return r2
        La2:
            r0.unlock(r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl.getProfileType(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
