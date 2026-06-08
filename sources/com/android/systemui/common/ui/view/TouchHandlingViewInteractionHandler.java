package com.android.systemui.common.ui.view;

import android.graphics.Point;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.log.TouchHandlingViewLogger;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TouchHandlingViewInteractionHandler {
    public int allowedTouchSlop;
    public boolean doubleTapAwaitingUp;
    public int doubleTapTimeoutMillis;
    public GestureDetector gestureDetector;
    public Function0 isAttachedToWindow;
    public boolean isDoubleTapHandlingEnabled;
    public boolean isLongPressHandlingEnabled;
    public Long lastDoubleTapDownEventTime;
    public Point lastEventDownCoordinate;
    public TouchHandlingViewLogger logger;
    public Function0 longPressDuration;
    public TouchHandlingView$$ExternalSyntheticLambda4 onDoubleTapDetected;
    public TouchHandlingView$$ExternalSyntheticLambda1 onLongPressDetected;
    public TouchHandlingView$$ExternalSyntheticLambda1 onSingleTapDetected;
    public TouchHandlingView$$ExternalSyntheticLambda1 postDelayed;
    public DisposableHandle scheduledLongPressHandle;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class MotionEventModel {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Cancel extends MotionEventModel {
            public static final Cancel INSTANCE = new Cancel();
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Down extends MotionEventModel {
            public int x;
            public int y;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Down)) {
                    return false;
                }
                Down down = (Down) obj;
                return this.x == down.x && this.y == down.y;
            }

            public final int hashCode() {
                return Integer.hashCode(this.y) + (Integer.hashCode(this.x) * 31);
            }

            public final String toString() {
                return MutableVectorKt$$ExternalSyntheticOutline0.m(this.x, this.y, "Down(x=", ", y=", ")");
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Move extends MotionEventModel {
            public float distanceMoved;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Move) && Float.compare(this.distanceMoved, ((Move) obj).distanceMoved) == 0;
            }

            public final int hashCode() {
                return Float.hashCode(this.distanceMoved);
            }

            public final String toString() {
                return "Move(distanceMoved=" + this.distanceMoved + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Other extends MotionEventModel {
            public static final Other INSTANCE = new Other();
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Up extends MotionEventModel {
            public float distanceMoved;
            public long gestureDuration;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Up)) {
                    return false;
                }
                Up up = (Up) obj;
                return Float.compare(this.distanceMoved, up.distanceMoved) == 0 && this.gestureDuration == up.gestureDuration;
            }

            public final int hashCode() {
                return Long.hashCode(this.gestureDuration) + (Float.hashCode(this.distanceMoved) * 31);
            }

            public final String toString() {
                return "Up(distanceMoved=" + this.distanceMoved + ", gestureDuration=" + this.gestureDuration + ")";
            }
        }
    }

    public static float distanceMoved(MotionEvent motionEvent) {
        if (motionEvent.getHistorySize() <= 0) {
            return 0.0f;
        }
        double d = 2;
        return (float) Math.sqrt(((float) Math.pow(motionEvent.getX() - motionEvent.getHistoricalX(0), d)) + ((float) Math.pow(motionEvent.getY() - motionEvent.getHistoricalY(0), d)));
    }
}
