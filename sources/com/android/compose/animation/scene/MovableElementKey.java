package com.android.compose.animation.scene;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MovableElementKey extends ElementKey {
    public final StaticElementContentPicker contentPicker;

    public /* synthetic */ MovableElementKey(String str, StaticElementContentPicker staticElementContentPicker, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, staticElementContentPicker, (i & 4) != 0 ? new Object() : obj);
    }

    @Override // com.android.compose.animation.scene.ElementKey
    public final ElementContentPicker getContentPicker() {
        return this.contentPicker;
    }

    @Override // com.android.compose.animation.scene.ElementKey, com.android.compose.animation.scene.Key
    public final String toString() {
        return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("MovableElementKey(debugName=", this.debugName, ")");
    }

    public MovableElementKey(String str, StaticElementContentPicker staticElementContentPicker, Object obj) {
        super(str, obj, staticElementContentPicker, false, 8, null);
        this.contentPicker = staticElementContentPicker;
    }

    public /* synthetic */ MovableElementKey(String str, Set set, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, set, (i & 4) != 0 ? new Object() : obj);
    }

    public MovableElementKey(String str, Set set, Object obj) {
        MovableElementContentPicker movableElementContentPicker = new MovableElementContentPicker();
        movableElementContentPicker.contents = set;
        VarHandle.storeStoreFence();
        this(str, movableElementContentPicker, obj);
    }
}
