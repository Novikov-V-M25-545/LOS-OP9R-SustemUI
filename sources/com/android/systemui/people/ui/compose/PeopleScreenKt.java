package com.android.systemui.people.ui.compose;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$imePadding$$inlined$windowInsetsPadding$1;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.SwitchKt$$ExternalSyntheticOutline0;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.systemui.bouncer.ui.composable.ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.people.ui.viewmodel.PeopleTileViewModel;
import com.android.systemui.people.ui.viewmodel.PeopleViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PeopleScreenKt {
    public static final float PeopleSpacePadding = Dp.m739constructorimpl(24);

    public static final void ConversationList(int i, List list, Function1 function1, Modifier modifier, Composer composer, int i2) {
        Modifier modifier2;
        int i3;
        float f;
        Composer composerStartRestartGroup = composer.startRestartGroup(2007697085);
        int i4 = (i2 & 6) == 0 ? (composerStartRestartGroup.changed(i) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function1) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        int i5 = i4 | 3072;
        if (composerStartRestartGroup.shouldExecute((i5 & 1171) != 1170, i5 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.people.ui.compose.ConversationList (PeopleScreen.kt:148)");
            }
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.people_space_widget_radius, composerStartRestartGroup, 0);
            float fM739constructorimpl = Dp.m739constructorimpl(4);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0.m(2, Arrangement.INSTANCE), Alignment.Companion.getStart(), composerStartRestartGroup, 6);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, measurePolicyColumnMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, i);
            Modifier modifierM128paddingqDBjuR0$default = PaddingKt.m128paddingqDBjuR0$default(companion, Dp.m739constructorimpl(16), 0.0f, 0.0f, Dp.m739constructorimpl(8), 6, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextStyle textStyle = typography.labelLarge;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextKt.m310TextNvy7gAk(strStringResource, modifierM128paddingqDBjuR0$default, colorScheme.primary, 0L, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerStartRestartGroup, 48, 0, 131064);
            composerStartRestartGroup.startReplaceGroup(-1717009332);
            int i6 = 0;
            for (Object obj : list) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                PeopleTileViewModel peopleTileViewModel = (PeopleTileViewModel) obj;
                composerStartRestartGroup.startMovableGroup(-450163434, peopleTileViewModel.key.toString());
                int i8 = i5;
                float f2 = i6 == 0 ? fDimensionResource : fM739constructorimpl;
                if (i6 == list.size() - 1) {
                    i3 = i8;
                    f = fDimensionResource;
                } else {
                    i3 = i8;
                    f = fM739constructorimpl;
                }
                m2341Tilevz2T9sI(peopleTileViewModel, function1, f2, f, null, composerStartRestartGroup, (i3 >> 3) & 112);
                composerStartRestartGroup.endMovableGroup();
                i5 = i3;
                i6 = i7;
            }
            if (AnimatedContentKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = companion;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PeopleScreenKt$$ExternalSyntheticLambda3 peopleScreenKt$$ExternalSyntheticLambda3 = new PeopleScreenKt$$ExternalSyntheticLambda3();
            peopleScreenKt$$ExternalSyntheticLambda3.f$0 = i;
            peopleScreenKt$$ExternalSyntheticLambda3.f$1 = list;
            peopleScreenKt$$ExternalSyntheticLambda3.f$2 = function1;
            peopleScreenKt$$ExternalSyntheticLambda3.f$3 = modifier2;
            peopleScreenKt$$ExternalSyntheticLambda3.f$4 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(peopleScreenKt$$ExternalSyntheticLambda3);
        }
    }

    public static final void PeopleScreen(PeopleViewModel peopleViewModel, Function1 function1, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1150087777);
        int i3 = i | (composerStartRestartGroup.changedInstance(peopleViewModel) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function1) ? 32 : 16);
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.people.ui.compose.PeopleScreen (PeopleScreen.kt:67)");
            }
            MutableState mutableStateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(peopleViewModel.priorityTiles, composerStartRestartGroup);
            MutableState mutableStateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(peopleViewModel.recentTiles, composerStartRestartGroup);
            ReadonlyStateFlow readonlyStateFlow = peopleViewModel.result;
            boolean zChangedInstance = ((i3 & 112) == 32) | composerStartRestartGroup.changedInstance(peopleViewModel);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new PeopleScreenKt$PeopleScreen$1$1(peopleViewModel, function1, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(composerStartRestartGroup, readonlyStateFlow, (Function2) objRememberedValue);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j = colorScheme.background;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null);
            PeopleScreenKt$$ExternalSyntheticLambda0 peopleScreenKt$$ExternalSyntheticLambda0 = new PeopleScreenKt$$ExternalSyntheticLambda0(i4);
            peopleScreenKt$$ExternalSyntheticLambda0.f$0 = peopleViewModel;
            peopleScreenKt$$ExternalSyntheticLambda0.f$1 = mutableStateCollectAsStateWithLifecycle;
            peopleScreenKt$$ExternalSyntheticLambda0.f$2 = mutableStateCollectAsStateWithLifecycle2;
            VarHandle.storeStoreFence();
            i2 = 1;
            SurfaceKt.m300SurfaceT9BRK9s(modifierFillMaxSize$default, null, j, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1665605340, true, peopleScreenKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i2 = 1;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PeopleScreenKt$$ExternalSyntheticLambda0 peopleScreenKt$$ExternalSyntheticLambda02 = new PeopleScreenKt$$ExternalSyntheticLambda0(i2);
            peopleScreenKt$$ExternalSyntheticLambda02.f$0 = peopleViewModel;
            peopleScreenKt$$ExternalSyntheticLambda02.f$1 = function1;
            peopleScreenKt$$ExternalSyntheticLambda02.f$2 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(peopleScreenKt$$ExternalSyntheticLambda02);
        }
    }

    public static final void PeopleScreenWithConversations(List list, List list2, Function1 function1, Modifier modifier, Composer composer, int i) {
        List list3;
        Function1 function12;
        List list4;
        Modifier modifier2;
        int i2;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1843046450);
        int i4 = 2;
        int i5 = i | (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | (composerStartRestartGroup.changedInstance(list2) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function1) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | 3072;
        if (composerStartRestartGroup.shouldExecute((i5 & 1171) != 1170, i5 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.people.ui.compose.PeopleScreenWithConversations (PeopleScreen.kt:96)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
            Function1 function13 = InspectableValueKt.NoInspectorInfo;
            Modifier modifierSysuiResTag = SysuiTestTagKt.sysuiResTag(ComposedModifierKt.composed(modifierFillMaxSize$default, new WindowInsetsPadding_androidKt$imePadding$$inlined$windowInsetsPadding$1(i4)), "top_level_with_conversations");
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSysuiResTag);
            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
            Function0 constructor = companion3.getConstructor();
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion3, composerM326constructorimpl, measurePolicyColumnMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            float f = PeopleSpacePadding;
            Modifier modifierM124padding3ABfNKs = PaddingKt.m124padding3ABfNKs(modifierFillMaxWidth$default, f);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getCenterHorizontally(), composerStartRestartGroup, 48);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM124padding3ABfNKs);
            Function0 constructor2 = companion3.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM326constructorimpl2 = Updater.m326constructorimpl(composerStartRestartGroup);
            Function2 function2M2 = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion3, composerM326constructorimpl2, measurePolicyColumnMeasurePolicy2, composerM326constructorimpl2, currentCompositionLocalMap2);
            if (composerM326constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode2, composerM326constructorimpl2, iHashCode2, function2M2);
            }
            Updater.m327setimpl(composerM326constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.select_conversation_title);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            Typography typography = (Typography) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextKt.m310TextNvy7gAk(strStringResource, null, 0L, 0L, null, 0L, TextAlign.m712boximpl(3), 0L, 0, false, 0, 0, typography.headlineSmall, composerStartRestartGroup, 0, 0, 130046);
            float f2 = 24;
            SpacerKt.Spacer(SizeKt.m131height3ABfNKs(companion, Dp.m739constructorimpl(f2)), composerStartRestartGroup, 6);
            String strStringResource2 = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.select_conversation_text);
            Modifier modifierM126paddingVpY3zN4$default = PaddingKt.m126paddingVpY3zN4$default(companion, Dp.m739constructorimpl(f2), 0.0f, 2, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography2 = (Typography) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextKt.m310TextNvy7gAk(strStringResource2, modifierM126paddingVpY3zN4$default, 0L, 0L, null, 0L, TextAlign.m712boximpl(3), 0L, 0, false, 0, 0, typography2.bodyLarge, composerStartRestartGroup, 48, 0, 130044);
            composerStartRestartGroup.endNode();
            float f3 = 8;
            Modifier modifierM127paddingqDBjuR0 = PaddingKt.m127paddingqDBjuR0(ScrollKt.verticalScroll$default(SysuiTestTagKt.sysuiResTag(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), "scroll_view"), ScrollKt.rememberScrollState(composerStartRestartGroup), false, 14), Dp.m739constructorimpl(f3), Dp.m739constructorimpl(16), Dp.m739constructorimpl(f3), f);
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM127paddingqDBjuR0);
            Function0 constructor3 = companion3.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM326constructorimpl3 = Updater.m326constructorimpl(composerStartRestartGroup);
            Function2 function2M3 = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion3, composerM326constructorimpl3, measurePolicyColumnMeasurePolicy3, composerM326constructorimpl3, currentCompositionLocalMap3);
            if (composerM326constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl3.rememberedValue(), Integer.valueOf(iHashCode3))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode3, composerM326constructorimpl3, iHashCode3, function2M3);
            }
            Updater.m327setimpl(composerM326constructorimpl3, modifierMaterializeModifier3, companion3.getSetModifier());
            boolean zIsEmpty = list.isEmpty();
            if (zIsEmpty) {
                list3 = list;
                i2 = 6;
                modifier2 = companion;
                composerStartRestartGroup = composerStartRestartGroup;
                i3 = i5;
                composerStartRestartGroup.startReplaceGroup(-279595119);
            } else {
                composerStartRestartGroup.startReplaceGroup(-274567198);
                i2 = 6;
                modifier2 = companion;
                composerStartRestartGroup = composerStartRestartGroup;
                i3 = i5;
                ConversationList(R.string.priority_conversations, list, function1, null, composerStartRestartGroup, ((i5 << 3) & 112) | (i5 & 896));
                list3 = list;
            }
            composerStartRestartGroup.endReplaceGroup();
            if (list2.isEmpty()) {
                function12 = function1;
                list4 = list2;
                composerStartRestartGroup.startReplaceGroup(-279595119);
            } else {
                composerStartRestartGroup.startReplaceGroup(-274409904);
                if (zIsEmpty) {
                    composerStartRestartGroup.startReplaceGroup(-279595119);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-274367093);
                    SpacerKt.Spacer(SizeKt.m131height3ABfNKs(modifier2, Dp.m739constructorimpl(35)), composerStartRestartGroup, i2);
                }
                composerStartRestartGroup.endReplaceGroup();
                list4 = list2;
                ConversationList(R.string.recent_conversations, list4, function1, null, composerStartRestartGroup, i3 & 1008);
                function12 = function1;
            }
            composerStartRestartGroup.endReplaceGroup();
            if (SwitchKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            list3 = list;
            function12 = function1;
            list4 = list2;
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PeopleScreenKt$$ExternalSyntheticLambda2 peopleScreenKt$$ExternalSyntheticLambda2 = new PeopleScreenKt$$ExternalSyntheticLambda2();
            peopleScreenKt$$ExternalSyntheticLambda2.f$0 = list3;
            peopleScreenKt$$ExternalSyntheticLambda2.f$1 = list4;
            peopleScreenKt$$ExternalSyntheticLambda2.f$2 = function12;
            peopleScreenKt$$ExternalSyntheticLambda2.f$3 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(peopleScreenKt$$ExternalSyntheticLambda2);
        }
    }

    /* JADX INFO: renamed from: Tile-vz2T9sI, reason: not valid java name */
    public static final void m2341Tilevz2T9sI(PeopleTileViewModel peopleTileViewModel, Function1 function1, float f, float f2, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-821560604);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(peopleTileViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(f2) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        int i3 = i2 | 24576;
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            modifier2 = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.people.ui.compose.Tile (PeopleScreen.kt:184)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j = colorScheme.secondaryContainer;
            RoundedCornerShape roundedCornerShapeM182RoundedCornerShapea9UjIt4 = RoundedCornerShapeKt.m182RoundedCornerShapea9UjIt4(f, f, f2, f2);
            PeopleScreenKt$$ExternalSyntheticLambda4 peopleScreenKt$$ExternalSyntheticLambda4 = new PeopleScreenKt$$ExternalSyntheticLambda4();
            peopleScreenKt$$ExternalSyntheticLambda4.f$0 = function1;
            peopleScreenKt$$ExternalSyntheticLambda4.f$1 = peopleTileViewModel;
            VarHandle.storeStoreFence();
            SurfaceKt.m300SurfaceT9BRK9s(modifier2, roundedCornerShapeM182RoundedCornerShapea9UjIt4, j, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(1982267689, true, peopleScreenKt$$ExternalSyntheticLambda4, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 12) & 14) | 12582912, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PeopleScreenKt$$ExternalSyntheticLambda5 peopleScreenKt$$ExternalSyntheticLambda5 = new PeopleScreenKt$$ExternalSyntheticLambda5();
            peopleScreenKt$$ExternalSyntheticLambda5.f$0 = peopleTileViewModel;
            peopleScreenKt$$ExternalSyntheticLambda5.f$1 = function1;
            peopleScreenKt$$ExternalSyntheticLambda5.f$2 = f;
            peopleScreenKt$$ExternalSyntheticLambda5.f$3 = f2;
            peopleScreenKt$$ExternalSyntheticLambda5.f$4 = modifier2;
            peopleScreenKt$$ExternalSyntheticLambda5.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(peopleScreenKt$$ExternalSyntheticLambda5);
        }
    }
}
