package com.android.systemui.dreams;

import com.android.systemui.complication.Complication;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.util.reference.WeakReferenceFactory;
import com.android.systemui.util.reference.WeakReferenceFactoryImpl;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamOverlayStateController implements CallbackController {
    public int _availableComplicationTypes;
    public boolean _shouldShowComplications;
    public final Executor executor;
    public final DreamLogger logger;
    public int state;
    public final int supportedTypes;
    public final WeakReferenceFactory weakReferenceFactory;
    public final ArrayList callbacks = new ArrayList();
    public final Collection _complications = new HashSet();

    /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayStateController$addCallback$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Callback $callback;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ DreamOverlayStateController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    Objects.requireNonNull(this.$callback, "Callback must not be null. b/128895449");
                    Stream stream = this.this$0.callbacks.stream();
                    Callback callback = this.$callback;
                    C06451 c06451 = new C06451(1);
                    c06451.this$0 = callback;
                    VarHandle.storeStoreFence();
                    if (!stream.anyMatch(c06451)) {
                        DreamOverlayStateController dreamOverlayStateController = this.this$0;
                        ArrayList arrayList = dreamOverlayStateController.callbacks;
                        WeakReferenceFactory weakReferenceFactory = dreamOverlayStateController.weakReferenceFactory;
                        Callback callback2 = this.$callback;
                        ((WeakReferenceFactoryImpl) weakReferenceFactory).getClass();
                        arrayList.add(new WeakReference(callback2));
                        if (!this.this$0._complications.isEmpty()) {
                            this.$callback.onComplicationsChanged();
                            break;
                        }
                    }
                    break;
                default:
                    Objects.requireNonNull(this.$callback, "Callback must not be null. b/128895449");
                    Iterator it = this.this$0.callbacks.iterator();
                    while (it.hasNext()) {
                        Callback callback3 = (Callback) ((WeakReference) it.next()).get();
                        if (callback3 == null || callback3 == this.$callback) {
                            it.remove();
                        }
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayStateController$getComplications$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C06451 implements Predicate {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ C06451(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    ((Complication) obj).getClass();
                    DreamOverlayStateController dreamOverlayStateController = (DreamOverlayStateController) this.this$0;
                    if (!dreamOverlayStateController._shouldShowComplications) {
                        if ((dreamOverlayStateController._availableComplicationTypes & dreamOverlayStateController.supportedTypes & 1) == 1) {
                        }
                    } else if ((dreamOverlayStateController._availableComplicationTypes & 1) == 1) {
                    }
                    break;
                default:
                    if (((WeakReference) obj).get() == ((Callback) this.this$0)) {
                    }
                    break;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayStateController$modifyState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C06461 implements Consumer {
        public static final C06461 INSTANCE = new C06461();

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ((Callback) obj).onStateChanged();
        }
    }

    public DreamOverlayStateController(Executor executor, FeatureFlags featureFlags, LogBuffer logBuffer, WeakReferenceFactory weakReferenceFactory) {
        this.executor = executor;
        this.weakReferenceFactory = weakReferenceFactory;
        this.logger = new DreamLogger(logBuffer, "DreamOverlayStateCtlr");
        this.supportedTypes = ((FeatureFlagsClassicDebug) featureFlags).isEnabledInternal(Flags.ALWAYS_SHOW_HOME_CONTROLS_ON_DREAMS) ? 32 : 0;
    }

    public static final void access$notifyCallbacksLocked(DreamOverlayStateController dreamOverlayStateController, Consumer consumer) {
        Iterator it = dreamOverlayStateController.callbacks.iterator();
        while (it.hasNext()) {
            Callback callback = (Callback) ((WeakReference) it.next()).get();
            if (callback == null) {
                it.remove();
            } else {
                consumer.accept(callback);
            }
        }
    }

    public final boolean containsState(int i) {
        return (this.state & i) != 0;
    }

    public final Collection getComplications() {
        if (containsState(2) || containsState(64)) {
            return EmptyList.INSTANCE;
        }
        Stream stream = this._complications.stream();
        C06451 c06451 = new C06451(0);
        c06451.this$0 = this;
        VarHandle.storeStoreFence();
        return Collections.unmodifiableCollection((Collection) stream.filter(c06451).collect(Collectors.toSet()));
    }

    public final void modifyState(int i, int i2) {
        int i3 = this.state;
        int i4 = 1;
        if (i == 1) {
            this.state = (~i2) & i3;
        } else if (i == 2) {
            this.state = i3 | i2;
        }
        if (i3 != this.state) {
            C06461 c06461 = C06461.INSTANCE;
            Executor executor = this.executor;
            DreamOverlayStateController$addComplication$1 dreamOverlayStateController$addComplication$1 = new DreamOverlayStateController$addComplication$1(i4);
            dreamOverlayStateController$addComplication$1.this$0 = this;
            dreamOverlayStateController$addComplication$1.$complication = c06461;
            VarHandle.storeStoreFence();
            executor.execute(dreamOverlayStateController$addComplication$1);
        }
    }

    public final void setDreamOverlayStatusBarVisible(boolean z) {
        DreamLogger dreamLogger = this.logger;
        dreamLogger.getClass();
        LogMessage logMessageObtain = dreamLogger.getBuffer().obtain(dreamLogger.getTag(), LogLevel.DEBUG, new DreamLogger$$ExternalSyntheticLambda0(2), null);
        logMessageObtain.setBool1(z);
        dreamLogger.getBuffer().commit(logMessageObtain);
        modifyState(z ? 2 : 1, 32);
    }

    public final void setLowLightActive(boolean z) {
        DreamLogger dreamLogger = this.logger;
        dreamLogger.getClass();
        LogMessage logMessageObtain = dreamLogger.getBuffer().obtain(dreamLogger.getTag(), LogLevel.DEBUG, new DreamLogger$$ExternalSyntheticLambda0(0), null);
        logMessageObtain.setBool1(z);
        dreamLogger.getBuffer().commit(logMessageObtain);
        if (containsState(2) && !z) {
            DreamOverlayStateController$isLowLightActive$1 dreamOverlayStateController$isLowLightActive$1 = DreamOverlayStateController$isLowLightActive$1.INSTANCE;
            Executor executor = this.executor;
            DreamOverlayStateController$addComplication$1 dreamOverlayStateController$addComplication$1 = new DreamOverlayStateController$addComplication$1(i);
            dreamOverlayStateController$addComplication$1.this$0 = this;
            dreamOverlayStateController$addComplication$1.$complication = dreamOverlayStateController$isLowLightActive$1;
            VarHandle.storeStoreFence();
            executor.execute(dreamOverlayStateController$addComplication$1);
        }
        modifyState(z ? 2 : 1, 2);
    }

    public final void setOverlayActive(boolean z) {
        DreamLogger dreamLogger = this.logger;
        dreamLogger.getClass();
        LogMessage logMessageObtain = dreamLogger.getBuffer().obtain(dreamLogger.getTag(), LogLevel.DEBUG, new DreamLogger$$ExternalSyntheticLambda0(3), null);
        logMessageObtain.setBool1(z);
        dreamLogger.getBuffer().commit(logMessageObtain);
        modifyState(z ? 2 : 1, 1);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Callback callback) {
        Executor executor = this.executor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$callback = callback;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Callback callback) {
        Executor executor = this.executor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.$callback = callback;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        default void onAvailableComplicationTypesChanged() {
        }

        default void onComplicationsChanged() {
        }

        default void onExitLowLight() {
        }

        default void onStateChanged() {
        }
    }
}
