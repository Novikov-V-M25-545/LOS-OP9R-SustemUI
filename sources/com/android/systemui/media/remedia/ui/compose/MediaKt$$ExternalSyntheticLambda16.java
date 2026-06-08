package com.android.systemui.media.remedia.ui.compose;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.bouncer.ui.composable.ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0;
import com.android.systemui.media.remedia.shared.model.MediaCardActionButtonLayout;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda16 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ MediaViewModel$cards$2$1$1 f$1;

    public /* synthetic */ MediaKt$$ExternalSyntheticLambda16(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        ContentScope contentScope = this.f$0;
        MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1 = this.f$1;
        Composer composer = (Composer) obj;
        switch (i) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.CardForegroundContent.<anonymous>.<anonymous> (Media.kt:637)");
                    }
                    float f = 8;
                    Arrangement.SpacedAligned spacedAlignedM = ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0.m(f, Arrangement.INSTANCE);
                    Alignment.Companion.getClass();
                    Modifier.Companion companion = Modifier.Companion;
                    Modifier modifierM128paddingqDBjuR0$default = PaddingKt.m128paddingqDBjuR0$default(companion, 0.0f, Dp.m739constructorimpl(f), 0.0f, Dp.m739constructorimpl(f), 5, null);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spacedAlignedM, Alignment.Companion.CenterVertically, composer, 54);
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM128paddingqDBjuR0$default);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
                    Function0 constructor = companion2.getConstructor();
                    if (composer.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                        throw null;
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM326constructorimpl = Updater.m326constructorimpl(composer);
                    Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, measurePolicyRowMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
                    if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                        AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
                    }
                    Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                    MediaKt.Navigation(contentScope, mediaViewModel$cards$2$1$1.getNavigation(), true, mediaViewModel$cards$2$1$1.actionButtonLayout == MediaCardActionButtonLayout.WithPlayPause, RowScope.weight$default(RowScopeInstance.INSTANCE, companion, 1.0f, false, 2, null), composer, 384);
                    composer.startReplaceGroup(898909001);
                    ArrayList arrayList = (ArrayList) mediaViewModel$cards$2$1$1.getAdditionalActions();
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        MediaSecondaryActionViewModel mediaSecondaryActionViewModel = (MediaSecondaryActionViewModel) arrayList.get(i2);
                        String strM = SubMenuBuilder$$ExternalSyntheticOutline0.m(i2, "action");
                        ElementKey elementKey = Media.Elements.PlayPauseButton;
                        String strM2 = SubMenuBuilder$$ExternalSyntheticOutline0.m(i2, "additional_action_");
                        Composer composer2 = composer;
                        MediaKt.m2334SecondaryActionV9fs2A(contentScope, mediaSecondaryActionViewModel, null, strM, new ElementKey(strM2, strM2, null, false, 12, null), 0L, composer2, 0, 18);
                        composer = composer2;
                    }
                    if (AnimatedContentKt$$ExternalSyntheticOutline0.m(composer)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return unit;
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.CardForegroundContent.<anonymous>.<anonymous>.<anonymous> (Media.kt:676)");
                    }
                    MediaNavigationViewModel navigation = mediaViewModel$cards$2$1$1.getNavigation();
                    MediaCardActionButtonLayout mediaCardActionButtonLayout = mediaViewModel$cards$2$1$1.actionButtonLayout;
                    float f2 = 8;
                    MediaKt.Navigation(contentScope, navigation, false, mediaCardActionButtonLayout == MediaCardActionButtonLayout.WithPlayPause, PaddingKt.m128paddingqDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.m739constructorimpl(f2), 0.0f, 11, null), composer, 24960);
                    if (mediaCardActionButtonLayout == MediaCardActionButtonLayout.SecondaryActionsOnly) {
                        composer.startReplaceGroup(-1132462571);
                        ArrayList arrayList2 = (ArrayList) mediaViewModel$cards$2$1$1.getAdditionalActions();
                        int size2 = arrayList2.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            MediaSecondaryActionViewModel mediaSecondaryActionViewModel2 = (MediaSecondaryActionViewModel) arrayList2.get(i3);
                            String strM3 = SubMenuBuilder$$ExternalSyntheticOutline0.m(i3, "action");
                            ElementKey elementKey2 = Media.Elements.PlayPauseButton;
                            String strM4 = SubMenuBuilder$$ExternalSyntheticOutline0.m(i3, "additional_action_");
                            ElementKey elementKey3 = new ElementKey(strM4, strM4, null, false, 12, null);
                            Composer composer3 = composer;
                            MediaKt.m2334SecondaryActionV9fs2A(contentScope, mediaSecondaryActionViewModel2, PaddingKt.m128paddingqDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.m739constructorimpl(f2), 0.0f, 11, null), strM3, elementKey3, 0L, composer3, 384, 16);
                            composer = composer3;
                        }
                    } else {
                        composer.startReplaceGroup(-1161548104);
                    }
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return unit;
        }
    }
}
