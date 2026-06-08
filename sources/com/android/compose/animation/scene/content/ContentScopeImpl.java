package com.android.compose.animation.scene.content;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LookaheadScope;
import com.android.compose.animation.scene.Ancestor;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.ElementKt;
import com.android.compose.animation.scene.ElementStateScopeImpl;
import com.android.compose.animation.scene.MovableElementKt;
import com.android.compose.animation.scene.SceneTransitionLayoutImpl;
import com.android.compose.animation.scene.SceneTransitionLayoutKt;
import com.android.compose.animation.scene.SceneTransitionLayoutState;
import com.android.compose.gesture.NestedScrollControlState;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContentScopeImpl implements ContentScope {
    public /* synthetic */ ElementStateScopeImpl $$delegate_0;
    public Content content;
    public SceneTransitionLayoutImpl layoutImpl;
    public SceneTransitionLayoutState layoutState;
    public NestedScrollControlState nestedScrollControlState;

    @Override // com.android.compose.animation.scene.BaseContentScope
    public final void Element(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        int i2;
        ElementKey elementKey2;
        Modifier modifier2;
        Function3 function32;
        Composer composerStartRestartGroup = composer.startRestartGroup(-683388083);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(elementKey) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.compose.animation.scene.content.ContentScopeImpl.Element (Content.kt:331)");
            }
            elementKey2 = elementKey;
            modifier2 = modifier;
            function32 = function3;
            MovableElementKt.Element(this.layoutImpl, this.content, elementKey2, modifier2, function32, composerStartRestartGroup, (i2 << 6) & 65408);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            elementKey2 = elementKey;
            modifier2 = modifier;
            function32 = function3;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ContentScopeImpl$$ExternalSyntheticLambda1 contentScopeImpl$$ExternalSyntheticLambda1 = new ContentScopeImpl$$ExternalSyntheticLambda1(1);
            contentScopeImpl$$ExternalSyntheticLambda1.f$0 = this;
            contentScopeImpl$$ExternalSyntheticLambda1.f$1 = elementKey2;
            contentScopeImpl$$ExternalSyntheticLambda1.f$2 = modifier2;
            contentScopeImpl$$ExternalSyntheticLambda1.f$3 = function32;
            contentScopeImpl$$ExternalSyntheticLambda1.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(contentScopeImpl$$ExternalSyntheticLambda1);
        }
    }

    @Override // com.android.compose.animation.scene.BaseContentScope
    public final void ElementWithValues(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        int i2;
        ElementKey elementKey2;
        Modifier modifier2;
        Function3 function32;
        Composer composerStartRestartGroup = composer.startRestartGroup(1717342069);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(elementKey) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.compose.animation.scene.content.ContentScopeImpl.ElementWithValues (Content.kt:340)");
            }
            elementKey2 = elementKey;
            modifier2 = modifier;
            function32 = function3;
            MovableElementKt.ElementWithValues(this.layoutImpl, this.content, elementKey2, modifier2, function32, composerStartRestartGroup, (i2 << 6) & 65408);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            elementKey2 = elementKey;
            modifier2 = modifier;
            function32 = function3;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ContentScopeImpl$$ExternalSyntheticLambda1 contentScopeImpl$$ExternalSyntheticLambda1 = new ContentScopeImpl$$ExternalSyntheticLambda1(0);
            contentScopeImpl$$ExternalSyntheticLambda1.f$0 = this;
            contentScopeImpl$$ExternalSyntheticLambda1.f$1 = elementKey2;
            contentScopeImpl$$ExternalSyntheticLambda1.f$2 = modifier2;
            contentScopeImpl$$ExternalSyntheticLambda1.f$3 = function32;
            contentScopeImpl$$ExternalSyntheticLambda1.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(contentScopeImpl$$ExternalSyntheticLambda1);
        }
    }

    @Override // com.android.compose.animation.scene.ContentScope
    public final void NestedSceneTransitionLayout(SceneTransitionLayoutState sceneTransitionLayoutState, Modifier modifier, Function1 function1, Composer composer, int i) {
        int i2;
        ContentScopeImpl contentScopeImpl;
        SceneTransitionLayoutState sceneTransitionLayoutState2;
        Modifier modifier2;
        Function1 function12;
        Composer composerStartRestartGroup = composer.startRestartGroup(1520784719);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(sceneTransitionLayoutState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.compose.animation.scene.content.ContentScopeImpl.NestedSceneTransitionLayout (Content.kt:384)");
            }
            int i3 = (i2 & 14) | 384 | (i2 & 112);
            int i4 = i2 << 3;
            contentScopeImpl = this;
            sceneTransitionLayoutState2 = sceneTransitionLayoutState;
            modifier2 = modifier;
            function12 = function1;
            contentScopeImpl.NestedSceneTransitionLayoutForTesting(sceneTransitionLayoutState2, modifier2, function12, composerStartRestartGroup, i3 | (i4 & 7168) | (i4 & 57344));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            contentScopeImpl = this;
            sceneTransitionLayoutState2 = sceneTransitionLayoutState;
            modifier2 = modifier;
            function12 = function1;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ContentScopeImpl$$ExternalSyntheticLambda0 contentScopeImpl$$ExternalSyntheticLambda0 = new ContentScopeImpl$$ExternalSyntheticLambda0(1);
            contentScopeImpl$$ExternalSyntheticLambda0.f$0 = contentScopeImpl;
            contentScopeImpl$$ExternalSyntheticLambda0.f$1 = sceneTransitionLayoutState2;
            contentScopeImpl$$ExternalSyntheticLambda0.f$2 = modifier2;
            contentScopeImpl$$ExternalSyntheticLambda0.f$4 = function12;
            contentScopeImpl$$ExternalSyntheticLambda0.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(contentScopeImpl$$ExternalSyntheticLambda0);
        }
    }

    public final void NestedSceneTransitionLayoutForTesting(SceneTransitionLayoutState sceneTransitionLayoutState, Modifier modifier, Function1 function1, Composer composer, int i) {
        int i2;
        int i3;
        Content content = this.content;
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.layoutImpl;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1598391677);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(sceneTransitionLayoutState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(null) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.compose.animation.scene.content.ContentScopeImpl.NestedSceneTransitionLayoutForTesting (Content.kt:394)");
            }
            boolean zChanged = composerStartRestartGroup.changed(content.getKey()) | composerStartRestartGroup.changed(sceneTransitionLayoutImpl) | composerStartRestartGroup.changed(sceneTransitionLayoutImpl.ancestors);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                List list = sceneTransitionLayoutImpl.ancestors;
                ContentKey key = content.getKey();
                Ancestor ancestor = new Ancestor();
                ancestor.layoutImpl = sceneTransitionLayoutImpl;
                ancestor.inContent = key;
                VarHandle.storeStoreFence();
                objRememberedValue = CollectionsKt.plus(list, ancestor);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Map map = sceneTransitionLayoutImpl.elements;
            LookaheadScope lookaheadScope = sceneTransitionLayoutImpl._lookaheadScope;
            lookaheadScope.getClass();
            i3 = 0;
            SceneTransitionLayoutKt.SceneTransitionLayoutForTesting(sceneTransitionLayoutState, modifier, null, null, 0.0f, map, (List) objRememberedValue, lookaheadScope, sceneTransitionLayoutImpl.implicitTestTags, function1, composerStartRestartGroup, ((i2 << 9) & 458752) | (i2 & 126), (i2 >> 9) & 14, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i3 = 0;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ContentScopeImpl$$ExternalSyntheticLambda0 contentScopeImpl$$ExternalSyntheticLambda0 = new ContentScopeImpl$$ExternalSyntheticLambda0(i3);
            contentScopeImpl$$ExternalSyntheticLambda0.f$0 = this;
            contentScopeImpl$$ExternalSyntheticLambda0.f$1 = sceneTransitionLayoutState;
            contentScopeImpl$$ExternalSyntheticLambda0.f$2 = modifier;
            contentScopeImpl$$ExternalSyntheticLambda0.f$4 = function1;
            contentScopeImpl$$ExternalSyntheticLambda0.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(contentScopeImpl$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.compose.animation.scene.BaseContentScope
    public final Modifier element(Modifier modifier, ElementKey elementKey) {
        return ElementKt.element(modifier, this.layoutImpl, this.content, elementKey);
    }

    @Override // com.android.compose.animation.scene.BaseContentScope
    public final SceneTransitionLayoutState getLayoutState() {
        return this.layoutState;
    }
}
