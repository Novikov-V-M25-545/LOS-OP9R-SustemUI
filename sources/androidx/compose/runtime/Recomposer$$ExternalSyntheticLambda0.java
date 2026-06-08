package androidx.compose.runtime;

import androidx.compose.runtime.Recomposer;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Recomposer$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ Recomposer$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((CompositionImpl) obj2).recordReadOf(obj);
                break;
            default:
                Recomposer recomposer = (Recomposer) obj2;
                Throwable th = (Throwable) obj;
                CancellationException CancellationException = ExceptionsKt.CancellationException("Recomposer effect job completed", th);
                synchronized (recomposer.stateLock) {
                    try {
                        Job job = recomposer.runnerJob;
                        if (job != null) {
                            StateFlowImpl stateFlowImpl = recomposer._state;
                            Recomposer.State state = Recomposer.State.ShuttingDown;
                            stateFlowImpl.getClass();
                            stateFlowImpl.updateState(null, state);
                            job.cancel(CancellationException);
                            recomposer.workContinuation = null;
                            Recomposer$$ExternalSyntheticLambda3 recomposer$$ExternalSyntheticLambda3 = new Recomposer$$ExternalSyntheticLambda3(1);
                            recomposer$$ExternalSyntheticLambda3.f$0 = recomposer;
                            recomposer$$ExternalSyntheticLambda3.f$1 = th;
                            VarHandle.storeStoreFence();
                            job.invokeOnCompletion(recomposer$$ExternalSyntheticLambda3);
                        } else {
                            recomposer.closeCause = CancellationException;
                            StateFlowImpl stateFlowImpl2 = recomposer._state;
                            Recomposer.State state2 = Recomposer.State.ShutDown;
                            stateFlowImpl2.getClass();
                            stateFlowImpl2.updateState(null, state2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
