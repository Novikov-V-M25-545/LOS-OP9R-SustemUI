package com.android.mechanics.impl;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.AppCompatTextHelper$$ExternalSyntheticOutline0;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.mechanics.spring.SpringParameters;
import com.android.mechanics.spring.SpringState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DiscontinuityAnimation {
    public static final DiscontinuityAnimation None = new DiscontinuityAnimation(SpringState.AtRest, SpringParameters.Snap, 0);
    public final long springParameters;
    public final long springStartState;
    public final long springStartTimeNanos;

    public DiscontinuityAnimation(long j, long j2, long j3) {
        this.springStartState = j;
        this.springParameters = j2;
        this.springStartTimeNanos = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiscontinuityAnimation)) {
            return false;
        }
        DiscontinuityAnimation discontinuityAnimation = (DiscontinuityAnimation) obj;
        return SpringState.m899equalsimpl0(this.springStartState, discontinuityAnimation.springStartState) && SpringParameters.m896equalsimpl0(this.springParameters, discontinuityAnimation.springParameters) && this.springStartTimeNanos == discontinuityAnimation.springStartTimeNanos;
    }

    public final int hashCode() {
        int i = SpringState.$r8$clinit;
        int iHashCode = Long.hashCode(this.springStartState) * 31;
        int i2 = SpringParameters.$r8$clinit;
        return Long.hashCode(this.springStartTimeNanos) + Scale$$ExternalSyntheticOutline0.m(iHashCode, 31, this.springParameters);
    }

    public final String toString() {
        long j = this.springStartState;
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.springStartTimeNanos, ")", TrackGroup$$ExternalSyntheticOutline0.m("DiscontinuityAnimation(springStartState=", AppCompatTextHelper$$ExternalSyntheticOutline0.m("MechanicsSpringState(displacement=", SpringState.m900getDisplacementimpl(j), ", velocity=", SpringState.m901getVelocityimpl(j), ")"), ", springParameters=", SpringParameters.m898toStringimpl(this.springParameters), ", springStartTimeNanos="));
    }
}
