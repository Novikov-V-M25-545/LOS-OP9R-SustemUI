package com.android.compose.animation.scene;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TransitionKey extends Key {
    public static final TransitionKey PredictiveBack = new TransitionKey("PredictiveBack");

    public TransitionKey(String str) {
        super(new Object(), str);
    }

    @Override // com.android.compose.animation.scene.Key
    public final String toString() {
        return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("TransitionKey(debugName=", this.debugName, ")");
    }
}
