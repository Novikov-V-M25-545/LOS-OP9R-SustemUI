package androidx.compose.foundation;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultDebugIndication implements IndicationNodeFactory {
    public static final DefaultDebugIndication INSTANCE = new DefaultDebugIndication();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DefaultDebugIndicationInstance extends Modifier.Node implements DrawModifierNode {
        public InteractionSource interactionSource;
        public boolean isFocused;
        public boolean isHovered;
        public boolean isPressed;

        @Override // androidx.compose.ui.node.DrawModifierNode
        public final void draw(ContentDrawScope contentDrawScope) {
            LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
            layoutNodeDrawScope.drawContent();
            CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
            if (this.isPressed) {
                long j = Color.Black;
                DrawScope.m498drawRectnJ9OG0$default(layoutNodeDrawScope, ColorKt.Color(Color.m441getRedimpl(j), Color.m440getGreenimpl(j), Color.m438getBlueimpl(j), 0.3f, Color.m439getColorSpaceimpl(j)), 0L, canvasDrawScope.mo504getSizeNHjbRc(), 0.0f, null, 0, 122);
            } else if (this.isHovered || this.isFocused) {
                long j2 = Color.Black;
                DrawScope.m498drawRectnJ9OG0$default(layoutNodeDrawScope, ColorKt.Color(Color.m441getRedimpl(j2), Color.m440getGreenimpl(j2), Color.m438getBlueimpl(j2), 0.1f, Color.m439getColorSpaceimpl(j2)), 0L, canvasDrawScope.mo504getSizeNHjbRc(), 0.0f, null, 0, 122);
            }
        }

        @Override // androidx.compose.ui.Modifier.Node
        public final void onAttach() {
            BuildersKt.launch$default(getCoroutineScope(), null, null, new DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1(this, null), 3);
        }
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public final DelegatableNode create(InteractionSource interactionSource) {
        DefaultDebugIndicationInstance defaultDebugIndicationInstance = new DefaultDebugIndicationInstance();
        defaultDebugIndicationInstance.interactionSource = interactionSource;
        VarHandle.storeStoreFence();
        return defaultDebugIndicationInstance;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public final int hashCode() {
        return -1;
    }
}
