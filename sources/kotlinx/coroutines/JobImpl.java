package kotlinx.coroutines;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class JobImpl extends JobSupport {
    public final boolean handlesException;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public JobImpl(kotlinx.coroutines.Job r5) {
        /*
            r4 = this;
            r0 = 1
            r4.<init>(r0)
            r4.initParentJob(r5)
            kotlinx.atomicfu.AtomicRef r5 = r4._parentHandle
            java.lang.Object r5 = r5.value
            kotlinx.coroutines.ChildHandle r5 = (kotlinx.coroutines.ChildHandle) r5
            boolean r1 = r5 instanceof kotlinx.coroutines.ChildHandleNode
            r2 = 0
            if (r1 == 0) goto L15
            kotlinx.coroutines.ChildHandleNode r5 = (kotlinx.coroutines.ChildHandleNode) r5
            goto L16
        L15:
            r5 = r2
        L16:
            r1 = 0
            if (r5 == 0) goto L41
            kotlinx.coroutines.JobSupport r5 = r5.job
            if (r5 == 0) goto L1e
            goto L1f
        L1e:
            r5 = r2
        L1f:
            if (r5 != 0) goto L22
            goto L41
        L22:
            boolean r3 = r5.getHandlesException$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()
            if (r3 == 0) goto L29
            goto L42
        L29:
            kotlinx.atomicfu.AtomicRef r5 = r5._parentHandle
            java.lang.Object r5 = r5.value
            kotlinx.coroutines.ChildHandle r5 = (kotlinx.coroutines.ChildHandle) r5
            boolean r3 = r5 instanceof kotlinx.coroutines.ChildHandleNode
            if (r3 == 0) goto L36
            kotlinx.coroutines.ChildHandleNode r5 = (kotlinx.coroutines.ChildHandleNode) r5
            goto L37
        L36:
            r5 = r2
        L37:
            if (r5 == 0) goto L41
            kotlinx.coroutines.JobSupport r5 = r5.job
            if (r5 == 0) goto L3e
            goto L3f
        L3e:
            r5 = r2
        L3f:
            if (r5 != 0) goto L22
        L41:
            r0 = r1
        L42:
            r4.handlesException = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobImpl.<init>(kotlinx.coroutines.Job):void");
    }

    @Override // kotlinx.coroutines.JobSupport
    public final boolean getHandlesException$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        return this.handlesException;
    }

    @Override // kotlinx.coroutines.JobSupport
    public final boolean getOnCancelComplete$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        return true;
    }
}
