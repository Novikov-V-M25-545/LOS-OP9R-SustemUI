package com.android.systemui.kairos.internal;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CachedNode$getPushEvent$2$deferred$2$1 implements Function0 {
    public /* synthetic */ EvalScope $evalScope;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CachedNode this$0;

    public /* synthetic */ CachedNode$getPushEvent$2$deferred$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                EvalScope evalScope = this.$evalScope;
                CachedNode cachedNode = this.this$0;
                CachedNode$getPushEvent$2$deferred$2$1 cachedNode$getPushEvent$2$deferred$2$1 = new CachedNode$getPushEvent$2$deferred$2$1(1);
                cachedNode$getPushEvent$2$deferred$2$1.this$0 = cachedNode;
                cachedNode$getPushEvent$2$deferred$2$1.$evalScope = evalScope;
                VarHandle.storeStoreFence();
                return evalScope.deferAsync(cachedNode$getPushEvent$2$deferred$2$1);
            default:
                CachedNode cachedNode2 = this.this$0;
                return cachedNode2.upstream.getPushEvent(this.$evalScope);
        }
    }
}
