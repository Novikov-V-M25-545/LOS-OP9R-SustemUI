package androidx.compose.runtime.internal;

import android.os.Trace;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.RememberObserverHolder;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.tooling.CompositionErrorContextImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RememberEventDispatcher {
    public Set abandoning;
    public MutableVector currentRememberingList;
    public MutableScatterSet ignoreLeavingSet;
    public final MutableVector leaving;
    public ArrayList nestedRemembersLists;
    public MutableScatterMap pausedPlaceholders;
    public MutableScatterSet releasing;
    public MutableScatterSet rememberSet;
    public final MutableVector remembering;
    public final MutableVector sideEffects;
    public CompositionErrorContextImpl traceContext;

    public RememberEventDispatcher() {
        MutableVector mutableVector = new MutableVector(0, new RememberObserverHolder[16]);
        this.remembering = mutableVector;
        MutableScatterSet mutableScatterSet = ScatterSetKt.EmptyScatterSet;
        this.rememberSet = new MutableScatterSet();
        this.currentRememberingList = mutableVector;
        this.leaving = new MutableVector(0, new Object[16]);
        this.sideEffects = new MutableVector(0, new Function0[16]);
    }

    public static final boolean forgetting$removeFrom(RememberObserverHolder rememberObserverHolder, MutableVector mutableVector) {
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        for (int i2 = 0; i2 < i; i2++) {
            RememberObserver rememberObserver = ((RememberObserverHolder) objArr[i2]).wrapped;
            if (rememberObserver instanceof PausedCompositionRemembers) {
                MutableVector mutableVector2 = ((PausedCompositionRemembers) rememberObserver).pausedRemembers;
                if (mutableVector2.remove(rememberObserverHolder) || forgetting$removeFrom(rememberObserverHolder, mutableVector2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void clear() {
        this.abandoning = null;
        this.traceContext = null;
        MutableVector mutableVector = this.remembering;
        mutableVector.clear();
        this.rememberSet.clear();
        this.currentRememberingList = mutableVector;
        this.leaving.clear();
        this.sideEffects.clear();
        this.releasing = null;
        this.pausedPlaceholders = null;
        this.nestedRemembersLists = null;
    }

    public final void dispatchAbandons() {
        Set set = this.abandoning;
        if (set == null || set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                RememberObserver rememberObserver = (RememberObserver) it.next();
                it.remove();
                rememberObserver.onAbandoned();
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void dispatchRememberObservers() {
        Set set = this.abandoning;
        if (set == null) {
            return;
        }
        this.ignoreLeavingSet = null;
        MutableVector mutableVector = this.leaving;
        if (mutableVector.size != 0) {
            Trace.beginSection("Compose:onForgotten");
            try {
                MutableScatterSet mutableScatterSet = this.releasing;
                int i = mutableVector.size;
                while (true) {
                    i--;
                    if (-1 >= i) {
                        break;
                    }
                    Object obj = mutableVector.content[i];
                    try {
                        if (obj instanceof RememberObserverHolder) {
                            RememberObserver rememberObserver = ((RememberObserverHolder) obj).wrapped;
                            set.remove(rememberObserver);
                            rememberObserver.onForgotten();
                        }
                        if (obj instanceof ComposeNodeLifecycleCallback) {
                            if (mutableScatterSet == null || !mutableScatterSet.contains(obj)) {
                                ((ComposeNodeLifecycleCallback) obj).onDeactivate();
                            } else {
                                ((ComposeNodeLifecycleCallback) obj).onRelease();
                            }
                        }
                    } catch (Throwable th) {
                        CompositionErrorContextImpl compositionErrorContextImpl = this.traceContext;
                        if (compositionErrorContextImpl != null) {
                            compositionErrorContextImpl.attachComposeStackTrace(th, obj);
                        }
                        throw th;
                    }
                }
            } finally {
            }
        }
        MutableVector mutableVector2 = this.remembering;
        if (mutableVector2.size != 0) {
            Trace.beginSection("Compose:onRemembered");
            try {
                Set set2 = this.abandoning;
                if (set2 != null) {
                    Object[] objArr = mutableVector2.content;
                    int i2 = mutableVector2.size;
                    for (int i3 = 0; i3 < i2; i3++) {
                        RememberObserverHolder rememberObserverHolder = (RememberObserverHolder) objArr[i3];
                        RememberObserver rememberObserver2 = rememberObserverHolder.wrapped;
                        set2.remove(rememberObserver2);
                        try {
                            rememberObserver2.onRemembered();
                        } catch (Throwable th2) {
                            CompositionErrorContextImpl compositionErrorContextImpl2 = this.traceContext;
                            if (compositionErrorContextImpl2 != null) {
                                compositionErrorContextImpl2.attachComposeStackTrace(th2, rememberObserverHolder);
                            }
                            throw th2;
                        }
                    }
                }
            } finally {
            }
        }
    }

    public final void dispatchSideEffects() {
        MutableVector mutableVector = this.sideEffects;
        if (mutableVector.size != 0) {
            Trace.beginSection("Compose:sideeffects");
            try {
                Object[] objArr = mutableVector.content;
                int i = mutableVector.size;
                for (int i2 = 0; i2 < i; i2++) {
                    ((Function0) objArr[i2]).invoke();
                }
                mutableVector.clear();
            } finally {
                Trace.endSection();
            }
        }
    }

    public final void forgetting(RememberObserverHolder rememberObserverHolder) {
        if (this.rememberSet.contains(rememberObserverHolder)) {
            this.rememberSet.remove(rememberObserverHolder);
            if (!this.currentRememberingList.remove(rememberObserverHolder)) {
                MutableVector mutableVector = this.remembering;
                if (!mutableVector.remove(rememberObserverHolder)) {
                    forgetting$removeFrom(rememberObserverHolder, mutableVector);
                }
            }
            Set set = this.abandoning;
            if (set == null) {
                return;
            } else {
                set.add(rememberObserverHolder.wrapped);
            }
        }
        MutableScatterSet mutableScatterSet = this.ignoreLeavingSet;
        if (mutableScatterSet == null || !mutableScatterSet.contains(rememberObserverHolder)) {
            this.leaving.add(rememberObserverHolder);
        }
    }

    public final void prepare(Set set, CompositionErrorContextImpl compositionErrorContextImpl) {
        clear();
        this.abandoning = set;
        this.traceContext = compositionErrorContextImpl;
    }
}
