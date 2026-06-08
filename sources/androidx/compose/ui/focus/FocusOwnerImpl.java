package androidx.compose.ui.focus;

import android.view.View;
import androidx.collection.MutableLongSet;
import androidx.collection.MutableObjectList;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.autofill.AndroidAutofillManager;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.FocusFinderCompat;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FocusOwnerImpl implements FocusManager {
    public FocusTargetNode activeFocusTargetNode;
    public FocusInvalidationManager focusInvalidationManager;
    public MutableLongSet keysCurrentlyDown;
    public MutableObjectList listeners;
    public FocusOwnerImpl$modifier$1 modifier;
    public AndroidComposeView owner;
    public AndroidComposeView platformFocusOwner;
    public FocusTargetNode rootFocusNode;

    public final boolean clearFocus(boolean z) {
        NodeChain nodeChain;
        FocusTargetNode focusTargetNode = this.activeFocusTargetNode;
        if (focusTargetNode != null) {
            setActiveFocusTargetNode(null);
            focusTargetNode.dispatchFocusCallbacks$ui_release(FocusStateImpl.Active, FocusStateImpl.Inactive);
            if (!focusTargetNode.node.isAttached) {
                InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node node = focusTargetNode.node.parent;
            LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(focusTargetNode);
            while (layoutNodeRequireLayoutNode != null) {
                if ((layoutNodeRequireLayoutNode.nodes.head.aggregateChildKindSet & LineageHardwareManager.FEATURE_VIBRATOR) != 0) {
                    while (node != null) {
                        if ((node.kindSet & LineageHardwareManager.FEATURE_VIBRATOR) != 0) {
                            Modifier.Node nodeAccess$pop = node;
                            MutableVector mutableVector = null;
                            while (nodeAccess$pop != null) {
                                if (nodeAccess$pop instanceof FocusTargetNode) {
                                    ((FocusTargetNode) nodeAccess$pop).dispatchFocusCallbacks$ui_release(FocusStateImpl.ActiveParent, FocusStateImpl.Inactive);
                                } else if ((nodeAccess$pop.kindSet & LineageHardwareManager.FEATURE_VIBRATOR) != 0 && (nodeAccess$pop instanceof DelegatingNode)) {
                                    int i = 0;
                                    for (Modifier.Node node2 = ((DelegatingNode) nodeAccess$pop).delegate; node2 != null; node2 = node2.child) {
                                        if ((node2.kindSet & LineageHardwareManager.FEATURE_VIBRATOR) != 0) {
                                            i++;
                                            if (i == 1) {
                                                nodeAccess$pop = node2;
                                            } else {
                                                if (mutableVector == null) {
                                                    mutableVector = new MutableVector(0, new Modifier.Node[16]);
                                                }
                                                if (nodeAccess$pop != null) {
                                                    mutableVector.add(nodeAccess$pop);
                                                    nodeAccess$pop = null;
                                                }
                                                mutableVector.add(node2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                nodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector);
                            }
                        }
                        node = node.parent;
                    }
                }
                layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
                node = (layoutNodeRequireLayoutNode == null || (nodeChain = layoutNodeRequireLayoutNode.nodes) == null) ? null : nodeChain.tail;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: clearFocus-I7lrPNg, reason: not valid java name */
    public final boolean m358clearFocusI7lrPNg(int i, boolean z, boolean z2) {
        int iOrdinal;
        boolean z3 = true;
        if (z || (iOrdinal = FocusTransactionsKt.m365performCustomClearFocusMxy_nc0(this.rootFocusNode, i).ordinal()) == 0) {
            clearFocus(z);
        } else {
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            z3 = false;
        }
        if (z3 && z2) {
            clearOwnerFocus();
        }
        return z3;
    }

    public final void clearOwnerFocus() {
        AndroidComposeView androidComposeView = this.platformFocusOwner;
        if (androidComposeView.isFocused() || androidComposeView.hasFocus()) {
            androidComposeView.clearFocus();
        } else if (androidComposeView.hasFocus()) {
            View viewFindFocus = androidComposeView.findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            androidComposeView.clearFocus();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010a A[Catch: all -> 0x0357, TryCatch #0 {all -> 0x0357, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0025, B:12:0x0029, B:13:0x0031, B:25:0x004d, B:28:0x0059, B:30:0x005f, B:31:0x0065, B:33:0x006d, B:35:0x0072, B:37:0x0078, B:41:0x007e, B:139:0x0192, B:141:0x0198, B:142:0x019b, B:144:0x01a6, B:147:0x01b2, B:151:0x01bc, B:154:0x01c2, B:155:0x01c7, B:175:0x0201, B:156:0x01cb, B:158:0x01d1, B:160:0x01d5, B:162:0x01dd, B:164:0x01e3, B:168:0x01eb, B:170:0x01f4, B:171:0x01f8, B:172:0x01fb, B:176:0x0206, B:177:0x0209, B:179:0x020f, B:181:0x0213, B:184:0x021a, B:186:0x0222, B:193:0x0239, B:194:0x0247, B:196:0x024b, B:198:0x024f, B:225:0x02a5, B:202:0x025b, B:204:0x0264, B:206:0x0268, B:208:0x026f, B:210:0x0275, B:212:0x0279, B:213:0x027c, B:215:0x0282, B:216:0x0289, B:218:0x0291, B:219:0x0296, B:221:0x029c, B:222:0x029f, B:226:0x02b0, B:230:0x02c0, B:231:0x02ce, B:233:0x02d2, B:235:0x02d6, B:262:0x032c, B:239:0x02e2, B:241:0x02eb, B:243:0x02ef, B:245:0x02f6, B:247:0x02fc, B:249:0x0300, B:250:0x0303, B:252:0x0309, B:253:0x0310, B:255:0x0318, B:256:0x031d, B:258:0x0323, B:259:0x0326, B:264:0x0339, B:266:0x0340, B:45:0x0086, B:47:0x008c, B:48:0x008f, B:50:0x0097, B:53:0x00a3, B:57:0x00ad, B:88:0x0100, B:90:0x0104, B:60:0x00b2, B:62:0x00b8, B:64:0x00bc, B:66:0x00c4, B:68:0x00ca, B:72:0x00d2, B:74:0x00db, B:75:0x00df, B:76:0x00e2, B:79:0x00e8, B:80:0x00ed, B:81:0x00f0, B:83:0x00f6, B:85:0x00fa, B:91:0x010a, B:93:0x0110, B:94:0x0113, B:96:0x011d, B:99:0x0129, B:103:0x0133, B:134:0x0186, B:136:0x018a, B:106:0x0138, B:108:0x013e, B:110:0x0142, B:112:0x014a, B:114:0x0150, B:118:0x0158, B:120:0x0161, B:121:0x0165, B:122:0x0168, B:125:0x016e, B:126:0x0173, B:127:0x0176, B:129:0x017c, B:131:0x0180, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:21:0x0045), top: B:276:0x0007 }] */
    /* JADX INFO: renamed from: dispatchKeyEvent-YhN2O0w, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m359dispatchKeyEventYhN2O0w(android.view.KeyEvent r13, kotlin.jvm.functions.Function0 r14) {
        /*
            Method dump skipped, instruction units count: 860
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.m359dispatchKeyEventYhN2O0w(android.view.KeyEvent, kotlin.jvm.functions.Function0):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005e A[PHI: r14
  0x005e: PHI (r14v8 androidx.compose.ui.focus.FocusRequester) = (r14v6 androidx.compose.ui.focus.FocusRequester), (r14v10 androidx.compose.ui.focus.FocusRequester) binds: [B:38:0x0079, B:23:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: focusSearch-ULY8qGw, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Boolean m360focusSearchULY8qGw(int r18, androidx.compose.ui.geometry.Rect r19, kotlin.jvm.functions.Function1 r20) {
        /*
            Method dump skipped, instruction units count: 537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.m360focusSearchULY8qGw(int, androidx.compose.ui.geometry.Rect, kotlin.jvm.functions.Function1):java.lang.Boolean");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: moveFocus-3ESFkO8, reason: not valid java name */
    public final boolean m361moveFocus3ESFkO8(final int i) {
        boolean zRequestInteropFocus;
        View viewFindNextFocus;
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = Boolean.FALSE;
        FocusTargetNode focusTargetNode = this.activeFocusTargetNode;
        AndroidComposeView androidComposeView = this.platformFocusOwner;
        Boolean boolM360focusSearchULY8qGw = m360focusSearchULY8qGw(i, androidComposeView.getEmbeddedViewFocusRect(), new Function1() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$moveFocus$focusSearchSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ref$ObjectRef.element = Boolean.valueOf(((FocusTargetNode) obj).m364requestFocus3ESFkO8(i));
                return (Boolean) ref$ObjectRef.element;
            }
        });
        if (!Intrinsics.areEqual(boolM360focusSearchULY8qGw, Boolean.TRUE) || focusTargetNode == this.activeFocusTargetNode) {
            if (boolM360focusSearchULY8qGw != null && ref$ObjectRef.element != null) {
                if (!boolM360focusSearchULY8qGw.booleanValue() || !((Boolean) ref$ObjectRef.element).booleanValue()) {
                    if (i != 1 && i != 2) {
                        if (i != 7 && i != 8) {
                            Integer numM356toAndroidFocusDirection3ESFkO8 = FocusInteropUtils_androidKt.m356toAndroidFocusDirection3ESFkO8(i);
                            if (numM356toAndroidFocusDirection3ESFkO8 == null) {
                                throw new IllegalStateException("Invalid focus direction");
                            }
                            int iIntValue = numM356toAndroidFocusDirection3ESFkO8.intValue();
                            Rect embeddedViewFocusRect = androidComposeView.getEmbeddedViewFocusRect();
                            android.graphics.Rect androidRect = embeddedViewFocusRect != null ? RectHelper_androidKt.toAndroidRect(embeddedViewFocusRect) : null;
                            Object obj = FocusFinderCompat.FocusFinderThreadLocal.get();
                            obj.getClass();
                            FocusFinderCompat focusFinderCompat = (FocusFinderCompat) obj;
                            if (androidRect == null) {
                                viewFindNextFocus = focusFinderCompat.findNextFocus(iIntValue, androidComposeView.findFocus(), androidComposeView);
                            } else {
                                focusFinderCompat.cachedFocusedRect.set(androidRect);
                                android.graphics.Rect rect = focusFinderCompat.cachedFocusedRect;
                                ArrayList<View> arrayList = focusFinderCompat.tmpList;
                                try {
                                    arrayList.clear();
                                    androidComposeView.addFocusables(arrayList, iIntValue, androidComposeView.isInTouchMode() ? 1 : 0);
                                    View viewFindNextFocus2 = arrayList.isEmpty() ? null : focusFinderCompat.findNextFocus(iIntValue, rect, null, androidComposeView, arrayList);
                                    arrayList.clear();
                                    viewFindNextFocus = viewFindNextFocus2;
                                } catch (Throwable th) {
                                    arrayList.clear();
                                    throw th;
                                }
                            }
                            if (viewFindNextFocus != null) {
                                zRequestInteropFocus = FocusInteropUtils_androidKt.requestInteropFocus(viewFindNextFocus, Integer.valueOf(iIntValue), androidRect);
                            }
                            if (!zRequestInteropFocus) {
                            }
                        }
                        zRequestInteropFocus = false;
                        if (!zRequestInteropFocus) {
                        }
                    } else if (m358clearFocusI7lrPNg(i, false, false)) {
                        Boolean boolM360focusSearchULY8qGw2 = m360focusSearchULY8qGw(i, null, new Function1() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$takeFocus$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Boolean.valueOf(((FocusTargetNode) obj2).m364requestFocus3ESFkO8(i));
                            }
                        });
                        if (boolM360focusSearchULY8qGw2 != null ? boolM360focusSearchULY8qGw2.booleanValue() : false) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void setActiveFocusTargetNode(FocusTargetNode focusTargetNode) {
        FocusTargetNode focusTargetNode2 = this.activeFocusTargetNode;
        this.activeFocusTargetNode = focusTargetNode;
        MutableObjectList mutableObjectList = this.listeners;
        Object[] objArr = mutableObjectList.content;
        int i = mutableObjectList._size;
        for (int i2 = 0; i2 < i; i2++) {
            ((AndroidAutofillManager) objArr[i2]).onFocusChanged(focusTargetNode2, focusTargetNode);
        }
    }
}
