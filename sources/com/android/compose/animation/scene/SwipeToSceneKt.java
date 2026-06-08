package com.android.compose.animation.scene;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.UserAction;
import com.android.compose.animation.scene.content.Content;
import com.android.compose.gesture.NestedDraggableKt;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SwipeToSceneKt {
    public static final boolean enabled(DraggableHandler draggableHandler, Content content) {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = content.userActions$delegate;
        DragControllerImpl dragControllerImpl = draggableHandler.dragController;
        if (dragControllerImpl == null || !dragControllerImpl.isDrivingTransition()) {
            Orientation orientation = draggableHandler.orientation;
            if (((Map) parcelableSnapshotMutableState.getValue()).isEmpty()) {
                return false;
            }
            Set<UserAction.Resolved> setKeySet = ((Map) parcelableSnapshotMutableState.getValue()).keySet();
            if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
                return false;
            }
            for (UserAction.Resolved resolved : setKeySet) {
                if (!(resolved instanceof Swipe.Resolved) || ((Swipe.Resolved) resolved).direction.getOrientation() != orientation) {
                }
            }
            return false;
        }
        return true;
    }

    public static final Modifier swipeToScene(Modifier modifier, DraggableHandler draggableHandler) {
        Content contentContentForUserActions$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout = draggableHandler.layoutImpl.contentForUserActions$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        boolean zEnabled = enabled(draggableHandler, contentContentForUserActions$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout);
        return NestedDraggableKt.nestedDraggable(modifier, draggableHandler, draggableHandler.orientation, draggableHandler.overscrollEffect, zEnabled, zEnabled && ((Boolean) contentContentForUserActions$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout.nestedScrollControlState.isOuterScrollAllowed$delegate.getValue()).booleanValue());
    }
}
