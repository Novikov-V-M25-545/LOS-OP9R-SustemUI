package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.foundation.text.contextmenu.data.TextContextMenuData;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextContextMenuToolbarHandlerNode extends DelegatingNode implements CompositionLocalConsumerModifierNode, TextContextMenuDataProvider {
    public Function1 computeContentBounds;
    public final DerivedSnapshotState derivedData$delegate;
    public Function1 onHide;
    public Function1 onShow;
    public Rect previousContentBounds;
    public ToolbarRequesterImpl requester;
    public StandaloneCoroutine textToolbarJob;

    public TextContextMenuToolbarHandlerNode(ToolbarRequesterImpl toolbarRequesterImpl, Function1 function1, Function1 function12, Function1 function13) {
        this.requester = toolbarRequesterImpl;
        this.onShow = function1;
        this.onHide = function12;
        this.computeContentBounds = function13;
        TextContextMenuToolbarHandlerNode$$ExternalSyntheticLambda0 textContextMenuToolbarHandlerNode$$ExternalSyntheticLambda0 = new TextContextMenuToolbarHandlerNode$$ExternalSyntheticLambda0();
        textContextMenuToolbarHandlerNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.derivedData$delegate = SnapshotStateKt.derivedStateOf(textContextMenuToolbarHandlerNode$$ExternalSyntheticLambda0);
        this.previousContentBounds = Rect.Zero;
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider
    public final Rect contentBounds(LayoutCoordinates layoutCoordinates) {
        if (!this.isAttached) {
            return this.previousContentBounds;
        }
        Rect rect = (Rect) this.computeContentBounds.invoke(layoutCoordinates);
        if (rect == null) {
            return this.previousContentBounds;
        }
        this.previousContentBounds = rect;
        return rect;
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider
    public final TextContextMenuData data() {
        return (TextContextMenuData) this.derivedData$delegate.getValue();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.requester.toolbarHandlerNode = this;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.requester.toolbarHandlerNode = null;
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider
    /* JADX INFO: renamed from: position-tuRUvjQ */
    public final long mo206positiontuRUvjQ(LayoutCoordinates layoutCoordinates) {
        return contentBounds(layoutCoordinates).m393getTopLeftF1C5BW0();
    }
}
