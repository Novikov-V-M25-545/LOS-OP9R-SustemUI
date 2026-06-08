package androidx.recyclerview.widget;

import com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$Adapter$diffUtilCallback$1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AsyncDifferConfig {
    public Executor mBackgroundThreadExecutor;
    public BluetoothDetailsContentManager$Adapter$diffUtilCallback$1 mDiffCallback;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Builder {
        public static Executor sDiffExecutor;
        public static final Object sExecutorLock = new Object();
    }
}
