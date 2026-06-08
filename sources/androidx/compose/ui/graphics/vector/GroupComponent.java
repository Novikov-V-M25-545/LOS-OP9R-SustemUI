package androidx.compose.ui.graphics.vector;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GroupComponent extends VNode {
    public AndroidPath clipPath;
    public float[] groupMatrix;
    public Function1 invalidateListener;
    public float pivotX;
    public float pivotY;
    public float rotation;
    public float translationX;
    public float translationY;
    public final List children = new ArrayList();
    public boolean isTintable = true;
    public long tintColor = Color.Unspecified;
    public List clipPathData = VectorKt.EmptyPath;
    public boolean isClipPathDirty = true;
    public final Function1 wrappedListener = new Function1() { // from class: androidx.compose.ui.graphics.vector.GroupComponent$wrappedListener$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            VNode vNode = (VNode) obj;
            this.this$0.markTintForVNode(vNode);
            Function1 function1 = this.this$0.invalidateListener;
            if (function1 != null) {
                function1.invoke(vNode);
            }
            return Unit.INSTANCE;
        }
    };
    public String name = "";
    public float scaleX = 1.0f;
    public float scaleY = 1.0f;
    public boolean isMatrixDirty = true;

    @Override // androidx.compose.ui.graphics.vector.VNode
    public final void draw(DrawScope drawScope) {
        if (this.isMatrixDirty) {
            float[] fArrM450constructorimpl$default = this.groupMatrix;
            if (fArrM450constructorimpl$default == null) {
                fArrM450constructorimpl$default = Matrix.m450constructorimpl$default();
                this.groupMatrix = fArrM450constructorimpl$default;
            } else {
                Matrix.m453resetimpl(fArrM450constructorimpl$default);
            }
            Matrix.m455translateimpl(fArrM450constructorimpl$default, this.translationX + this.pivotX, this.translationY + this.pivotY);
            float f = this.rotation;
            if (fArrM450constructorimpl$default.length >= 16) {
                double d = ((double) f) * 0.017453292519943295d;
                float fSin = (float) Math.sin(d);
                float fCos = (float) Math.cos(d);
                float f2 = fArrM450constructorimpl$default[0];
                float f3 = fArrM450constructorimpl$default[4];
                float f4 = (fSin * f3) + (fCos * f2);
                float f5 = -fSin;
                float f6 = (f3 * fCos) + (f2 * f5);
                float f7 = fArrM450constructorimpl$default[1];
                float f8 = fArrM450constructorimpl$default[5];
                float f9 = (fSin * f8) + (fCos * f7);
                float f10 = (f8 * fCos) + (f7 * f5);
                float f11 = fArrM450constructorimpl$default[2];
                float f12 = fArrM450constructorimpl$default[6];
                float f13 = (fSin * f12) + (fCos * f11);
                float f14 = (f12 * fCos) + (f11 * f5);
                float f15 = fArrM450constructorimpl$default[3];
                float f16 = fArrM450constructorimpl$default[7];
                float f17 = (fSin * f16) + (fCos * f15);
                fArrM450constructorimpl$default[0] = f4;
                fArrM450constructorimpl$default[1] = f9;
                fArrM450constructorimpl$default[2] = f13;
                fArrM450constructorimpl$default[3] = f17;
                fArrM450constructorimpl$default[4] = f6;
                fArrM450constructorimpl$default[5] = f10;
                fArrM450constructorimpl$default[6] = f14;
                fArrM450constructorimpl$default[7] = (fCos * f16) + (f5 * f15);
            }
            float f18 = this.scaleX;
            float f19 = this.scaleY;
            if (fArrM450constructorimpl$default.length >= 16) {
                fArrM450constructorimpl$default[0] = fArrM450constructorimpl$default[0] * f18;
                fArrM450constructorimpl$default[1] = fArrM450constructorimpl$default[1] * f18;
                fArrM450constructorimpl$default[2] = fArrM450constructorimpl$default[2] * f18;
                fArrM450constructorimpl$default[3] = fArrM450constructorimpl$default[3] * f18;
                fArrM450constructorimpl$default[4] = fArrM450constructorimpl$default[4] * f19;
                fArrM450constructorimpl$default[5] = fArrM450constructorimpl$default[5] * f19;
                fArrM450constructorimpl$default[6] = fArrM450constructorimpl$default[6] * f19;
                fArrM450constructorimpl$default[7] = fArrM450constructorimpl$default[7] * f19;
                fArrM450constructorimpl$default[8] = fArrM450constructorimpl$default[8] * 1.0f;
                fArrM450constructorimpl$default[9] = fArrM450constructorimpl$default[9] * 1.0f;
                fArrM450constructorimpl$default[10] = fArrM450constructorimpl$default[10] * 1.0f;
                fArrM450constructorimpl$default[11] = fArrM450constructorimpl$default[11] * 1.0f;
            }
            Matrix.m455translateimpl(fArrM450constructorimpl$default, -this.pivotX, -this.pivotY);
            this.isMatrixDirty = false;
        }
        if (this.isClipPathDirty) {
            if (!this.clipPathData.isEmpty()) {
                AndroidPath androidPathPath = this.clipPath;
                if (androidPathPath == null) {
                    androidPathPath = AndroidPath_androidKt.Path();
                    this.clipPath = androidPathPath;
                }
                PathParserKt.toPath(this.clipPathData, androidPathPath);
            }
            this.isClipPathDirty = false;
        }
        CanvasDrawScope$drawContext$1 drawContext = drawScope.getDrawContext();
        long jM485getSizeNHjbRc = drawContext.m485getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            CanvasDrawScopeKt$asDrawTransform$1 canvasDrawScopeKt$asDrawTransform$1 = drawContext.transform;
            float[] fArr = this.groupMatrix;
            if (fArr != null) {
                canvasDrawScopeKt$asDrawTransform$1.$this_asDrawTransform.getCanvas().mo409concat58bKbWc(fArr);
            }
            AndroidPath androidPath = this.clipPath;
            if (!this.clipPathData.isEmpty() && androidPath != null) {
                canvasDrawScopeKt$asDrawTransform$1.m487clipPathmtrdDE(androidPath);
            }
            ArrayList arrayList = (ArrayList) this.children;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((VNode) arrayList.get(i)).draw(drawScope);
            }
            SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, jM485getSizeNHjbRc);
        } catch (Throwable th) {
            SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, jM485getSizeNHjbRc);
            throw th;
        }
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public final Function1 getInvalidateListener$ui_release() {
        return this.invalidateListener;
    }

    public final void insertAt(int i, VNode vNode) {
        if (i < ((ArrayList) this.children).size()) {
            this.children.set(i, vNode);
        } else {
            this.children.add(vNode);
        }
        markTintForVNode(vNode);
        vNode.setInvalidateListener$ui_release(this.wrappedListener);
        invalidate();
    }

    /* JADX INFO: renamed from: markTintForColor-8_81llA, reason: not valid java name */
    public final void m512markTintForColor8_81llA(long j) {
        if (this.isTintable && j != 16) {
            long j2 = this.tintColor;
            if (j2 == 16) {
                this.tintColor = j;
                return;
            }
            EmptyList emptyList = VectorKt.EmptyPath;
            if (Color.m441getRedimpl(j2) == Color.m441getRedimpl(j) && Color.m440getGreenimpl(j2) == Color.m440getGreenimpl(j) && Color.m438getBlueimpl(j2) == Color.m438getBlueimpl(j)) {
                return;
            }
            this.isTintable = false;
            this.tintColor = Color.Unspecified;
        }
    }

    public final void markTintForVNode(VNode vNode) {
        if (!(vNode instanceof PathComponent)) {
            if (vNode instanceof GroupComponent) {
                GroupComponent groupComponent = (GroupComponent) vNode;
                if (groupComponent.isTintable && this.isTintable) {
                    m512markTintForColor8_81llA(groupComponent.tintColor);
                    return;
                } else {
                    this.isTintable = false;
                    this.tintColor = Color.Unspecified;
                    return;
                }
            }
            return;
        }
        PathComponent pathComponent = (PathComponent) vNode;
        Brush brush = pathComponent.fill;
        if (this.isTintable && brush != null) {
            if (brush instanceof SolidColor) {
                m512markTintForColor8_81llA(((SolidColor) brush).value);
            } else {
                this.isTintable = false;
                this.tintColor = Color.Unspecified;
            }
        }
        Brush brush2 = pathComponent.stroke;
        if (this.isTintable && brush2 != null) {
            if (brush2 instanceof SolidColor) {
                m512markTintForColor8_81llA(((SolidColor) brush2).value);
            } else {
                this.isTintable = false;
                this.tintColor = Color.Unspecified;
            }
        }
    }

    public final void remove(int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (i < ((ArrayList) this.children).size()) {
                ((VNode) ((ArrayList) this.children).get(i)).setInvalidateListener$ui_release(null);
                this.children.remove(i);
            }
        }
        invalidate();
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public final void setInvalidateListener$ui_release(Function1 function1) {
        this.invalidateListener = function1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.name);
        List list = this.children;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            VNode vNode = (VNode) ((ArrayList) list).get(i);
            sb.append("\t");
            sb.append(vNode.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
