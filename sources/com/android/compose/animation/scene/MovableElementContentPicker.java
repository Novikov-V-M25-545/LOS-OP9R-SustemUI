package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MovableElementContentPicker implements StaticElementContentPicker {
    public Set contents;

    @Override // com.android.compose.animation.scene.ElementContentPicker
    public final ContentKey contentDuringTransition(TransitionState.Transition transition, long j, long j2) {
        Set set = this.contents;
        ContentKey contentKey = transition.toContent;
        ContentKey contentKey2 = transition.fromContent;
        if (set.contains(contentKey)) {
            return contentKey;
        }
        if (this.contents.contains(contentKey2)) {
            return contentKey2;
        }
        throw new IllegalStateException(("Neither " + contentKey2 + " nor " + contentKey + " are in contents. This transition should not have been used for this element.").toString());
    }
}
