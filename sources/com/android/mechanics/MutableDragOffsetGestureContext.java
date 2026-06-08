package com.android.mechanics;

import com.android.mechanics.spec.InputDirection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface MutableDragOffsetGestureContext {
    InputDirection getDirection();

    float getDragOffset();

    void setDragOffset(float f);
}
