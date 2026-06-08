package kotlinx.coroutines;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ChildHandleNode extends JobNode implements ChildHandle {
    public JobSupport childJob;

    @Override // kotlinx.coroutines.ChildHandle
    public final boolean childCancelled(Throwable th) {
        JobSupport jobSupport = this.job;
        if (jobSupport == null) {
            jobSupport = null;
        }
        return jobSupport.childCancelled(th);
    }

    @Override // kotlinx.coroutines.JobNode
    public final boolean getOnCancelling() {
        return true;
    }

    @Override // kotlinx.coroutines.ChildHandle
    public final Job getParent() {
        JobSupport jobSupport = this.job;
        if (jobSupport != null) {
            return jobSupport;
        }
        return null;
    }

    @Override // kotlinx.coroutines.JobNode
    public final void invoke(Throwable th) {
        JobSupport jobSupport = this.childJob;
        JobSupport jobSupport2 = this.job;
        if (jobSupport2 == null) {
            jobSupport2 = null;
        }
        jobSupport.cancelImpl$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(jobSupport2);
    }
}
