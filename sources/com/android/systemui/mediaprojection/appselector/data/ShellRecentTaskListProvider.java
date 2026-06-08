package com.android.systemui.mediaprojection.appselector.data;

import android.content.pm.UserInfo;
import android.os.UserManager;
import com.android.systemui.mediaprojection.appselector.data.RecentTask;
import com.android.systemui.settings.UserTracker;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShellRecentTaskListProvider implements RecentTaskListProvider {
    public final Executor backgroundExecutor;
    public final CoroutineDispatcher coroutineDispatcher;
    public final Optional recentTasks;
    public final Lazy recents$delegate;
    public final UserManager userManager;
    public final UserTracker userTracker;

    /* JADX INFO: renamed from: com.android.systemui.mediaprojection.appselector.data.ShellRecentTaskListProvider$loadRecentTasks$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShellRecentTaskListProvider.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x007d  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x008a  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00bb  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00d5  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x010c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 402
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.mediaprojection.appselector.data.ShellRecentTaskListProvider.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public ShellRecentTaskListProvider(CoroutineDispatcher coroutineDispatcher, Executor executor, Optional optional, UserTracker userTracker, UserManager userManager) {
        this.coroutineDispatcher = coroutineDispatcher;
        this.backgroundExecutor = executor;
        this.recentTasks = optional;
        this.userTracker = userTracker;
        this.userManager = userManager;
        ShellRecentTaskListProvider$$ExternalSyntheticLambda0 shellRecentTaskListProvider$$ExternalSyntheticLambda0 = new ShellRecentTaskListProvider$$ExternalSyntheticLambda0();
        shellRecentTaskListProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.recents$delegate = LazyKt__LazyJVMKt.lazy(shellRecentTaskListProvider$$ExternalSyntheticLambda0);
    }

    public static final RecentTask.UserType access$toUserType(ShellRecentTaskListProvider shellRecentTaskListProvider, UserInfo userInfo) {
        shellRecentTaskListProvider.getClass();
        return userInfo.isCloneProfile() ? RecentTask.UserType.CLONED : userInfo.isManagedProfile() ? RecentTask.UserType.WORK : userInfo.isPrivateProfile() ? RecentTask.UserType.PRIVATE : RecentTask.UserType.STANDARD;
    }

    public final Object loadRecentTasks(SuspendLambda suspendLambda) {
        return BuildersKt.withContext(this.coroutineDispatcher, new AnonymousClass2(null), suspendLambda);
    }
}
