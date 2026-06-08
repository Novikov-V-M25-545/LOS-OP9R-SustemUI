package com.android.compose.animation.scene;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class ElementKey extends Key implements ElementMatcher {
    public final ElementContentPicker contentPicker;
    public final boolean placeAllCopies;
    public final String testTag;

    public /* synthetic */ ElementKey(String str, Object obj, ElementContentPicker elementContentPicker, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? new Object() : obj, (i & 4) != 0 ? HighestZIndexContentPicker.INSTANCE : elementContentPicker, (i & 8) != 0 ? false : z);
    }

    public ElementContentPicker getContentPicker() {
        return this.contentPicker;
    }

    @Override // com.android.compose.animation.scene.ElementMatcher
    public final boolean matches(ElementKey elementKey, ContentKey contentKey) {
        return Intrinsics.areEqual(elementKey, this);
    }

    @Override // com.android.compose.animation.scene.Key
    public String toString() {
        return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("ElementKey(debugName=", this.debugName, ")");
    }

    public ElementKey(String str, Object obj, ElementContentPicker elementContentPicker, boolean z) {
        super(obj, str);
        this.contentPicker = elementContentPicker;
        this.placeAllCopies = z;
        this.testTag = AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("element:", str);
    }

    public static /* synthetic */ void getTestTag$annotations() {
    }
}
