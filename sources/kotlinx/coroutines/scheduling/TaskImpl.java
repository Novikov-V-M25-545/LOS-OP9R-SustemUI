package kotlinx.coroutines.scheduling;

import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import kotlinx.coroutines.DebugStringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskImpl extends Task {
    public Runnable block;

    @Override // java.lang.Runnable
    public final void run() {
        this.block.run();
    }

    public final String toString() {
        String simpleName = this.block.getClass().getSimpleName();
        String hexAddress = DebugStringsKt.getHexAddress(this.block);
        long j = this.submissionTime;
        String str = this.taskContext ? "Blocking" : "Non-blocking";
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("Task[", simpleName, "@", hexAddress, ", ");
        sbM.append(j);
        sbM.append(", ");
        sbM.append(str);
        sbM.append("]");
        return sbM.toString();
    }
}
