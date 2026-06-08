package kotlinx.coroutines;

import kotlin.ResultKt;
import kotlinx.coroutines.JobSupport;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ResumeAwaitOnCompletion extends JobNode {
    public JobSupport.AwaitContinuation continuation;

    @Override // kotlinx.coroutines.JobNode
    public final boolean getOnCancelling() {
        return false;
    }

    @Override // kotlinx.coroutines.JobNode
    public final void invoke(Throwable th) {
        JobSupport jobSupport = this.job;
        if (jobSupport == null) {
            jobSupport = null;
        }
        Object obj = jobSupport._state.value;
        if (obj instanceof CompletedExceptionally) {
            this.continuation.resumeWith(ResultKt.createFailure(((CompletedExceptionally) obj).cause));
        } else {
            this.continuation.resumeWith(JobSupportKt.unboxState(obj));
        }
    }
}
