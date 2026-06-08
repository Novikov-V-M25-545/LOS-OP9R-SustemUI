package kotlinx.coroutines;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface CancelHandler extends NotCompleted {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UserSupplied implements CancelHandler {
        public Function1 handler;

        @Override // kotlinx.coroutines.CancelHandler
        public final void invoke(Throwable th) {
            this.handler.invoke(th);
        }

        public final String toString() {
            return MotionLayout$$ExternalSyntheticOutline0.m("CancelHandler.UserSupplied[", this.handler.getClass().getSimpleName(), "@", DebugStringsKt.getHexAddress(this), "]");
        }
    }

    void invoke(Throwable th);
}
