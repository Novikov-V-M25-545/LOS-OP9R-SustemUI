package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalHubKt$CommunalHub$3$1 implements PointerInputEventHandler {
    public /* synthetic */ Object $contentListState;
    public /* synthetic */ MutableState $contentOffset$delegate;
    public /* synthetic */ LazyGridState $gridState;
    public /* synthetic */ LayoutDirection $layoutDirection;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int $screenWidth;
    public /* synthetic */ MutableState $selectedKey;
    public /* synthetic */ BaseCommunalViewModel $viewModel;

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.compose.CommunalHubKt$CommunalHub$3$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function1 {
        public /* synthetic */ Object $contentListState;
        public /* synthetic */ MutableState $contentOffset$delegate;
        public /* synthetic */ LazyGridState $gridState;
        public /* synthetic */ LayoutDirection $layoutDirection;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ int $screenWidth;
        public /* synthetic */ MutableState $selectedKey;
        public /* synthetic */ BaseCommunalViewModel $viewModel;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x00a7  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invoke(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 378
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt$CommunalHub$3$1.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ CommunalHubKt$CommunalHub$3$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                LayoutDirection layoutDirection = this.$layoutDirection;
                int i2 = this.$screenWidth;
                LazyGridState lazyGridState = this.$gridState;
                BaseCommunalViewModel baseCommunalViewModel = this.$viewModel;
                MutableState mutableState = this.$selectedKey;
                MutableState mutableState2 = this.$contentOffset$delegate;
                ContentListState contentListState = (ContentListState) this.$contentListState;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                anonymousClass1.$layoutDirection = layoutDirection;
                anonymousClass1.$screenWidth = i2;
                anonymousClass1.$gridState = lazyGridState;
                anonymousClass1.$viewModel = baseCommunalViewModel;
                anonymousClass1.$selectedKey = mutableState;
                anonymousClass1.$contentOffset$delegate = mutableState2;
                anonymousClass1.$contentListState = contentListState;
                VarHandle.storeStoreFence();
                Object objObserveTaps$default = PointerInputScopeExtKt.observeTaps$default(pointerInputScope, anonymousClass1, continuation, 3);
                return objObserveTaps$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objObserveTaps$default : unit;
            default:
                BaseCommunalViewModel baseCommunalViewModel2 = this.$viewModel;
                MutableState mutableState3 = this.$selectedKey;
                LayoutDirection layoutDirection2 = this.$layoutDirection;
                int i3 = this.$screenWidth;
                MutableState mutableState4 = this.$contentOffset$delegate;
                LazyGridState lazyGridState2 = this.$gridState;
                MutableState mutableState5 = (MutableState) this.$contentListState;
                AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
                anonymousClass12.$viewModel = baseCommunalViewModel2;
                anonymousClass12.$selectedKey = mutableState3;
                anonymousClass12.$layoutDirection = layoutDirection2;
                anonymousClass12.$screenWidth = i3;
                anonymousClass12.$contentOffset$delegate = mutableState4;
                anonymousClass12.$gridState = lazyGridState2;
                anonymousClass12.$contentListState = mutableState5;
                VarHandle.storeStoreFence();
                Object objDetectLongPressGesture$default = PointerInputScopeExtKt.detectLongPressGesture$default(pointerInputScope, anonymousClass12, continuation);
                return objDetectLongPressGesture$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objDetectLongPressGesture$default : unit;
        }
    }
}
