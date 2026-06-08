package androidx.compose.material3.internal;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.ui.unit.Density;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatedShapeState {
    public Animatable bottomEnd;
    public Animatable bottomStart;
    public Density density;
    public RoundedCornerShape shape;
    public long size;
    public FiniteAnimationSpec spec;
    public Animatable topEnd;
    public Animatable topStart;
}
