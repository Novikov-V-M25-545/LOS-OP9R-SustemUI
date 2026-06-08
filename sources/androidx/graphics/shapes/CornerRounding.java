package androidx.graphics.shapes;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CornerRounding {
    public static final CornerRounding Unrounded = new CornerRounding(3);
    public final float radius;
    public final float smoothing;

    public CornerRounding(float f, float f2) {
        this.radius = f;
        this.smoothing = f2;
    }

    public /* synthetic */ CornerRounding(int i) {
        this((i & 1) != 0 ? 0.0f : 1.0f, 0.0f);
    }
}
