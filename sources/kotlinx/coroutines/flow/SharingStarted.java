package kotlinx.coroutines.flow;

import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface SharingStarted {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = null;
        public static final StartedEagerly Eagerly = new StartedEagerly();
        public static final StartedLazily Lazily = new StartedLazily();

        public static StartedWhileSubscribed WhileSubscribed(long j, long j2) {
            StartedWhileSubscribed startedWhileSubscribed = new StartedWhileSubscribed();
            startedWhileSubscribed.stopTimeout = j;
            startedWhileSubscribed.replayExpiration = j2;
            if (j < 0) {
                throw new IllegalArgumentException(PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m("stopTimeout(", " ms) cannot be negative", j).toString());
            }
            if (j2 < 0) {
                throw new IllegalArgumentException(PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m("replayExpiration(", " ms) cannot be negative", j2).toString());
            }
            VarHandle.storeStoreFence();
            return startedWhileSubscribed;
        }
    }

    Flow command(StateFlow stateFlow);
}
