package com.android.mechanics.view;

import com.android.mechanics.spec.InputDirection;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DistanceGestureContext {
    public List callbacks;
    public InputDirection direction;
    public float directionChangeSlop;
    public float dragOffset;
    public float furthestDragOffset;
}
