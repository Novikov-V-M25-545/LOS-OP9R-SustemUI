package androidx.compose.material.ripple;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.foundation.interaction.PressInteraction$Press;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidRippleNode extends RippleNode {
    public RippleContainer rippleContainer;
    public RippleHostView rippleHostView;
    public long rippleSize;

    @Override // androidx.compose.material.ripple.RippleNode
    public final void addRipple(PressInteraction$Press pressInteraction$Press) {
        RippleContainer rippleContainer = this.rippleContainer;
        if (rippleContainer == null) {
            Object obj = (View) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, AndroidCompositionLocals_androidKt.LocalView);
            while (!(obj instanceof ViewGroup)) {
                ViewParent parent = ((View) obj).getParent();
                if (!(parent instanceof View)) {
                    throw new IllegalArgumentException(("Couldn't find a valid parent for " + obj + ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?").toString());
                }
                obj = parent;
            }
            ViewGroup viewGroup = (ViewGroup) obj;
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    Context context = viewGroup.getContext();
                    RippleContainer rippleContainer2 = new RippleContainer(context);
                    rippleContainer2.MaxRippleHosts = 5;
                    ArrayList arrayList = new ArrayList();
                    rippleContainer2.rippleHosts = arrayList;
                    ArrayList arrayList2 = new ArrayList();
                    rippleContainer2.unusedRippleHosts = arrayList2;
                    RippleHostMap rippleHostMap = new RippleHostMap();
                    rippleHostMap.indicationToHostMap = new LinkedHashMap();
                    rippleHostMap.hostToIndicationMap = new LinkedHashMap();
                    VarHandle.storeStoreFence();
                    rippleContainer2.rippleHostMap = rippleHostMap;
                    rippleContainer2.setClipChildren(false);
                    RippleHostView rippleHostView = new RippleHostView(context);
                    rippleContainer2.addView(rippleHostView);
                    arrayList.add(rippleHostView);
                    arrayList2.add(rippleHostView);
                    rippleContainer2.nextHostIndex = 1;
                    rippleContainer2.setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
                    VarHandle.storeStoreFence();
                    viewGroup.addView(rippleContainer2);
                    rippleContainer = rippleContainer2;
                    break;
                }
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof RippleContainer) {
                    rippleContainer = (RippleContainer) childAt;
                    break;
                }
                i++;
            }
            this.rippleContainer = rippleContainer;
        }
        RippleHostView rippleHostView2 = (RippleHostView) rippleContainer.rippleHostMap.indicationToHostMap.get(this);
        if (rippleHostView2 == null) {
            List list = rippleContainer.unusedRippleHosts;
            rippleHostView2 = (RippleHostView) (list.isEmpty() ? null : list.remove(0));
            if (rippleHostView2 == null) {
                if (rippleContainer.nextHostIndex > CollectionsKt__CollectionsKt.getLastIndex(rippleContainer.rippleHosts)) {
                    rippleHostView2 = new RippleHostView(rippleContainer.getContext());
                    rippleContainer.addView(rippleHostView2);
                    rippleContainer.rippleHosts.add(rippleHostView2);
                } else {
                    rippleHostView2 = (RippleHostView) ((ArrayList) rippleContainer.rippleHosts).get(rippleContainer.nextHostIndex);
                    AndroidRippleNode androidRippleNode = (AndroidRippleNode) rippleContainer.rippleHostMap.hostToIndicationMap.get(rippleHostView2);
                    if (androidRippleNode != null) {
                        androidRippleNode.rippleHostView = null;
                        DrawModifierNodeKt.invalidateDraw(androidRippleNode);
                        RippleHostMap rippleHostMap2 = rippleContainer.rippleHostMap;
                        RippleHostView rippleHostView3 = (RippleHostView) rippleHostMap2.indicationToHostMap.get(androidRippleNode);
                        if (rippleHostView3 != null) {
                        }
                        rippleHostMap2.indicationToHostMap.remove(androidRippleNode);
                        rippleHostView2.disposeRipple();
                    }
                }
                int i2 = rippleContainer.nextHostIndex;
                if (i2 < rippleContainer.MaxRippleHosts - 1) {
                    rippleContainer.nextHostIndex = i2 + 1;
                } else {
                    rippleContainer.nextHostIndex = 0;
                }
            }
            RippleHostMap rippleHostMap3 = rippleContainer.rippleHostMap;
            rippleHostMap3.indicationToHostMap.put(this, rippleHostView2);
            rippleHostMap3.hostToIndicationMap.put(rippleHostView2, this);
        }
        RippleHostView rippleHostView4 = rippleHostView2;
        long j = this.rippleSize;
        int iRoundToInt = MathKt.roundToInt(this.targetRadius);
        long jMo260invoke0d7_KjU = this.color.mo260invoke0d7_KjU();
        this.rippleAlpha.invoke();
        Function0 function0 = new Function0() { // from class: androidx.compose.material.ripple.AndroidRippleNode$addRipple$1$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                DrawModifierNodeKt.invalidateDraw(this.this$0);
                return Unit.INSTANCE;
            }
        };
        UnprojectedRipple unprojectedRipple = rippleHostView4.ripple;
        boolean z = this.bounded;
        if (unprojectedRipple == null || !Boolean.valueOf(z).equals(rippleHostView4.bounded)) {
            UnprojectedRipple unprojectedRipple2 = new UnprojectedRipple(ColorStateList.valueOf(DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT), null, z ? new ColorDrawable(-1) : null);
            unprojectedRipple2.bounded = z;
            VarHandle.storeStoreFence();
            rippleHostView4.setBackground(unprojectedRipple2);
            rippleHostView4.ripple = unprojectedRipple2;
            rippleHostView4.bounded = Boolean.valueOf(z);
        }
        UnprojectedRipple unprojectedRipple3 = rippleHostView4.ripple;
        unprojectedRipple3.getClass();
        rippleHostView4.onInvalidateRipple = function0;
        rippleHostView4.m241updateRipplePropertiesbiQXAtU(iRoundToInt, j, jMo260invoke0d7_KjU);
        if (z) {
            unprojectedRipple3.setHotspot(Float.intBitsToFloat((int) (pressInteraction$Press.pressPosition >> 32)), Float.intBitsToFloat((int) (pressInteraction$Press.pressPosition & 4294967295L)));
        } else {
            unprojectedRipple3.setHotspot(unprojectedRipple3.getBounds().centerX(), unprojectedRipple3.getBounds().centerY());
        }
        rippleHostView4.setRippleState(true);
        this.rippleHostView = rippleHostView4;
        DrawModifierNodeKt.invalidateDraw(this);
    }

    @Override // androidx.compose.material.ripple.RippleNode
    public final void drawRipples(LayoutNodeDrawScope layoutNodeDrawScope) {
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        this.rippleSize = canvasDrawScope.mo504getSizeNHjbRc();
        Canvas canvas = canvasDrawScope.drawContext.getCanvas();
        RippleHostView rippleHostView = this.rippleHostView;
        if (rippleHostView != null) {
            long jMo504getSizeNHjbRc = canvasDrawScope.mo504getSizeNHjbRc();
            int iRoundToInt = MathKt.roundToInt(this.targetRadius);
            long jMo260invoke0d7_KjU = this.color.mo260invoke0d7_KjU();
            this.rippleAlpha.invoke();
            rippleHostView.m241updateRipplePropertiesbiQXAtU(iRoundToInt, jMo504getSizeNHjbRc, jMo260invoke0d7_KjU);
            android.graphics.Canvas canvas2 = AndroidCanvas_androidKt.EmptyCanvas;
            rippleHostView.draw(((AndroidCanvas) canvas).internalCanvas);
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        RippleContainer rippleContainer = this.rippleContainer;
        if (rippleContainer != null) {
            this.rippleHostView = null;
            DrawModifierNodeKt.invalidateDraw(this);
            RippleHostView rippleHostView = (RippleHostView) rippleContainer.rippleHostMap.indicationToHostMap.get(this);
            if (rippleHostView != null) {
                rippleHostView.disposeRipple();
                RippleHostMap rippleHostMap = rippleContainer.rippleHostMap;
                RippleHostView rippleHostView2 = (RippleHostView) rippleHostMap.indicationToHostMap.get(this);
                if (rippleHostView2 != null) {
                }
                rippleHostMap.indicationToHostMap.remove(this);
                rippleContainer.unusedRippleHosts.add(rippleHostView);
            }
        }
    }

    @Override // androidx.compose.material.ripple.RippleNode
    public final void removeRipple(PressInteraction$Press pressInteraction$Press) {
        RippleHostView rippleHostView = this.rippleHostView;
        if (rippleHostView != null) {
            rippleHostView.setRippleState(false);
        }
    }
}
