package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.material3.SliderState;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.Ref;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import com.android.compose.animation.ExpandableControllerImpl;
import com.android.compose.animation.ExpandableControllerKt;
import com.android.compose.animation.ExpandableKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutStateKt;
import com.android.compose.animation.scene.SceneTransitions;
import com.android.systemui.bouncer.ui.composable.ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.media.remedia.shared.model.MediaColorScheme;
import com.android.systemui.media.remedia.shared.model.MediaSessionState;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.media.remedia.ui.viewmodel.MediaDeviceChipViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaPlayPauseActionViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MediaKt {
    public static final void Card(MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1, MediaPresentationStyle mediaPresentationStyle, Modifier modifier, Composer composer, int i) {
        Composer composer2;
        long j;
        long j2;
        long j3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1600625486);
        int i2 = i | (composerStartRestartGroup.changed(mediaViewModel$cards$2$1$1) ? 4 : 2) | (composerStartRestartGroup.changed(mediaPresentationStyle.ordinal()) ? 32 : 16) | (composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.Card (Media.kt:335)");
            }
            SceneKey scene = toScene(mediaPresentationStyle);
            SceneTransitions sceneTransitions = Media.Transitions;
            SceneTransitions sceneTransitions2 = SceneTransitions.Empty;
            MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImplRememberMutableSceneTransitionLayoutState = SceneTransitionLayoutStateKt.rememberMutableSceneTransitionLayoutState(scene, sceneTransitions, null, null, null, null, null, composerStartRestartGroup, 64, 1020);
            MediaColorScheme mediaColorScheme = mediaViewModel$cards$2$1$1.$session.$dataModel.colorScheme;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.rememberAnimatedColorScheme (Media.kt:405)");
            }
            Color colorM434boximpl = mediaColorScheme != null ? Color.m434boximpl(mediaColorScheme.primary) : null;
            if (colorM434boximpl == null) {
                composerStartRestartGroup.startReplaceGroup(844016429);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                }
                ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j = colorScheme.primaryFixed;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(844014879);
                composerStartRestartGroup.endReplaceGroup();
                j = colorM434boximpl.value;
            }
            Color colorM434boximpl2 = mediaColorScheme != null ? Color.m434boximpl(mediaColorScheme.onPrimary) : null;
            if (colorM434boximpl2 == null) {
                composerStartRestartGroup.startReplaceGroup(844019311);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                }
                ColorScheme colorScheme2 = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j2 = colorScheme2.onPrimaryFixed;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(844017699);
                composerStartRestartGroup.endReplaceGroup();
                j2 = colorM434boximpl2.value;
            }
            Color colorM434boximpl3 = mediaColorScheme != null ? Color.m434boximpl(mediaColorScheme.background) : null;
            if (colorM434boximpl3 == null) {
                composerStartRestartGroup.startReplaceGroup(844022314);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                }
                ColorScheme colorScheme3 = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j3 = colorScheme3.onSurface;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(844020671);
                composerStartRestartGroup.endReplaceGroup();
                j3 = colorM434boximpl3.value;
            }
            long j4 = j3;
            State stateM11animateColorAsStateeuL9pac = SingleValueAnimationKt.m11animateColorAsStateeuL9pac(j, null, null, composerStartRestartGroup, 0, 14);
            State stateM11animateColorAsStateeuL9pac2 = SingleValueAnimationKt.m11animateColorAsStateeuL9pac(j2, null, null, composerStartRestartGroup, 0, 14);
            State stateM11animateColorAsStateeuL9pac3 = SingleValueAnimationKt.m11animateColorAsStateeuL9pac(j4, null, null, composerStartRestartGroup, 0, 14);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            Object obj = objRememberedValue;
            if (objRememberedValue == companion.getEmpty()) {
                MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$1 = new MediaKt$rememberAnimatedColorScheme$1$1();
                mediaKt$rememberAnimatedColorScheme$1$1.$animatedPrimary$delegate = stateM11animateColorAsStateeuL9pac;
                mediaKt$rememberAnimatedColorScheme$1$1.$animatedOnPrimary$delegate = stateM11animateColorAsStateeuL9pac2;
                mediaKt$rememberAnimatedColorScheme$1$1.$animatedBackground$delegate = stateM11animateColorAsStateeuL9pac3;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(mediaKt$rememberAnimatedColorScheme$1$1);
                obj = mediaKt$rememberAnimatedColorScheme$1$1;
            }
            MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$12 = (MediaKt$rememberAnimatedColorScheme$1$1) obj;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            boolean zChanged = ((i2 & 112) == 32) | composerStartRestartGroup.changed(mutableSceneTransitionLayoutStateImplRememberMutableSceneTransitionLayoutState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new MediaKt$Card$1$1(mutableSceneTransitionLayoutStateImplRememberMutableSceneTransitionLayoutState, mediaPresentationStyle, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(composerStartRestartGroup, mediaPresentationStyle, (Function2) objRememberedValue2);
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM326constructorimpl = Updater.m326constructorimpl(composerStartRestartGroup);
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
            if (Intrinsics.areEqual(mutableSceneTransitionLayoutStateImplRememberMutableSceneTransitionLayoutState.getCurrentScene(), Media.Scenes.Compact)) {
                composerStartRestartGroup.startReplaceGroup(-188449418);
            } else {
                composerStartRestartGroup.startReplaceGroup(-173415472);
                CardBackground(mediaViewModel$cards$2$1$1.$session.$dataModel.background, mediaKt$rememberAnimatedColorScheme$1$12, SysuiTestTagKt.sysuiResTag(BoxScopeInstance.INSTANCE.matchParentSize(Modifier.Companion), "album_art"), composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            ExpandableControllerImpl expandableControllerImplM818rememberExpandableControllerARWlkTg = ExpandableControllerKt.m818rememberExpandableControllerARWlkTg(Color.Transparent, RectangleShapeKt.RectangleShape, 0L, null, composerStartRestartGroup, 54, 28);
            MediaKt$$ExternalSyntheticLambda14 mediaKt$$ExternalSyntheticLambda14 = new MediaKt$$ExternalSyntheticLambda14(3);
            mediaKt$$ExternalSyntheticLambda14.f$2 = mutableSceneTransitionLayoutStateImplRememberMutableSceneTransitionLayoutState;
            mediaKt$$ExternalSyntheticLambda14.f$0 = mediaViewModel$cards$2$1$1;
            mediaKt$$ExternalSyntheticLambda14.f$1 = mediaKt$rememberAnimatedColorScheme$1$12;
            VarHandle.storeStoreFence();
            ExpandableKt.Expandable(expandableControllerImplM818rememberExpandableControllerARWlkTg, null, null, null, null, true, false, ComposableLambdaKt.rememberComposableLambda(-142716232, true, mediaKt$$ExternalSyntheticLambda14, composerStartRestartGroup, 54), composerStartRestartGroup, 12779520, 94);
            Composer composer3 = composerStartRestartGroup;
            composer3.endNode();
            composer2 = composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                composer2 = composer3;
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MediaKt$$ExternalSyntheticLambda33 mediaKt$$ExternalSyntheticLambda33 = new MediaKt$$ExternalSyntheticLambda33(2);
            mediaKt$$ExternalSyntheticLambda33.f$0 = mediaViewModel$cards$2$1$1;
            mediaKt$$ExternalSyntheticLambda33.f$1 = mediaPresentationStyle;
            mediaKt$$ExternalSyntheticLambda33.f$2 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mediaKt$$ExternalSyntheticLambda33);
        }
    }

    public static final void CardBackground(Icon icon, MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$1, Modifier modifier, Composer composer, int i) {
        Icon icon2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1558670853);
        int i2 = 4;
        int i3 = (composerStartRestartGroup.changed(icon) ? 4 : 2) | i | (composerStartRestartGroup.changed(mediaKt$rememberAnimatedColorScheme$1$1) ? 32 : 16) | (composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128);
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.CardBackground (Media.kt:786)");
            }
            MediaKt$$ExternalSyntheticLambda1 mediaKt$$ExternalSyntheticLambda1 = new MediaKt$$ExternalSyntheticLambda1(i2);
            mediaKt$$ExternalSyntheticLambda1.f$0 = mediaKt$rememberAnimatedColorScheme$1$1;
            mediaKt$$ExternalSyntheticLambda1.f$1 = icon;
            VarHandle.storeStoreFence();
            icon2 = icon;
            modifier2 = modifier;
            CrossfadeKt.Crossfade(icon2, modifier2, (FiniteAnimationSpec) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-1275175327, true, mediaKt$$ExternalSyntheticLambda1, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 14) | 24576 | ((i3 >> 3) & 112), 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            icon2 = icon;
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MediaKt$$ExternalSyntheticLambda33 mediaKt$$ExternalSyntheticLambda33 = new MediaKt$$ExternalSyntheticLambda33(3);
            mediaKt$$ExternalSyntheticLambda33.f$0 = icon2;
            mediaKt$$ExternalSyntheticLambda33.f$1 = mediaKt$rememberAnimatedColorScheme$1$1;
            mediaKt$$ExternalSyntheticLambda33.f$2 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mediaKt$$ExternalSyntheticLambda33);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void CardCarousel(com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel r10, com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle r11, com.android.systemui.media.remedia.ui.compose.MediaUiBehavior r12, kotlin.jvm.functions.Function0 r13, androidx.compose.ui.Modifier r14, androidx.compose.runtime.Composer r15, int r16) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.CardCarousel(com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel, com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle, com.android.systemui.media.remedia.ui.compose.MediaUiBehavior, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void CardCarouselContent(com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel r18, com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle r19, com.android.systemui.media.remedia.ui.compose.MediaUiBehavior r20, kotlin.jvm.functions.Function0 r21, androidx.compose.ui.Modifier r22, androidx.compose.runtime.Composer r23, int r24) {
        /*
            Method dump skipped, instruction units count: 748
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.CardCarouselContent(com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel, com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle, com.android.systemui.media.remedia.ui.compose.MediaUiBehavior, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void CardCarouselContent$lambda$20$PagerContent(androidx.compose.foundation.pager.DefaultPagerState r20, boolean r21, com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel r22, com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle r23, androidx.compose.foundation.shape.RoundedCornerShape r24, androidx.compose.foundation.OverscrollEffect r25, androidx.compose.runtime.Composer r26, int r27) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.CardCarouselContent$lambda$20$PagerContent(androidx.compose.foundation.pager.DefaultPagerState, boolean, com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel, com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle, androidx.compose.foundation.shape.RoundedCornerShape, androidx.compose.foundation.OverscrollEffect, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void CardForeground(int r18, androidx.compose.runtime.Composer r19, androidx.compose.ui.Modifier r20, com.android.compose.animation.scene.ContentScope r21, com.android.systemui.animation.Expandable r22, com.android.systemui.media.remedia.ui.compose.MediaKt$rememberAnimatedColorScheme$1$1 r23, com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1 r24, boolean r25, boolean r26) {
        /*
            Method dump skipped, instruction units count: 539
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.CardForeground(int, androidx.compose.runtime.Composer, androidx.compose.ui.Modifier, com.android.compose.animation.scene.ContentScope, com.android.systemui.animation.Expandable, com.android.systemui.media.remedia.ui.compose.MediaKt$rememberAnimatedColorScheme$1$1, com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1, boolean, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x062f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void CardForegroundContent(int r44, androidx.compose.runtime.Composer r45, androidx.compose.ui.Modifier r46, com.android.compose.animation.scene.ContentScope r47, com.android.systemui.animation.Expandable r48, com.android.systemui.media.remedia.ui.compose.MediaKt$rememberAnimatedColorScheme$1$1 r49, com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1 r50, boolean r51, boolean r52) {
        /*
            Method dump skipped, instruction units count: 1656
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.CardForegroundContent(int, androidx.compose.runtime.Composer, androidx.compose.ui.Modifier, com.android.compose.animation.scene.ContentScope, com.android.systemui.animation.Expandable, com.android.systemui.media.remedia.ui.compose.MediaKt$rememberAnimatedColorScheme$1$1, com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1, boolean, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void CardGuts(com.android.systemui.media.remedia.ui.viewmodel.MediaCardGutsViewModel r34, com.android.systemui.media.remedia.ui.compose.MediaKt$rememberAnimatedColorScheme$1$1 r35, androidx.compose.ui.Modifier r36, androidx.compose.runtime.Composer r37, int r38) {
        /*
            Method dump skipped, instruction units count: 863
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.CardGuts(com.android.systemui.media.remedia.ui.viewmodel.MediaCardGutsViewModel, com.android.systemui.media.remedia.ui.compose.MediaKt$rememberAnimatedColorScheme$1$1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void CompactCardForeground(com.android.compose.animation.scene.ContentScope r25, com.android.systemui.animation.Expandable r26, com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1 r27, androidx.compose.ui.Modifier r28, androidx.compose.runtime.Composer r29, int r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 560
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.CompactCardForeground(com.android.compose.animation.scene.ContentScope, com.android.systemui.animation.Expandable, com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void DeviceChip(MediaDeviceChipViewModel mediaDeviceChipViewModel, DeviceChipStyle deviceChipStyle, Modifier modifier, Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1686219270);
        int i2 = i | (composerStartRestartGroup.changed(mediaDeviceChipViewModel) ? 4 : 2) | (composerStartRestartGroup.changed(deviceChipStyle) ? 32 : 16) | (composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128);
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.DeviceChip (Media.kt:1197)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
            ExpandableControllerImpl expandableControllerImplM818rememberExpandableControllerARWlkTg = ExpandableControllerKt.m818rememberExpandableControllerARWlkTg(Color.Transparent, RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(12)), 0L, null, composerStartRestartGroup, 6, 28);
            Modifier modifierM128paddingqDBjuR0$default = PaddingKt.m128paddingqDBjuR0$default(modifier, 0.0f, Dp.m739constructorimpl(16), 0.0f, Dp.m739constructorimpl(0), 5, null);
            MediaKt$$ExternalSyntheticLambda14 mediaKt$$ExternalSyntheticLambda14 = new MediaKt$$ExternalSyntheticLambda14(i3);
            mediaKt$$ExternalSyntheticLambda14.f$0 = mutableInteractionSource;
            mediaKt$$ExternalSyntheticLambda14.f$1 = mediaDeviceChipViewModel;
            mediaKt$$ExternalSyntheticLambda14.f$2 = deviceChipStyle;
            VarHandle.storeStoreFence();
            ExpandableKt.Expandable(expandableControllerImplM818rememberExpandableControllerARWlkTg, modifierM128paddingqDBjuR0$default, null, null, null, true, false, ComposableLambdaKt.rememberComposableLambda(-1626726726, true, mediaKt$$ExternalSyntheticLambda14, composerStartRestartGroup, 54), composerStartRestartGroup, 12779520, 92);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MediaKt$$ExternalSyntheticLambda33 mediaKt$$ExternalSyntheticLambda33 = new MediaKt$$ExternalSyntheticLambda33(0);
            mediaKt$$ExternalSyntheticLambda33.f$0 = mediaDeviceChipViewModel;
            mediaKt$$ExternalSyntheticLambda33.f$1 = deviceChipStyle;
            mediaKt$$ExternalSyntheticLambda33.f$2 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mediaKt$$ExternalSyntheticLambda33);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Media(com.android.systemui.dagger.DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 r8, com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle r9, com.android.systemui.media.remedia.ui.compose.MediaUiBehavior r10, kotlin.jvm.functions.Function0 r11, androidx.compose.ui.Modifier r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.Media(com.android.systemui.dagger.DaggerReferenceGlobalRootComponent$ReferenceSysUIComponentImpl$SwitchingProvider$14, com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle, com.android.systemui.media.remedia.ui.compose.MediaUiBehavior, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: renamed from: Metadata-uDo3WH8, reason: not valid java name */
    public static final void m2332MetadatauDo3WH8(ContentScope contentScope, String str, String str2, long j, Modifier modifier, Composer composer, int i) {
        int i2;
        ContentScope contentScope2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(267839132);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.Metadata (Media.kt:1163)");
            }
            ElementKey elementKey = Media.Elements.Metadata;
            MediaKt$$ExternalSyntheticLambda6 mediaKt$$ExternalSyntheticLambda6 = new MediaKt$$ExternalSyntheticLambda6(i3);
            mediaKt$$ExternalSyntheticLambda6.f$2 = str;
            mediaKt$$ExternalSyntheticLambda6.f$0 = str2;
            mediaKt$$ExternalSyntheticLambda6.f$1 = j;
            VarHandle.storeStoreFence();
            contentScope2 = contentScope;
            modifier2 = modifier;
            contentScope2.Element(elementKey, modifier2, ComposableLambdaKt.rememberComposableLambda(-1797784140, true, mediaKt$$ExternalSyntheticLambda6, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 9) & 112) | 390 | ((i2 << 9) & 7168));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            contentScope2 = contentScope;
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MediaKt$$ExternalSyntheticLambda22 mediaKt$$ExternalSyntheticLambda22 = new MediaKt$$ExternalSyntheticLambda22();
            mediaKt$$ExternalSyntheticLambda22.f$0 = contentScope2;
            mediaKt$$ExternalSyntheticLambda22.f$1 = str;
            mediaKt$$ExternalSyntheticLambda22.f$2 = str2;
            mediaKt$$ExternalSyntheticLambda22.f$3 = j;
            mediaKt$$ExternalSyntheticLambda22.f$4 = modifier2;
            mediaKt$$ExternalSyntheticLambda22.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mediaKt$$ExternalSyntheticLambda22);
        }
    }

    public static final void Navigation(ContentScope contentScope, MediaNavigationViewModel mediaNavigationViewModel, boolean z, boolean z2, Modifier modifier, Composer composer, int i) {
        int i2;
        int i3;
        ContentScope contentScope2 = contentScope;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1415499072);
        int i4 = 2;
        int i5 = (composerStartRestartGroup.changed(contentScope2) ? 4 : 2) | i | (composerStartRestartGroup.changed(mediaNavigationViewModel) ? 32 : 16) | (composerStartRestartGroup.changed(z2) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR);
        if ((i & 24576) == 0) {
            i5 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if (composerStartRestartGroup.shouldExecute((i5 & 9363) != 9362, i5 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.Navigation (Media.kt:839)");
            }
            if (mediaNavigationViewModel instanceof MediaNavigationViewModel.Showing) {
                composerStartRestartGroup.startReplaceGroup(-1143509744);
                Arrangement.SpacedAligned spacedAlignedM = ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0.m(8, Arrangement.INSTANCE);
                Alignment.Companion.getClass();
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spacedAlignedM, Alignment.Companion.CenterVertically, composerStartRestartGroup, 54);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
                ComposeUiNode.Companion companion = ComposeUiNode.Companion;
                Function0 constructor = companion.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw null;
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM326constructorimpl = Updater.m326constructorimpl(composerStartRestartGroup);
                Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyRowMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
                if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                    AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
                }
                Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                if (z2) {
                    composerStartRestartGroup.startReplaceGroup(48511059);
                    i2 = i5;
                    i3 = 13378046;
                    m2334SecondaryActionV9fs2A(contentScope2, ((MediaNavigationViewModel.Showing) mediaNavigationViewModel).left, SysuiTestTagKt.sysuiResTag(Modifier.Companion, "actionPrev"), null, Media.Elements.PrevButton, 0L, composerStartRestartGroup, (i5 & 14) | 24960, 20);
                } else {
                    i2 = i5;
                    i3 = 13378046;
                    composerStartRestartGroup.startReplaceGroup(13378046);
                }
                composerStartRestartGroup.endReplaceGroup();
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
                SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
                long j = Color.White;
                SliderColors sliderColorsM292colorsq0g_0yA = SliderDefaults.m292colorsq0g_0yA(j, j, 0L, ColorKt.Color(Color.m441getRedimpl(j), Color.m440getGreenimpl(j), Color.m438getBlueimpl(j), 0.3f, Color.m439getColorSpaceimpl(j)), 0L, 0L, 0L, composerStartRestartGroup, 1012);
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(49280789);
                    ElementKey elementKey = Media.Elements.SeekBarSlider;
                    Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, null);
                    MediaKt$$ExternalSyntheticLambda14 mediaKt$$ExternalSyntheticLambda14 = new MediaKt$$ExternalSyntheticLambda14(i4);
                    mediaKt$$ExternalSyntheticLambda14.f$0 = mediaNavigationViewModel;
                    mediaKt$$ExternalSyntheticLambda14.f$1 = sliderColorsM292colorsq0g_0yA;
                    mediaKt$$ExternalSyntheticLambda14.f$2 = mutableInteractionSource;
                    VarHandle.storeStoreFence();
                    contentScope.Element(elementKey, modifierWeight$default, ComposableLambdaKt.rememberComposableLambda(-288824774, true, mediaKt$$ExternalSyntheticLambda14, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 << 9) & 7168) | 390);
                } else {
                    composerStartRestartGroup.startReplaceGroup(i3);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (z2) {
                    composerStartRestartGroup.startReplaceGroup(53489938);
                    contentScope2 = contentScope;
                    m2334SecondaryActionV9fs2A(contentScope2, ((MediaNavigationViewModel.Showing) mediaNavigationViewModel).right, SysuiTestTagKt.sysuiResTag(Modifier.Companion, "actionNext"), null, Media.Elements.NextButton, 0L, composerStartRestartGroup, (i2 & 14) | 24960, 20);
                } else {
                    contentScope2 = contentScope;
                    composerStartRestartGroup.startReplaceGroup(i3);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (!(mediaNavigationViewModel instanceof MediaNavigationViewModel.Hidden)) {
                    throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup, 1210036590);
                }
                composerStartRestartGroup.startReplaceGroup(1210212292);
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
            MediaKt$$ExternalSyntheticLambda39 mediaKt$$ExternalSyntheticLambda39 = new MediaKt$$ExternalSyntheticLambda39();
            mediaKt$$ExternalSyntheticLambda39.f$0 = contentScope2;
            mediaKt$$ExternalSyntheticLambda39.f$1 = mediaNavigationViewModel;
            mediaKt$$ExternalSyntheticLambda39.f$2 = z;
            mediaKt$$ExternalSyntheticLambda39.f$3 = z2;
            mediaKt$$ExternalSyntheticLambda39.f$4 = modifier;
            mediaKt$$ExternalSyntheticLambda39.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mediaKt$$ExternalSyntheticLambda39);
        }
    }

    /* JADX INFO: renamed from: PlayPauseAction-Y0xEhic, reason: not valid java name */
    public static final void m2333PlayPauseActionY0xEhic(ContentScope contentScope, MediaPlayPauseActionViewModel mediaPlayPauseActionViewModel, long j, long j2, Function1 function1, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        MediaKt$$ExternalSyntheticLambda24 mediaKt$$ExternalSyntheticLambda24;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1964907293);
        int i3 = i | (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | (composerStartRestartGroup.changed(mediaPlayPauseActionViewModel) ? 32 : 16) | (composerStartRestartGroup.changed(j) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changed(j2) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR) | 196608;
        if (composerStartRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            modifier2 = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.PlayPauseAction (Media.kt:1280)");
            }
            if (mediaPlayPauseActionViewModel == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    mediaKt$$ExternalSyntheticLambda24 = new MediaKt$$ExternalSyntheticLambda24(0);
                    mediaKt$$ExternalSyntheticLambda24.f$0 = contentScope;
                    mediaKt$$ExternalSyntheticLambda24.f$1 = mediaPlayPauseActionViewModel;
                    mediaKt$$ExternalSyntheticLambda24.f$2 = j;
                    mediaKt$$ExternalSyntheticLambda24.f$3 = j2;
                    mediaKt$$ExternalSyntheticLambda24.f$4 = function1;
                    mediaKt$$ExternalSyntheticLambda24.f$5 = modifier2;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(mediaKt$$ExternalSyntheticLambda24);
                }
                return;
            }
            long jM742DpSizeYgX7TsA = DpKt.m742DpSizeYgX7TsA(Dp.m739constructorimpl(72), Dp.m739constructorimpl(48));
            State stateM12animateDpAsStateAjpBEmI = AnimateAsStateKt.m12animateDpAsStateAjpBEmI(((Dp) function1.invoke(Boolean.valueOf(!mediaPlayPauseActionViewModel.state.equals(MediaSessionState.Paused.INSTANCE)))).value, null, "PlayPauseAction.cornerRadius", composerStartRestartGroup, 384, 10);
            ElementKey elementKey = Media.Elements.PlayPauseButton;
            MediaKt$$ExternalSyntheticLambda25 mediaKt$$ExternalSyntheticLambda25 = new MediaKt$$ExternalSyntheticLambda25();
            mediaKt$$ExternalSyntheticLambda25.f$0 = mediaPlayPauseActionViewModel;
            mediaKt$$ExternalSyntheticLambda25.f$1 = j;
            mediaKt$$ExternalSyntheticLambda25.f$2 = jM742DpSizeYgX7TsA;
            mediaKt$$ExternalSyntheticLambda25.f$3 = stateM12animateDpAsStateAjpBEmI;
            mediaKt$$ExternalSyntheticLambda25.f$4 = j2;
            VarHandle.storeStoreFence();
            i2 = 1;
            contentScope.Element(elementKey, modifier2, ComposableLambdaKt.rememberComposableLambda(374571723, true, mediaKt$$ExternalSyntheticLambda25, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 << 9) & 7168) | 438);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i2 = 1;
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            mediaKt$$ExternalSyntheticLambda24 = new MediaKt$$ExternalSyntheticLambda24(i2);
            mediaKt$$ExternalSyntheticLambda24.f$0 = contentScope;
            mediaKt$$ExternalSyntheticLambda24.f$1 = mediaPlayPauseActionViewModel;
            mediaKt$$ExternalSyntheticLambda24.f$2 = j;
            mediaKt$$ExternalSyntheticLambda24.f$3 = j2;
            mediaKt$$ExternalSyntheticLambda24.f$4 = function1;
            mediaKt$$ExternalSyntheticLambda24.f$5 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mediaKt$$ExternalSyntheticLambda24);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void RevealedContent(com.android.systemui.media.remedia.ui.viewmodel.MediaSettingsButtonViewModel r24, kotlin.jvm.functions.Function0 r25, androidx.compose.ui.Modifier r26, androidx.compose.runtime.Composer r27, int r28) {
        /*
            Method dump skipped, instruction units count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.RevealedContent(com.android.systemui.media.remedia.ui.viewmodel.MediaSettingsButtonViewModel, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: SecondaryAction-V-9fs2A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m2334SecondaryActionV9fs2A(com.android.compose.animation.scene.ContentScope r17, com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel r18, androidx.compose.ui.Modifier r19, java.lang.String r20, com.android.compose.animation.scene.ElementKey r21, long r22, androidx.compose.runtime.Composer r24, int r25, int r26) {
        /*
            Method dump skipped, instruction units count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.m2334SecondaryActionV9fs2A(com.android.compose.animation.scene.ContentScope, com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel, androidx.compose.ui.Modifier, java.lang.String, com.android.compose.animation.scene.ElementKey, long, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
    /* JADX INFO: renamed from: SecondaryActionContent-sW7UJKQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m2335SecondaryActionContentsW7UJKQ(com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel r21, long r22, java.lang.String r24, androidx.compose.ui.Modifier r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
        /*
            Method dump skipped, instruction units count: 532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.m2335SecondaryActionContentsW7UJKQ(com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel, long, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void SeekBarThumb(MutableInteractionSource mutableInteractionSource, SliderColors sliderColors, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(646198372);
        int i2 = i | (composerStartRestartGroup.changed(sliderColors) ? 32 : 16) | 384;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            modifier = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.SeekBarThumb (Media.kt:953)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new SnapshotStateList();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new MediaKt$SeekBarThumb$1$1(mutableInteractionSource, snapshotStateList, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(composerStartRestartGroup, mutableInteractionSource, (Function2) objRememberedValue2);
            float f = 16;
            SpacerKt.Spacer(BackgroundKt.m32backgroundbw27NRU(HoverableKt.hoverable$default(SizeKt.m141sizeVpY3zN4(modifier, Dp.m739constructorimpl(4), Dp.m739constructorimpl(f)), mutableInteractionSource), sliderColors.thumbColor, RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(f))), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MediaKt$$ExternalSyntheticLambda33 mediaKt$$ExternalSyntheticLambda33 = new MediaKt$$ExternalSyntheticLambda33(1);
            mediaKt$$ExternalSyntheticLambda33.f$0 = mutableInteractionSource;
            mediaKt$$ExternalSyntheticLambda33.f$1 = sliderColors;
            mediaKt$$ExternalSyntheticLambda33.f$2 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mediaKt$$ExternalSyntheticLambda33);
        }
    }

    /* JADX INFO: renamed from: SeekBarTrack-ugZX9yg, reason: not valid java name */
    public static final void m2336SeekBarTrackugZX9yg(SliderState sliderState, boolean z, SliderColors sliderColors, Modifier modifier, float f, float f2, float f3, Composer composer, int i) {
        int i2;
        float fM739constructorimpl;
        float f4;
        float f5;
        Object mediaKt$SeekBarTrack$1$1;
        int i3;
        Animatable animatable;
        Composer.Companion companion;
        int i4;
        Object obj;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1081949440);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(sliderState) : composerStartRestartGroup.changedInstance(sliderState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(sliderColors) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        int i5 = i2 | 1794048;
        if (composerStartRestartGroup.shouldExecute((599187 & i5) != 599186, i5 & 1)) {
            fM739constructorimpl = Dp.m739constructorimpl(20);
            float fM739constructorimpl2 = Dp.m739constructorimpl(3);
            float fM739constructorimpl3 = Dp.m739constructorimpl(8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.SeekBarTrack (Media.kt:992)");
            }
            State stateM12animateDpAsStateAjpBEmI = AnimateAsStateKt.m12animateDpAsStateAjpBEmI(z ? fM739constructorimpl2 : Dp.m739constructorimpl(0), null, "SeekBarTrack.amplitude", composerStartRestartGroup, 384, 10);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion2 = Composer.Companion;
            if (objRememberedValue == companion2.getEmpty()) {
                objRememberedValue = AnimatableKt.Animatable(0.0f, 0.01f);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Animatable animatable2 = (Animatable) objRememberedValue;
            Boolean boolValueOf = Boolean.valueOf(z);
            int i6 = 57344 & i5;
            boolean zChangedInstance = ((i5 & 3670016) == 1048576) | ((i5 & 112) == 32) | composerStartRestartGroup.changedInstance(animatable2) | (i6 == 16384);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion2.getEmpty()) {
                i3 = i5;
                animatable = animatable2;
                companion = companion2;
                f5 = fM739constructorimpl3;
                i4 = 4;
                mediaKt$SeekBarTrack$1$1 = new MediaKt$SeekBarTrack$1$1(z, animatable, fM739constructorimpl, f5, null);
                composerStartRestartGroup.updateRememberedValue(mediaKt$SeekBarTrack$1$1);
            } else {
                animatable = animatable2;
                companion = companion2;
                i4 = 4;
                i3 = i5;
                mediaKt$SeekBarTrack$1$1 = objRememberedValue2;
                f5 = fM739constructorimpl3;
            }
            EffectsKt.LaunchedEffect(composerStartRestartGroup, boolValueOf, (Function2) mediaKt$SeekBarTrack$1$1);
            boolean zChanged = ((i3 & 14) == i4 || ((i3 & 8) != 0 && composerStartRestartGroup.changedInstance(sliderState))) | ((458752 & i3) == 131072) | composerStartRestartGroup.changed(stateM12animateDpAsStateAjpBEmI) | (i6 == 16384) | composerStartRestartGroup.changedInstance(animatable) | ((i3 & 896) == 256);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue3 == companion.getEmpty()) {
                MediaKt$$ExternalSyntheticLambda45 mediaKt$$ExternalSyntheticLambda45 = new MediaKt$$ExternalSyntheticLambda45();
                mediaKt$$ExternalSyntheticLambda45.f$0 = sliderState;
                f4 = fM739constructorimpl2;
                mediaKt$$ExternalSyntheticLambda45.f$1 = f4;
                mediaKt$$ExternalSyntheticLambda45.f$2 = fM739constructorimpl;
                mediaKt$$ExternalSyntheticLambda45.f$3 = sliderColors;
                mediaKt$$ExternalSyntheticLambda45.f$4 = stateM12animateDpAsStateAjpBEmI;
                mediaKt$$ExternalSyntheticLambda45.f$5 = animatable;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(mediaKt$$ExternalSyntheticLambda45);
                obj = mediaKt$$ExternalSyntheticLambda45;
            } else {
                f4 = fM739constructorimpl2;
                obj = objRememberedValue3;
            }
            CanvasKt.Canvas(modifier, (Function1) obj, composerStartRestartGroup, (i3 >> 9) & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            fM739constructorimpl = f;
            f4 = f2;
            f5 = f3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MediaKt$$ExternalSyntheticLambda46 mediaKt$$ExternalSyntheticLambda46 = new MediaKt$$ExternalSyntheticLambda46();
            mediaKt$$ExternalSyntheticLambda46.f$0 = sliderState;
            mediaKt$$ExternalSyntheticLambda46.f$1 = z;
            mediaKt$$ExternalSyntheticLambda46.f$2 = sliderColors;
            mediaKt$$ExternalSyntheticLambda46.f$3 = modifier;
            mediaKt$$ExternalSyntheticLambda46.f$4 = fM739constructorimpl;
            mediaKt$$ExternalSyntheticLambda46.f$5 = f4;
            mediaKt$$ExternalSyntheticLambda46.f$6 = f5;
            mediaKt$$ExternalSyntheticLambda46.f$7 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mediaKt$$ExternalSyntheticLambda46);
        }
    }

    public static final Object rememberLastNonNull(Object obj, Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.rememberLastNonNull (Media.kt:1594)");
        }
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new Ref();
            composer.updateRememberedValue(objRememberedValue);
        }
        Ref ref = (Ref) objRememberedValue;
        if (obj == null) {
            obj = ref.value;
        }
        ref.value = obj;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return obj;
    }

    public static final SceneKey toScene(MediaPresentationStyle mediaPresentationStyle) {
        int iOrdinal = mediaPresentationStyle.ordinal();
        if (iOrdinal == 0) {
            SceneKey sceneKey = Media.Scenes.Default;
            return Media.Scenes.Default;
        }
        if (iOrdinal == 1) {
            SceneKey sceneKey2 = Media.Scenes.Default;
            return Media.Scenes.Large;
        }
        if (iOrdinal == 2) {
            SceneKey sceneKey3 = Media.Scenes.Default;
            return Media.Scenes.Compressed;
        }
        if (iOrdinal != 3) {
            throw new NoWhenBranchMatchedException();
        }
        SceneKey sceneKey4 = Media.Scenes.Default;
        return Media.Scenes.Compact;
    }
}
