package androidx.navigationevent;

import androidx.activity.OnBackPressedCallback;
import androidx.navigationevent.NavigationEventState;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.ArrayDeque;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NavigationEventProcessor {
    public StateFlowImpl _state;
    public ArrayDeque defaultCallbacks;
    public boolean hasEnabledCallbacks;
    public OnBackPressedCallback.EventCallback inProgressCallback;
    public Set inputs;
    public ArrayDeque overlayCallbacks;
    public ReadonlyStateFlow state;

    /* JADX INFO: renamed from: dispatchOnCancelled-nJ5Eh2s, reason: not valid java name */
    public final void m814dispatchOnCancellednJ5Eh2s() {
        Object value;
        NavigationEventState navigationEventState;
        OnBackPressedCallback.EventCallback eventCallbackM815resolveEnabledCallbackupBCBHw = this.inProgressCallback;
        if (eventCallbackM815resolveEnabledCallbackupBCBHw == null) {
            eventCallbackM815resolveEnabledCallbackupBCBHw = m815resolveEnabledCallbackupBCBHw(0);
        }
        this.inProgressCallback = null;
        if (eventCallbackM815resolveEnabledCallbackupBCBHw != null) {
            eventCallbackM815resolveEnabledCallbackupBCBHw.onBackPressedCallback.handleOnBackCancelled();
            StateFlowImpl stateFlowImpl = this._state;
            do {
                value = stateFlowImpl.getValue();
                navigationEventState = (NavigationEventState) value;
            } while (!stateFlowImpl.compareAndSet(value, new NavigationEventState.Idle(navigationEventState.getCurrentInfo(), navigationEventState.getBackInfo(), navigationEventState.getForwardInfo())));
        }
    }

    /* JADX INFO: renamed from: resolveEnabledCallback-upBCBHw, reason: not valid java name */
    public final OnBackPressedCallback.EventCallback m815resolveEnabledCallbackupBCBHw(int i) {
        Object next;
        Object next2;
        ArrayDeque arrayDeque = this.defaultCallbacks;
        ArrayDeque arrayDeque2 = this.overlayCallbacks;
        Object obj = null;
        if (i == 0) {
            Iterator it = arrayDeque2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
                if (((OnBackPressedCallback.EventCallback) next2).isBackEnabled) {
                    break;
                }
            }
            OnBackPressedCallback.EventCallback eventCallback = (OnBackPressedCallback.EventCallback) next2;
            if (eventCallback != null) {
                return eventCallback;
            }
            Iterator it2 = arrayDeque.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next3 = it2.next();
                if (((OnBackPressedCallback.EventCallback) next3).isBackEnabled) {
                    obj = next3;
                    break;
                }
            }
            return (OnBackPressedCallback.EventCallback) obj;
        }
        if (i != 1) {
            throw new IllegalStateException(("Unsupported NavigationEventDirection: '" + ((Object) ("NavigationEventDirection(value=" + i + ')')) + "'.").toString());
        }
        Iterator it3 = arrayDeque2.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
            if (((OnBackPressedCallback.EventCallback) next).isForwardEnabled) {
                break;
            }
        }
        OnBackPressedCallback.EventCallback eventCallback2 = (OnBackPressedCallback.EventCallback) next;
        if (eventCallback2 != null) {
            return eventCallback2;
        }
        Iterator it4 = arrayDeque.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next4 = it4.next();
            if (((OnBackPressedCallback.EventCallback) next4).isForwardEnabled) {
                obj = next4;
                break;
            }
        }
        return (OnBackPressedCallback.EventCallback) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateEnabledCallbacks() {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigationevent.NavigationEventProcessor.updateEnabledCallbacks():void");
    }
}
