package com.android.compose.animation.scene;

import androidx.compose.ui.input.pointer.PointerType;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.SwipeDirection;
import com.android.compose.animation.scene.SwipeSource;
import com.android.compose.animation.scene.UserAction;
import com.android.compose.animation.scene.UserActionResult;
import com.android.compose.animation.scene.content.Content;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Swipes {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r4v10, types: [int] */
    /* JADX WARN: Type inference failed for: r4v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static UserActionResult findActionResultBestMatch(Content content, Swipe.Resolved resolved) {
        ?? r1 = -2147483648;
        UserActionResult userActionResult = null;
        for (Map.Entry entry : ((Map) content.userActions$delegate.getValue()).entrySet()) {
            UserAction.Resolved resolved2 = (UserAction.Resolved) entry.getKey();
            UserActionResult userActionResult2 = (UserActionResult) entry.getValue();
            if (resolved2 instanceof Swipe.Resolved) {
                Swipe.Resolved resolved3 = (Swipe.Resolved) resolved2;
                PointerType pointerType = resolved3.pointerType;
                SwipeSource.Resolved resolved4 = resolved3.fromSource;
                SwipeDirection.Resolved resolved5 = resolved3.direction;
                SwipeDirection.Resolved resolved6 = resolved.direction;
                PointerType pointerType2 = resolved.pointerType;
                SwipeSource.Resolved resolved7 = resolved.fromSource;
                if (resolved5 == resolved6 && resolved3.pointerCount == resolved.pointerCount && (resolved4 == null || resolved4.equals(resolved7))) {
                    if (pointerType == null || pointerType.equals(pointerType2)) {
                        if (userActionResult2 instanceof UserActionResult.HideOverlay ? content.layoutImpl.state.getCurrentOverlays().contains(((UserActionResult.HideOverlay) userActionResult2).overlay) : true) {
                            ?? AreEqual = Intrinsics.areEqual(resolved4, resolved7);
                            boolean zAreEqual = Intrinsics.areEqual(pointerType, pointerType2);
                            if (AreEqual != 0 && zAreEqual) {
                                return userActionResult2;
                            }
                            if (zAreEqual) {
                                AreEqual++;
                            }
                            if (AreEqual > r1) {
                                userActionResult = userActionResult2;
                                r1 = AreEqual;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        return userActionResult;
    }
}
