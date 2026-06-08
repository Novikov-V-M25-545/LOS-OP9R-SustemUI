package androidx.compose.ui.input.pointer;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.ui.input.pointer.PointerInteropFilter;
import androidx.compose.ui.layout.LayoutCoordinates;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PointerInteropFilter$pointerInputFilter$1 {
    public PointerEvent lastEventDispatchedToInitialPass;
    public LayoutCoordinates layoutCoordinates;
    public PointerInteropFilter.DispatchToViewState state;
    public /* synthetic */ PointerInteropFilter this$0;

    public final void dispatchToView(PointerEvent pointerEvent, boolean z) {
        final PointerInteropFilter pointerInteropFilter = this.this$0;
        List list = pointerEvent.changes;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((PointerInputChange) list.get(i)).isConsumed()) {
                stopDispatching(pointerEvent);
                return;
            }
        }
        LayoutCoordinates layoutCoordinates = this.layoutCoordinates;
        if (layoutCoordinates == null) {
            throw new IllegalStateException("layoutCoordinates not set");
        }
        PointerInteropUtils_androidKt.m537toMotionEventScopeubNVwUQ(pointerEvent, layoutCoordinates.mo554localToRootMKHz9U(0L), new Function1() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$dispatchToView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MotionEvent motionEvent = (MotionEvent) obj;
                if (motionEvent.getActionMasked() == 0) {
                    PointerInteropFilter$pointerInputFilter$1 pointerInteropFilter$pointerInputFilter$1 = this.this$0;
                    Function1 function1 = pointerInteropFilter.onTouchEvent;
                    pointerInteropFilter$pointerInputFilter$1.state = ((Boolean) (function1 != null ? function1 : null).invoke(motionEvent)).booleanValue() ? PointerInteropFilter.DispatchToViewState.Dispatching : PointerInteropFilter.DispatchToViewState.NotDispatching;
                } else {
                    Function1 function12 = pointerInteropFilter.onTouchEvent;
                    (function12 != null ? function12 : null).invoke(motionEvent);
                }
                return Unit.INSTANCE;
            }
        }, false);
        if (this.state == PointerInteropFilter.DispatchToViewState.Dispatching) {
            if (z) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((PointerInputChange) list.get(i2)).consume();
                }
            }
            InternalPointerEvent internalPointerEvent = pointerEvent.internalPointerEvent;
            if (internalPointerEvent != null) {
                internalPointerEvent.suppressMovementConsumption = !pointerInteropFilter.disallowIntercept;
            }
        }
    }

    public final void onCancel() {
        final PointerInteropFilter pointerInteropFilter = this.this$0;
        if (this.state == PointerInteropFilter.DispatchToViewState.Dispatching) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            Function1 function1 = new Function1() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$onCancel$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    MotionEvent motionEvent = (MotionEvent) obj;
                    Function1 function12 = pointerInteropFilter.onTouchEvent;
                    if (function12 == null) {
                        function12 = null;
                    }
                    function12.invoke(motionEvent);
                    return Unit.INSTANCE;
                }
            };
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setSource(0);
            function1.invoke(motionEventObtain);
            motionEventObtain.recycle();
            this.state = PointerInteropFilter.DispatchToViewState.Unknown;
            pointerInteropFilter.disallowIntercept = false;
            this.lastEventDispatchedToInitialPass = null;
        }
    }

    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY, reason: not valid java name */
    public final void m536onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass) {
        boolean z;
        boolean z2;
        boolean z3;
        PointerInteropFilter pointerInteropFilter = this.this$0;
        List list = pointerEvent.changes;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            PointerInputChange pointerInputChange = (PointerInputChange) list.get(i);
            if (PointerEventKt.changedToDownIgnoreConsumed(pointerInputChange) || PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                z = false;
                break;
            }
        }
        z = true;
        if (!z) {
            z2 = false;
            break;
        }
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((PointerInputChange) list.get(i2)).isConsumed()) {
                z2 = false;
                break;
            }
        }
        z2 = true;
        if (pointerInteropFilter.disallowIntercept) {
            z3 = true;
        } else {
            int size3 = list.size();
            int i3 = 0;
            while (true) {
                if (i3 < size3) {
                    PointerInputChange pointerInputChange2 = (PointerInputChange) list.get(i3);
                    if (PointerEventKt.changedToDownIgnoreConsumed(pointerInputChange2) || PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange2)) {
                        break;
                    } else {
                        i3++;
                    }
                } else if (z2) {
                    break;
                } else {
                    z3 = false;
                }
            }
            z3 = true;
        }
        if (this.state != PointerInteropFilter.DispatchToViewState.NotDispatching) {
            if (pointerEventPass == PointerEventPass.Initial && z3) {
                this.lastEventDispatchedToInitialPass = pointerEvent;
                dispatchToView(pointerEvent, !z || pointerInteropFilter.disallowIntercept);
            }
            if (pointerEventPass == PointerEventPass.Main && z && pointerEvent.equals(this.lastEventDispatchedToInitialPass) && pointerInteropFilter.disallowIntercept) {
                int size4 = list.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ((PointerInputChange) list.get(i4)).consume();
                }
            }
            if (pointerEventPass == PointerEventPass.Final && !z3 && !pointerEvent.equals(this.lastEventDispatchedToInitialPass)) {
                dispatchToView(pointerEvent, true);
            }
        }
        if (pointerEventPass == PointerEventPass.Final) {
            int size5 = list.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size5) {
                    this.state = PointerInteropFilter.DispatchToViewState.Unknown;
                    pointerInteropFilter.disallowIntercept = false;
                    this.lastEventDispatchedToInitialPass = null;
                    break;
                } else if (!PointerEventKt.changedToUpIgnoreConsumed((PointerInputChange) list.get(i5))) {
                    break;
                } else {
                    i5++;
                }
            }
            if (pointerEvent.equals(this.lastEventDispatchedToInitialPass) && z) {
                int size6 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size6) {
                        break;
                    }
                    if (!((PointerInputChange) list.get(i6)).isConsumed()) {
                        i6++;
                    } else if (!pointerInteropFilter.disallowIntercept) {
                        stopDispatching(pointerEvent);
                        return;
                    }
                }
                int size7 = list.size();
                for (int i7 = 0; i7 < size7; i7++) {
                    ((PointerInputChange) list.get(i7)).consume();
                }
            }
        }
    }

    public final void stopDispatching(PointerEvent pointerEvent) {
        if (this.state == PointerInteropFilter.DispatchToViewState.Dispatching) {
            LayoutCoordinates layoutCoordinates = this.layoutCoordinates;
            if (layoutCoordinates == null) {
                throw new IllegalStateException("layoutCoordinates not set");
            }
            long jMo554localToRootMKHz9U = layoutCoordinates.mo554localToRootMKHz9U(0L);
            final PointerInteropFilter pointerInteropFilter = this.this$0;
            PointerInteropUtils_androidKt.m537toMotionEventScopeubNVwUQ(pointerEvent, jMo554localToRootMKHz9U, new Function1() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$stopDispatching$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    MotionEvent motionEvent = (MotionEvent) obj;
                    Function1 function1 = pointerInteropFilter.onTouchEvent;
                    if (function1 == null) {
                        function1 = null;
                    }
                    function1.invoke(motionEvent);
                    return Unit.INSTANCE;
                }
            }, true);
        }
        this.state = PointerInteropFilter.DispatchToViewState.NotDispatching;
    }
}
