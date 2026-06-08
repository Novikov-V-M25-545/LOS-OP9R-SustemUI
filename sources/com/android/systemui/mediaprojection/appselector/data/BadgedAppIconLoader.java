package com.android.systemui.mediaprojection.appselector.data;

import android.content.ComponentName;
import android.content.Context;
import com.android.systemui.mediaprojection.appselector.data.RecentTask;
import javax.inject.Provider;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BadgedAppIconLoader {
    public CoroutineDispatcher backgroundDispatcher;
    public BasicPackageManagerAppIconLoader basicAppIconLoader;
    public Context context;
    public Provider iconFactoryProvider;

    /* JADX INFO: renamed from: com.android.systemui.mediaprojection.appselector.data.BadgedAppIconLoader$loadIcon$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ComponentName $componentName;
        final /* synthetic */ int $userId;
        final /* synthetic */ RecentTask.UserType $userType;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, ComponentName componentName, RecentTask.UserType userType, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
            this.$componentName = componentName;
            this.$userType = userType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BadgedAppIconLoader.this.new AnonymousClass2(this.$userId, this.$componentName, this.$userType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0070 A[Catch: all -> 0x0021, TRY_ENTER, TryCatch #1 {all -> 0x0021, blocks: (B:6:0x001d, B:17:0x0068, B:21:0x0070, B:28:0x0087, B:29:0x008c, B:31:0x008e), top: B:43:0x001d }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Exception {
            /*
                r13 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r13.label
                r2 = 0
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2c
                if (r1 != r3) goto L24
                int r0 = r13.I$0
                java.lang.Object r1 = r13.L$3
                com.android.launcher3.icons.IconFactory r1 = (com.android.launcher3.icons.IconFactory) r1
                java.lang.Object r5 = r13.L$2
                com.android.systemui.mediaprojection.appselector.data.RecentTask$UserType r5 = (com.android.systemui.mediaprojection.appselector.data.RecentTask.UserType) r5
                java.lang.Object r6 = r13.L$1
                com.android.systemui.mediaprojection.appselector.data.BadgedAppIconLoader r6 = (com.android.systemui.mediaprojection.appselector.data.BadgedAppIconLoader) r6
                java.lang.Object r13 = r13.L$0
                java.lang.AutoCloseable r13 = (java.lang.AutoCloseable) r13
                kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Throwable -> L21
                goto L68
            L21:
                r14 = move-exception
                goto Lb2
            L24:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L2c:
                kotlin.ResultKt.throwOnFailure(r14)
                com.android.systemui.mediaprojection.appselector.data.BadgedAppIconLoader r14 = com.android.systemui.mediaprojection.appselector.data.BadgedAppIconLoader.this
                javax.inject.Provider r14 = r14.iconFactoryProvider
                java.lang.Object r14 = r14.get()
                java.lang.AutoCloseable r14 = (java.lang.AutoCloseable) r14
                com.android.systemui.mediaprojection.appselector.data.BadgedAppIconLoader r6 = com.android.systemui.mediaprojection.appselector.data.BadgedAppIconLoader.this
                int r1 = r13.$userId
                android.content.ComponentName r5 = r13.$componentName
                com.android.systemui.mediaprojection.appselector.data.RecentTask$UserType r7 = r13.$userType
                r8 = r14
                com.android.launcher3.icons.IconFactory r8 = (com.android.launcher3.icons.IconFactory) r8     // Catch: java.lang.Throwable -> Lb0
                com.android.systemui.mediaprojection.appselector.data.BasicPackageManagerAppIconLoader r9 = r6.basicAppIconLoader     // Catch: java.lang.Throwable -> Lb0
                r13.L$0 = r14     // Catch: java.lang.Throwable -> Lb0
                r13.L$1 = r6     // Catch: java.lang.Throwable -> Lb0
                r13.L$2 = r7     // Catch: java.lang.Throwable -> Lb0
                r13.L$3 = r8     // Catch: java.lang.Throwable -> Lb0
                r13.I$0 = r1     // Catch: java.lang.Throwable -> Lb0
                r13.I$1 = r2     // Catch: java.lang.Throwable -> Lb0
                r13.label = r3     // Catch: java.lang.Throwable -> Lb0
                kotlinx.coroutines.CoroutineDispatcher r10 = r9.backgroundDispatcher     // Catch: java.lang.Throwable -> Lb0
                com.android.systemui.mediaprojection.appselector.data.BasicPackageManagerAppIconLoader$loadIcon$2 r11 = new com.android.systemui.mediaprojection.appselector.data.BasicPackageManagerAppIconLoader$loadIcon$2     // Catch: java.lang.Throwable -> Lb0
                r11.<init>(r9, r5, r1, r4)     // Catch: java.lang.Throwable -> Lb0
                java.lang.Object r13 = kotlinx.coroutines.BuildersKt.withContext(r10, r11, r13)     // Catch: java.lang.Throwable -> Lb0
                if (r13 != r0) goto L62
                return r0
            L62:
                r0 = r14
                r14 = r13
                r13 = r0
                r0 = r1
                r5 = r7
                r1 = r8
            L68:
                android.graphics.drawable.Drawable r14 = (android.graphics.drawable.Drawable) r14     // Catch: java.lang.Throwable -> L21
                if (r14 != 0) goto L70
                kotlin.jdk7.AutoCloseableKt.closeFinally(r13, r4)
                return r4
            L70:
                android.os.UserHandle r0 = android.os.UserHandle.of(r0)     // Catch: java.lang.Throwable -> L21
                r6.getClass()     // Catch: java.lang.Throwable -> L21
                int r5 = r5.ordinal()     // Catch: java.lang.Throwable -> L21
                if (r5 == 0) goto L8d
                if (r5 == r3) goto L8e
                r3 = 3
                r7 = 2
                if (r5 == r7) goto L8e
                if (r5 != r3) goto L87
                r3 = r7
                goto L8e
            L87:
                kotlin.NoWhenBranchMatchedException r14 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L21
                r14.<init>()     // Catch: java.lang.Throwable -> L21
                throw r14     // Catch: java.lang.Throwable -> L21
            L8d:
                r3 = r2
            L8e:
                com.android.launcher3.icons.BaseIconFactory$IconOptions r5 = new com.android.launcher3.icons.BaseIconFactory$IconOptions     // Catch: java.lang.Throwable -> L21
                r5.<init>()     // Catch: java.lang.Throwable -> L21
                com.android.launcher3.util.UserIconInfo r7 = new com.android.launcher3.util.UserIconInfo     // Catch: java.lang.Throwable -> L21
                r0.getClass()     // Catch: java.lang.Throwable -> L21
                r7.<init>(r0, r3)     // Catch: java.lang.Throwable -> L21
                r5.userIconInfo = r7     // Catch: java.lang.Throwable -> L21
                com.android.launcher3.icons.BitmapInfo r14 = r1.createBadgedIconBitmap(r14, r5)     // Catch: java.lang.Throwable -> L21
                android.content.Context r0 = r6.context     // Catch: java.lang.Throwable -> L21
                r1 = 6
                com.android.launcher3.icons.FastBitmapDrawable r14 = com.android.launcher3.icons.BitmapInfo.newIcon$default(r14, r0, r2, r1)     // Catch: java.lang.Throwable -> L21
                kotlin.jdk7.AutoCloseableKt.closeFinally(r13, r4)
                return r14
            Lac:
                r12 = r14
                r14 = r13
                r13 = r12
                goto Lb2
            Lb0:
                r13 = move-exception
                goto Lac
            Lb2:
                throw r14     // Catch: java.lang.Throwable -> Lb3
            Lb3:
                r0 = move-exception
                kotlin.jdk7.AutoCloseableKt.closeFinally(r13, r14)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.mediaprojection.appselector.data.BadgedAppIconLoader.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object loadIcon(int i, RecentTask.UserType userType, ComponentName componentName, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(i, componentName, userType, null), continuation);
    }
}
