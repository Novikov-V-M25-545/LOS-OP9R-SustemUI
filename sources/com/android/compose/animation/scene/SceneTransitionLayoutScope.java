package com.android.compose.animation.scene;

import androidx.compose.foundation.OverscrollFactory;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.compose.animation.scene.UserAction;
import com.android.compose.animation.scene.UserActionResult;
import com.android.compose.animation.scene.content.ContentEffects;
import com.android.compose.animation.scene.content.Scene;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface SceneTransitionLayoutScope {
    static void scene$default(SceneTransitionLayoutScope sceneTransitionLayoutScope, SceneKey sceneKey, Map map, Function3 function3, int i) {
        Map mapEmptyMap = (i & 2) != 0 ? MapsKt.emptyMap() : map;
        boolean z = (i & 8) == 0;
        SceneTransitionLayoutImpl$updateContents$1 sceneTransitionLayoutImpl$updateContents$1 = (SceneTransitionLayoutImpl$updateContents$1) sceneTransitionLayoutScope;
        Ref$IntRef ref$IntRef = sceneTransitionLayoutImpl$updateContents$1.$zIndex;
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = sceneTransitionLayoutImpl$updateContents$1.this$0;
        SnapshotStateMap snapshotStateMap = sceneTransitionLayoutImpl.scenes;
        if (sceneTransitionLayoutImpl$updateContents$1.$overlaysDefined.element) {
            throw new IllegalArgumentException("all scenes must be defined before overlays");
        }
        sceneTransitionLayoutImpl$updateContents$1.$scenesToRemove.remove(sceneKey);
        LayoutDirection layoutDirection = sceneTransitionLayoutImpl$updateContents$1.$layoutDirection;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapEmptyMap.size()));
        for (Map.Entry entry : mapEmptyMap.entrySet()) {
            linkedHashMap.put(((UserAction) entry.getKey()).resolve$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(layoutDirection), entry.getValue());
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            UserAction.Resolved resolved = (UserAction.Resolved) entry2.getKey();
            UserActionResult userActionResult = (UserActionResult) entry2.getValue();
            if (userActionResult instanceof UserActionResult.ChangeScene) {
                UserActionResult.ChangeScene changeScene = (UserActionResult.ChangeScene) userActionResult;
                if (Intrinsics.areEqual(sceneKey, changeScene.toScene)) {
                    throw new IllegalStateException("Transition to the same scene is not supported. ".concat("Content " + sceneKey + ", action " + resolved + ", result " + changeScene + ".").toString());
                }
            } else if (!(userActionResult instanceof UserActionResult.ShowOverlay) && !(userActionResult instanceof UserActionResult.HideOverlay)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        Scene scene = (Scene) snapshotStateMap.get(sceneKey);
        long j = sceneTransitionLayoutImpl$updateContents$1.$parentZIndex;
        int i2 = ref$IntRef.element + 1;
        ref$IntRef.element = i2;
        int size = sceneTransitionLayoutImpl.ancestors.size();
        if (size < 0 || size >= 6) {
            throw new IllegalArgumentException("NestingDepth of STLs can be at most 5.");
        }
        if (1 > i2 || i2 >= 1000) {
            throw new IllegalArgumentException("A scene can have at most 999 contents.");
        }
        long jPow = (((long) Math.pow(10.0d, (5 - size) * 3)) * ((long) i2)) + j;
        OverscrollFactory overscrollFactory = sceneTransitionLayoutImpl$updateContents$1.$defaultEffectFactory;
        if (scene == null) {
            Scene scene2 = new Scene(sceneTransitionLayoutImpl, function3, linkedHashMap, ref$IntRef.element, jPow, overscrollFactory, z);
            scene2.key = sceneKey;
            VarHandle.storeStoreFence();
            snapshotStateMap.put(sceneKey, scene2);
            if (z) {
                List arrayList = sceneTransitionLayoutImpl.scenesToAlwaysCompose;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    sceneTransitionLayoutImpl.scenesToAlwaysCompose = arrayList;
                }
                arrayList.add(scene2);
                return;
            }
            return;
        }
        if (z != scene.alwaysCompose) {
            throw new IllegalStateException("scene.alwaysCompose can not change");
        }
        scene.content$delegate.setValue(function3);
        scene.userActions$delegate.setValue(linkedHashMap);
        scene.zIndex$delegate.setFloatValue(ref$IntRef.element);
        scene.globalZIndex$delegate.setLongValue(jPow);
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = scene.lastFactory$delegate;
        if (Intrinsics.areEqual(overscrollFactory, (OverscrollFactory) parcelableSnapshotMutableState.getValue())) {
            return;
        }
        parcelableSnapshotMutableState.setValue(overscrollFactory);
        scene.verticalEffects$delegate.setValue(new ContentEffects(overscrollFactory));
        scene.horizontalEffects$delegate.setValue(new ContentEffects(overscrollFactory));
    }
}
