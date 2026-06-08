package com.android.compose.animation.scene.content;

import androidx.compose.foundation.OverscrollFactory;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.Ancestor;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.Element;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl;
import com.android.compose.animation.scene.NestedSceneTransitionLayoutState;
import com.android.compose.animation.scene.SceneTransitionLayoutImpl;
import com.android.compose.animation.scene.SceneTransitionLayoutState;
import com.android.compose.gesture.NestedScrollControlState;
import com.android.compose.ui.graphics.ContainerState;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function3;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Content {
    public final boolean alwaysCompose;
    public final ContainerState containerState;
    public final ParcelableSnapshotMutableState content$delegate;
    public final ParcelableSnapshotMutableLongState globalZIndex$delegate;
    public final ParcelableSnapshotMutableState horizontalEffects$delegate;
    public final ParcelableSnapshotMutableState lastFactory$delegate;
    public final SceneTransitionLayoutImpl layoutImpl;
    public final NestedScrollControlState nestedScrollControlState;
    public final ContentScopeImpl scope;
    public final ParcelableSnapshotMutableState targetSize$delegate;
    public final ParcelableSnapshotMutableState userActions$delegate;
    public final ParcelableSnapshotMutableState verticalEffects$delegate;
    public final ParcelableSnapshotMutableFloatState zIndex$delegate;

    public Content(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Function3 function3, Map map, float f, long j, OverscrollFactory overscrollFactory, boolean z) {
        SceneTransitionLayoutState sceneTransitionLayoutState;
        this.layoutImpl = sceneTransitionLayoutImpl;
        this.alwaysCompose = z;
        NestedScrollControlState nestedScrollControlState = new NestedScrollControlState();
        nestedScrollControlState.isOuterScrollAllowed$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.TRUE);
        VarHandle.storeStoreFence();
        this.nestedScrollControlState = nestedScrollControlState;
        ContentScopeImpl contentScopeImpl = new ContentScopeImpl();
        contentScopeImpl.$$delegate_0 = sceneTransitionLayoutImpl.elementStateScope;
        contentScopeImpl.layoutImpl = sceneTransitionLayoutImpl;
        contentScopeImpl.content = this;
        contentScopeImpl.nestedScrollControlState = nestedScrollControlState;
        if (sceneTransitionLayoutImpl.ancestors.isEmpty()) {
            sceneTransitionLayoutState = sceneTransitionLayoutImpl.state;
        } else {
            List list = sceneTransitionLayoutImpl.ancestors;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(((Ancestor) list.get(i)).layoutImpl.state);
            }
            MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl = contentScopeImpl.layoutImpl.state;
            NestedSceneTransitionLayoutState nestedSceneTransitionLayoutState = new NestedSceneTransitionLayoutState();
            nestedSceneTransitionLayoutState.ancestors = arrayList;
            nestedSceneTransitionLayoutState.delegate = mutableSceneTransitionLayoutStateImpl;
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("NestedSceneTransitionLayoutState should not be used for non nested STLs");
            }
            VarHandle.storeStoreFence();
            sceneTransitionLayoutState = nestedSceneTransitionLayoutState;
        }
        contentScopeImpl.layoutState = sceneTransitionLayoutState;
        VarHandle.storeStoreFence();
        this.scope = contentScopeImpl;
        this.containerState = new ContainerState();
        this.content$delegate = SnapshotStateKt.mutableStateOf$default(function3);
        this.targetSize$delegate = SnapshotStateKt.mutableStateOf$default(IntSize.m760boximpl(Element.SizeUnspecified));
        this.userActions$delegate = SnapshotStateKt.mutableStateOf$default(map);
        this.zIndex$delegate = new ParcelableSnapshotMutableFloatState(f);
        this.globalZIndex$delegate = new ParcelableSnapshotMutableLongState(j);
        this.lastFactory$delegate = SnapshotStateKt.mutableStateOf$default(overscrollFactory);
        this.verticalEffects$delegate = SnapshotStateKt.mutableStateOf$default(new ContentEffects(overscrollFactory));
        this.horizontalEffects$delegate = SnapshotStateKt.mutableStateOf$default(new ContentEffects(overscrollFactory));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void AlwaysComposedContent(boolean r7, kotlin.jvm.functions.Function2 r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.content.Content.AlwaysComposedContent(boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    public final void Content(int i, Composer composer, Modifier modifier, boolean z) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-46060985);
        int i2 = i | (composerStartRestartGroup.changed(modifier) ? 4 : 2) | (composerStartRestartGroup.changed(z) ? 32 : 16) | (composerStartRestartGroup.changed(this) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128);
        int i3 = 0;
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.compose.animation.scene.content.Content.Content (Content.kt:178)");
            }
            boolean zIsElevationPossible$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout = this.layoutImpl.state.isElevationPossible$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(null, getKey());
            Content$$ExternalSyntheticLambda0 content$$ExternalSyntheticLambda0 = new Content$$ExternalSyntheticLambda0(i3);
            content$$ExternalSyntheticLambda0.f$0 = modifier;
            content$$ExternalSyntheticLambda0.f$1 = this;
            content$$ExternalSyntheticLambda0.f$2 = zIsElevationPossible$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1061839624, true, content$$ExternalSyntheticLambda0, composerStartRestartGroup, 54);
            if (this.alwaysCompose) {
                composerStartRestartGroup.startReplaceGroup(-2107291240);
                AlwaysComposedContent(z, composableLambdaRememberComposableLambda, composerStartRestartGroup, (i2 & 896) | ((i2 >> 3) & 14) | 48);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-2107219878);
                ((ComposableLambdaImpl) composableLambdaRememberComposableLambda).invoke((Object) composerStartRestartGroup, (Object) 6);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Content$$ExternalSyntheticLambda0 content$$ExternalSyntheticLambda02 = new Content$$ExternalSyntheticLambda0(i4);
            content$$ExternalSyntheticLambda02.f$1 = this;
            content$$ExternalSyntheticLambda02.f$0 = modifier;
            content$$ExternalSyntheticLambda02.f$2 = z;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(content$$ExternalSyntheticLambda02);
        }
    }

    public abstract ContentKey getKey();
}
