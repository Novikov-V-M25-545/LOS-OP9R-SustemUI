package com.android.systemui.settings;

import android.os.Trace;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl$handleUserSwitchingCoroutines$2;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserTrackerImpl$handleUserSwitching$$inlined$notifySubscribers$1 implements Runnable {
    public /* synthetic */ UserTracker.Callback $callback;
    public /* synthetic */ CountDownLatch $latch;
    public /* synthetic */ int $newUserId$inlined;
    public /* synthetic */ UserTrackerImpl this$0;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        UserTracker.Callback callback = this.$callback;
        CountDownLatch countDownLatch = this.$latch;
        if (Trace.isTagEnabled(4096L)) {
            str = "UserTrackerImpl::" + callback;
        } else {
            str = null;
        }
        boolean z = str != null;
        if (z) {
            str.getClass();
            Trace.traceBegin(4096L, str);
        }
        try {
            UserTrackerImpl$handleUserSwitchingCoroutines$2.AnonymousClass2.AnonymousClass1 anonymousClass1 = new UserTrackerImpl$handleUserSwitchingCoroutines$2.AnonymousClass2.AnonymousClass1(2);
            anonymousClass1.$mutex = countDownLatch;
            VarHandle.storeStoreFence();
            callback.onUserChanging(this.$newUserId$inlined, this.this$0.getUserContext(), anonymousClass1);
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
