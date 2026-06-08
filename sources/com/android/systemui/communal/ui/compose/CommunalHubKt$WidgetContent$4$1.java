package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.gestures.AnchoredDraggableKt;
import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.compose.CommunalHubKt$Umo$1$1;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalHubKt$WidgetContent$4$1 implements Function1 {
    public /* synthetic */ String $accessibilityLabel;
    public /* synthetic */ String $clickActionLabel;
    public /* synthetic */ ContentListState $contentListState;
    public /* synthetic */ CoroutineScope $coroutineScope;
    public /* synthetic */ String $expandWidgetLabel;
    public /* synthetic */ int $index;
    public /* synthetic */ CommunalContentModel.WidgetContent.Widget $model;
    public /* synthetic */ String $placeWidgetActionLabel;
    public /* synthetic */ String $removeWidgetActionLabel;
    public /* synthetic */ ResizeableItemFrameViewModel $resizeableItemFrameViewModel;
    public /* synthetic */ boolean $selected;
    public /* synthetic */ Integer $selectedIndex;
    public /* synthetic */ String $shrinkWidgetLabel;
    public /* synthetic */ String $unselectWidgetActionLabel;
    public /* synthetic */ BaseCommunalViewModel $viewModel;

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.compose.CommunalHubKt$WidgetContent$4$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ Object $coroutineScope;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object $resizeableItemFrameViewModel;

        /* JADX INFO: renamed from: com.android.systemui.communal.ui.compose.CommunalHubKt$WidgetContent$4$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01051 extends SuspendLambda implements Function2 {
            final /* synthetic */ ResizeableItemFrameViewModel $resizeableItemFrameViewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01051(ResizeableItemFrameViewModel resizeableItemFrameViewModel, Continuation continuation) {
                super(2, continuation);
                this.$resizeableItemFrameViewModel = resizeableItemFrameViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01051(this.$resizeableItemFrameViewModel, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01051) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Integer nextAnchor;
                Integer nextAnchor2;
                Object objSnapTo;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
                ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.$resizeableItemFrameViewModel;
                this.label = 1;
                AnchoredDraggableState anchoredDraggableState = resizeableItemFrameViewModel.bottomDragState;
                AnchoredDraggableState anchoredDraggableState2 = resizeableItemFrameViewModel.topDragState;
                if ((ResizeableItemFrameViewModel.getNextAnchor(anchoredDraggableState, true) == null && ResizeableItemFrameViewModel.getNextAnchor(anchoredDraggableState2, false) == null) || ((nextAnchor = ResizeableItemFrameViewModel.getNextAnchor(anchoredDraggableState2, false)) == null ? (nextAnchor2 = ResizeableItemFrameViewModel.getNextAnchor(anchoredDraggableState, true)) == null || (objSnapTo = AnchoredDraggableKt.snapTo(anchoredDraggableState, new Integer(nextAnchor2.intValue()), this)) != coroutineSingletons : (objSnapTo = AnchoredDraggableKt.snapTo(anchoredDraggableState2, nextAnchor, this)) != coroutineSingletons)) {
                    objSnapTo = unit;
                }
                return objSnapTo == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            switch (this.$r8$classId) {
                case 0:
                    BuildersKt.launch$default((CoroutineScope) this.$coroutineScope, null, null, new C01051((ResizeableItemFrameViewModel) this.$resizeableItemFrameViewModel, null), 3);
                    break;
                case 1:
                    BuildersKt.launch$default((CoroutineScope) this.$coroutineScope, null, null, new CommunalHubKt$WidgetContent$4$1$2$1((ResizeableItemFrameViewModel) this.$resizeableItemFrameViewModel, null), 3);
                    break;
                default:
                    ((BaseCommunalViewModel) this.$coroutineScope).setSelectedKey(((CommunalContentModel.WidgetContent.Widget) this.$resizeableItemFrameViewModel).key);
                    break;
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.compose.CommunalHubKt$WidgetContent$4$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements Function0 {
        public /* synthetic */ ContentListState $contentListState;
        public /* synthetic */ int $index;
        public /* synthetic */ Integer $selectedIndex;
        public /* synthetic */ BaseCommunalViewModel $viewModel;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ContentListState contentListState = this.$contentListState;
            Integer num = this.$selectedIndex;
            num.getClass();
            int iIntValue = num.intValue();
            int i = this.$index;
            SnapshotStateList snapshotStateList = contentListState.list;
            snapshotStateList.add(i, snapshotStateList.remove(iIntValue));
            contentListState.onSaveList(null, null, null);
            this.$viewModel.setSelectedKey(null);
            return Boolean.TRUE;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        Integer num = this.$selectedIndex;
        CoroutineScope coroutineScope = this.$coroutineScope;
        BaseCommunalViewModel baseCommunalViewModel = this.$viewModel;
        String str = this.$clickActionLabel;
        SemanticsPropertiesKt.onClick(semanticsConfiguration, str, null);
        SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, this.$accessibilityLabel);
        String str2 = this.$removeWidgetActionLabel;
        ContentListState contentListState = this.$contentListState;
        int i = this.$index;
        int i2 = 0;
        CommunalHubKt$WidgetContent$4$1$deleteAction$1 communalHubKt$WidgetContent$4$1$deleteAction$1 = new CommunalHubKt$WidgetContent$4$1$deleteAction$1(0);
        communalHubKt$WidgetContent$4$1$deleteAction$1.$contentListState = contentListState;
        communalHubKt$WidgetContent$4$1$deleteAction$1.$index = i;
        VarHandle.storeStoreFence();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new CustomAccessibilityAction(str2, communalHubKt$WidgetContent$4$1$deleteAction$1));
        ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.$resizeableItemFrameViewModel;
        AnchoredDraggableState anchoredDraggableState = resizeableItemFrameViewModel.bottomDragState;
        AnchoredDraggableState anchoredDraggableState2 = resizeableItemFrameViewModel.topDragState;
        int i3 = 1;
        if (ResizeableItemFrameViewModel.getNextAnchor(anchoredDraggableState, true) != null || ResizeableItemFrameViewModel.getNextAnchor(anchoredDraggableState2, false) != null) {
            String str3 = this.$shrinkWidgetLabel;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i2);
            anonymousClass1.$coroutineScope = coroutineScope;
            anonymousClass1.$resizeableItemFrameViewModel = resizeableItemFrameViewModel;
            VarHandle.storeStoreFence();
            listMutableListOf.add(new CustomAccessibilityAction(str3, anonymousClass1));
        }
        if (ResizeableItemFrameViewModel.getNextAnchor(resizeableItemFrameViewModel.bottomDragState, false) != null || ResizeableItemFrameViewModel.getNextAnchor(anchoredDraggableState2, true) != null) {
            String str4 = this.$expandWidgetLabel;
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(i3);
            anonymousClass12.$coroutineScope = coroutineScope;
            anonymousClass12.$resizeableItemFrameViewModel = resizeableItemFrameViewModel;
            VarHandle.storeStoreFence();
            listMutableListOf.add(new CustomAccessibilityAction(str4, anonymousClass12));
        }
        if (num != null && num.intValue() != i) {
            String str5 = this.$placeWidgetActionLabel;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.$contentListState = contentListState;
            anonymousClass3.$selectedIndex = num;
            anonymousClass3.$index = i;
            anonymousClass3.$viewModel = baseCommunalViewModel;
            VarHandle.storeStoreFence();
            listMutableListOf.add(new CustomAccessibilityAction(str5, anonymousClass3));
        }
        if (this.$selected) {
            String str6 = this.$unselectWidgetActionLabel;
            CommunalHubKt$Umo$1$1.AnonymousClass1 anonymousClass13 = new CommunalHubKt$Umo$1$1.AnonymousClass1(4);
            anonymousClass13.$viewModel = baseCommunalViewModel;
            VarHandle.storeStoreFence();
            listMutableListOf.add(new CustomAccessibilityAction(str6, anonymousClass13));
        } else {
            CommunalContentModel.WidgetContent.Widget widget = this.$model;
            AnonymousClass1 anonymousClass14 = new AnonymousClass1(2);
            anonymousClass14.$coroutineScope = baseCommunalViewModel;
            anonymousClass14.$resizeableItemFrameViewModel = widget;
            VarHandle.storeStoreFence();
            listMutableListOf.add(new CustomAccessibilityAction(str, anonymousClass14));
        }
        SemanticsPropertiesKt.setCustomActions(semanticsConfiguration, listMutableListOf);
        return Unit.INSTANCE;
    }
}
