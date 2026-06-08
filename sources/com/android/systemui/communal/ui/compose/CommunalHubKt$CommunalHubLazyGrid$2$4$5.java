package com.android.systemui.communal.ui.compose;

import android.util.SizeF;
import android.widget.RemoteViews;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScopeImpl;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.unit.DpSize;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalHubKt$CommunalHubLazyGrid$2$4$5 implements Function3 {
    public /* synthetic */ ContentListState $contentListState;
    public /* synthetic */ long $dpSize;
    public /* synthetic */ Ref$ObjectRef $dragDropState;
    public /* synthetic */ int $index;
    public /* synthetic */ RemoteViews.InteractionHandler $interactionHandler;
    public /* synthetic */ boolean $isItemDragging;
    public /* synthetic */ State $isVisible$delegate;
    public /* synthetic */ CommunalContentModel $item;
    public /* synthetic */ State $itemAlpha;
    public /* synthetic */ ResizeableItemFrameViewModel $resizeableItemFrameViewModel;
    public /* synthetic */ boolean $selected;
    public /* synthetic */ SizeF $size;
    public /* synthetic */ LazyGridItemScopeImpl $this_itemsIndexed;
    public /* synthetic */ BaseCommunalViewModel $viewModel;
    public /* synthetic */ WidgetConfigurator $widgetConfigurator;
    public /* synthetic */ CommunalAppWidgetSection $widgetSection;

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.compose.CommunalHubKt$CommunalHubLazyGrid$2$4$5$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function3 {
        public /* synthetic */ ContentListState $contentListState;
        public /* synthetic */ long $dpSize;
        public /* synthetic */ int $index;
        public /* synthetic */ RemoteViews.InteractionHandler $interactionHandler;
        public /* synthetic */ boolean $isItemDragging;
        public /* synthetic */ State $isVisible$delegate;
        public /* synthetic */ CommunalContentModel $item;
        public /* synthetic */ State $itemAlpha;
        public /* synthetic */ ResizeableItemFrameViewModel $resizeableItemFrameViewModel;
        public /* synthetic */ boolean $selected;
        public /* synthetic */ SizeF $size;
        public /* synthetic */ BaseCommunalViewModel $viewModel;
        public /* synthetic */ WidgetConfigurator $widgetConfigurator;
        public /* synthetic */ CommunalAppWidgetSection $widgetSection;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            CommunalContentModel communalContentModel = this.$item;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            Composer composer = (Composer) obj2;
            int iIntValue = ((Number) obj3).intValue();
            if ((iIntValue & 6) == 0) {
                iIntValue |= composer.changed(zBooleanValue) ? 4 : 2;
            }
            if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.CommunalHubLazyGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CommunalHub.kt:1069)");
                }
                Modifier.Companion companion = Modifier.Companion;
                long j = this.$dpSize;
                FillElement fillElement = SizeKt.FillWholeMaxWidth;
                Modifier modifierM136requiredSizeVpY3zN4 = SizeKt.m136requiredSizeVpY3zN4(companion, DpSize.m746getWidthD9Ej5fM(j), DpSize.m745getHeightD9Ej5fM(j));
                boolean z = ((communalContentModel instanceof CommunalContentModel.WidgetPlaceholder) || this.$isItemDragging) ? false : true;
                State state = this.$itemAlpha;
                if (z) {
                    CommunalHubKt$CommunalHubLazyGrid$2$4$6$1 communalHubKt$CommunalHubLazyGrid$2$4$6$1 = new CommunalHubKt$CommunalHubLazyGrid$2$4$6$1(1);
                    communalHubKt$CommunalHubLazyGrid$2$4$6$1.$itemAlpha = state;
                    VarHandle.storeStoreFence();
                    modifierM136requiredSizeVpY3zN4 = modifierM136requiredSizeVpY3zN4.then(GraphicsLayerModifierKt.graphicsLayer(companion, communalHubKt$CommunalHubLazyGrid$2$4$6$1));
                }
                CommunalHubKt.CommunalContent(communalContentModel, this.$viewModel, this.$size, this.$selected && !zBooleanValue, modifierM136requiredSizeVpY3zN4, this.$widgetConfigurator, this.$index, this.$contentListState, this.$interactionHandler, this.$widgetSection, this.$resizeableItemFrameViewModel, null, ((Boolean) this.$isVisible$delegate.getValue()).booleanValue(), composer, 0, LineageHardwareManager.FEATURE_TOUCH_HOVERING);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Modifier modifier = (Modifier) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Number) obj3).intValue();
        CommunalContentModel communalContentModel = this.$item;
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(modifier) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.CommunalHubLazyGrid.<anonymous>.<anonymous>.<anonymous> (CommunalHub.kt:1062)");
            }
            int i = iIntValue;
            String key = communalContentModel.getKey();
            LazyGridItemScopeImpl lazyGridItemScopeImpl = this.$this_itemsIndexed;
            boolean z = this.$selected;
            long j = this.$dpSize;
            boolean z2 = this.$isItemDragging;
            BaseCommunalViewModel baseCommunalViewModel = this.$viewModel;
            SizeF sizeF = this.$size;
            WidgetConfigurator widgetConfigurator = this.$widgetConfigurator;
            int i2 = this.$index;
            ContentListState contentListState = this.$contentListState;
            RemoteViews.InteractionHandler interactionHandler = this.$interactionHandler;
            CommunalAppWidgetSection communalAppWidgetSection = this.$widgetSection;
            ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.$resizeableItemFrameViewModel;
            State state = this.$itemAlpha;
            State state2 = this.$isVisible$delegate;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$dpSize = j;
            anonymousClass1.$item = communalContentModel;
            anonymousClass1.$isItemDragging = z2;
            anonymousClass1.$selected = z;
            anonymousClass1.$viewModel = baseCommunalViewModel;
            anonymousClass1.$size = sizeF;
            anonymousClass1.$widgetConfigurator = widgetConfigurator;
            anonymousClass1.$index = i2;
            anonymousClass1.$contentListState = contentListState;
            anonymousClass1.$interactionHandler = interactionHandler;
            anonymousClass1.$widgetSection = communalAppWidgetSection;
            anonymousClass1.$resizeableItemFrameViewModel = resizeableItemFrameViewModel;
            anonymousClass1.$itemAlpha = state;
            anonymousClass1.$isVisible$delegate = state2;
            VarHandle.storeStoreFence();
            GridDragDropStateKt.DraggableItem(lazyGridItemScopeImpl, (GridDragDropState) this.$dragDropState.element, key, communalContentModel instanceof CommunalContentModel.WidgetContent, z, modifier, ComposableLambdaKt.rememberComposableLambda(1236305621, true, anonymousClass1, composer, 54), composer, ((i << 15) & 458752) | 1572864);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
