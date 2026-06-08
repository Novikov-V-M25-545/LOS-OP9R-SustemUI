package androidx.compose.ui.modifier;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.BackwardsCompatNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ModifierLocalManager {
    public MutableVector inserted;
    public MutableVector insertedLocal;
    public boolean invalidated;
    public AndroidComposeView owner;
    public MutableVector removed;
    public MutableVector removedLocal;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static void invalidateConsumersOfNodeForKey(Modifier.Node node, ProvidableModifierLocal providableModifierLocal, Set set) {
        if (!node.node.isAttached) {
            InlineClassHelperKt.throwIllegalStateException("visitSubtreeIf called on an unattached node");
        }
        MutableVector mutableVector = new MutableVector(0, new Modifier.Node[16]);
        Modifier.Node node2 = node.node;
        Modifier.Node node3 = node2.child;
        if (node3 == null) {
            DelegatableNodeKt.access$addLayoutNodeChildren(mutableVector, node2);
        } else {
            mutableVector.add(node3);
        }
        while (true) {
            int i = mutableVector.size;
            if (i == 0) {
                return;
            }
            Modifier.Node node4 = (Modifier.Node) mutableVector.removeAt(i - 1);
            if ((node4.aggregateChildKindSet & 32) != 0) {
                for (Modifier.Node node5 = node4; node5 != null; node5 = node5.child) {
                    if ((node5.kindSet & 32) != 0) {
                        ?? Access$pop = node5;
                        ?? mutableVector2 = 0;
                        while (Access$pop != 0) {
                            if (Access$pop instanceof ModifierLocalModifierNode) {
                                ModifierLocalModifierNode modifierLocalModifierNode = (ModifierLocalModifierNode) Access$pop;
                                if (modifierLocalModifierNode instanceof BackwardsCompatNode) {
                                    BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) modifierLocalModifierNode;
                                    if ((backwardsCompatNode.element instanceof ModifierLocalConsumer) && backwardsCompatNode.readValues.contains(providableModifierLocal)) {
                                        set.add(modifierLocalModifierNode);
                                    }
                                }
                                if (modifierLocalModifierNode.getProvidedValues().contains$ui_release(providableModifierLocal)) {
                                    break;
                                }
                            } else if ((Access$pop.kindSet & 32) != 0 && (Access$pop instanceof DelegatingNode)) {
                                Modifier.Node node6 = ((DelegatingNode) Access$pop).delegate;
                                int i2 = 0;
                                Access$pop = Access$pop;
                                mutableVector2 = mutableVector2;
                                while (node6 != null) {
                                    if ((node6.kindSet & 32) != 0) {
                                        i2++;
                                        mutableVector2 = mutableVector2;
                                        if (i2 == 1) {
                                            Access$pop = node6;
                                        } else {
                                            if (mutableVector2 == 0) {
                                                mutableVector2 = new MutableVector(0, new Modifier.Node[16]);
                                            }
                                            if (Access$pop != 0) {
                                                mutableVector2.add(Access$pop);
                                                Access$pop = 0;
                                            }
                                            mutableVector2.add(node6);
                                        }
                                    }
                                    node6 = node6.child;
                                    Access$pop = Access$pop;
                                    mutableVector2 = mutableVector2;
                                }
                                if (i2 == 1) {
                                }
                            }
                            Access$pop = DelegatableNodeKt.access$pop(mutableVector2);
                        }
                    }
                }
            }
            DelegatableNodeKt.access$addLayoutNodeChildren(mutableVector, node4);
        }
    }

    public final void invalidate() {
        if (this.invalidated) {
            return;
        }
        this.invalidated = true;
        AndroidComposeView androidComposeView = this.owner;
        Function0 function0 = new Function0() { // from class: androidx.compose.ui.modifier.ModifierLocalManager.invalidate.1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ModifierLocalManager modifierLocalManager = ModifierLocalManager.this;
                MutableVector mutableVector = modifierLocalManager.insertedLocal;
                MutableVector mutableVector2 = modifierLocalManager.inserted;
                MutableVector mutableVector3 = modifierLocalManager.removedLocal;
                modifierLocalManager.invalidated = false;
                HashSet hashSet = new HashSet();
                MutableVector mutableVector4 = modifierLocalManager.removed;
                Object[] objArr = mutableVector4.content;
                int i = mutableVector4.size;
                for (int i2 = 0; i2 < i; i2++) {
                    LayoutNode layoutNode = (LayoutNode) objArr[i2];
                    ProvidableModifierLocal providableModifierLocal = (ProvidableModifierLocal) mutableVector3.content[i2];
                    Modifier.Node node = layoutNode.nodes.head;
                    if (node.isAttached) {
                        ModifierLocalManager.invalidateConsumersOfNodeForKey(node, providableModifierLocal, hashSet);
                    }
                }
                mutableVector4.clear();
                mutableVector3.clear();
                Object[] objArr2 = mutableVector2.content;
                int i3 = mutableVector2.size;
                for (int i4 = 0; i4 < i3; i4++) {
                    BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) objArr2[i4];
                    ProvidableModifierLocal providableModifierLocal2 = (ProvidableModifierLocal) mutableVector.content[i4];
                    if (backwardsCompatNode.isAttached) {
                        ModifierLocalManager.invalidateConsumersOfNodeForKey(backwardsCompatNode, providableModifierLocal2, hashSet);
                    }
                }
                mutableVector2.clear();
                mutableVector.clear();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((BackwardsCompatNode) it.next()).updateModifierLocalConsumer();
                }
                return Unit.INSTANCE;
            }
        };
        if (androidComposeView.endApplyChangesListeners.indexOf(function0) >= 0) {
            return;
        }
        androidComposeView.endApplyChangesListeners.add(function0);
    }
}
