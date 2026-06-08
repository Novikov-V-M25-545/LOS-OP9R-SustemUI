package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.Latch;
import androidx.compose.runtime.PausableMonotonicFrameClock;
import androidx.compose.runtime.Recomposer;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 implements LifecycleEventObserver {
    public /* synthetic */ PausableMonotonicFrameClock $pausableClock;
    public /* synthetic */ Recomposer $recomposer;
    public /* synthetic */ ContextScope $runRecomposeScope;
    public /* synthetic */ Ref$ObjectRef $systemDurationScaleSettingConsumer;
    public /* synthetic */ View $this_createLifecycleAwareWindowRecomposer;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Lifecycle.Event.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        boolean z;
        CancellableContinuation cancellableContinuationDeriveStateLocked = null;
        switch (WhenMappings.$EnumSwitchMapping$0[event.ordinal()]) {
            case 1:
                BuildersKt.launch$default(this.$runRecomposeScope, null, CoroutineStart.UNDISPATCHED, new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(this.$systemDurationScaleSettingConsumer, this.$recomposer, lifecycleOwner, this, this.$this_createLifecycleAwareWindowRecomposer, null), 1);
                return;
            case 2:
                PausableMonotonicFrameClock pausableMonotonicFrameClock = this.$pausableClock;
                if (pausableMonotonicFrameClock != null) {
                    Latch latch = pausableMonotonicFrameClock.latch;
                    synchronized (latch.lock) {
                        try {
                            synchronized (latch.lock) {
                                z = latch._isOpen;
                            }
                            if (!z) {
                                List list = latch.awaiters;
                                latch.awaiters = latch.spareList;
                                latch.spareList = list;
                                latch._isOpen = true;
                                ArrayList arrayList = (ArrayList) list;
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    ((Continuation) arrayList.get(i)).resumeWith(Unit.INSTANCE);
                                }
                                arrayList.clear();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                Recomposer recomposer = this.$recomposer;
                synchronized (recomposer.stateLock) {
                    if (recomposer.frameClockPaused) {
                        recomposer.frameClockPaused = false;
                        cancellableContinuationDeriveStateLocked = recomposer.deriveStateLocked();
                    }
                    break;
                }
                if (cancellableContinuationDeriveStateLocked != null) {
                    ((CancellableContinuationImpl) cancellableContinuationDeriveStateLocked).resumeWith(Unit.INSTANCE);
                    return;
                }
                return;
            case 3:
                Recomposer recomposer2 = this.$recomposer;
                synchronized (recomposer2.stateLock) {
                    recomposer2.frameClockPaused = true;
                }
                return;
            case 4:
                this.$recomposer.cancel();
                return;
            case 5:
            case 6:
            case 7:
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
