package androidx.compose.foundation;

import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.collection.LongObjectMapKt;
import androidx.collection.MutableLongObjectMap;
import androidx.compose.foundation.gestures.ScrollableContainerNode;
import androidx.compose.foundation.gestures.TouchInputEventSmoother;
import androidx.compose.foundation.interaction.HoverInteraction$Enter;
import androidx.compose.foundation.interaction.HoverInteraction$Exit;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction$Press;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.indirect.AndroidIndirectTouchEvent;
import androidx.compose.ui.input.indirect.IndirectTouchInputModifierNode;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNode_androidKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractClickableNode extends DelegatingNode implements PointerInputModifierNode, KeyInputModifierNode, SemanticsModifierNode, TraversableNode, CompositionLocalConsumerModifierNode, ObserverModifierNode, IndirectTouchInputModifierNode {
    public static final TraverseKey TraverseKey = new TraverseKey();
    public long centerOffset;
    public final MutableLongObjectMap currentKeyPressInteractions;
    public StandaloneCoroutine delayJob;
    public boolean enabled;
    public final FocusableNode focusableNode;
    public HoverInteraction$Enter hoverInteraction;
    public DelegatableNode indicationNode;
    public IndicationNodeFactory indicationNodeFactory;
    public Offset indirectTouchEventPressPosition;
    public PressInteraction$Press indirectTouchPressInteraction;
    public MutableInteractionSource interactionSource;
    public boolean lazilyCreateIndication;
    public IndicationNodeFactory localIndicationNodeFactory;
    public Function0 onClick;
    public String onClickLabel;
    public SuspendingPointerInputModifierNodeImpl pointerInputNode;
    public PressInteraction$Press pressInteraction;
    public Role role;
    public TouchInputEventSmoother touchInputEventSmoother;
    public final TraverseKey traverseKey;
    public boolean useLocalIndication;
    public MutableInteractionSource userProvidedInteractionSource;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TraverseKey {
    }

    public AbstractClickableNode(MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, boolean z, boolean z2, String str, Role role, Function0 function0) {
        this.interactionSource = mutableInteractionSource;
        this.indicationNodeFactory = indicationNodeFactory;
        this.useLocalIndication = z;
        this.onClickLabel = str;
        this.role = role;
        this.enabled = z2;
        this.onClick = function0;
        this.focusableNode = new FocusableNode(mutableInteractionSource, 0, new AbstractClickableNode$focusableNode$1(1, this, AbstractClickableNode.class, "onFocusChange", "onFocusChange(Z)V", 0));
        int i = LongObjectMapKt.$r8$clinit;
        this.currentKeyPressInteractions = new MutableLongObjectMap(6);
        this.centerOffset = 0L;
        MutableInteractionSource mutableInteractionSource2 = this.interactionSource;
        this.userProvidedInteractionSource = mutableInteractionSource2;
        this.lazilyCreateIndication = mutableInteractionSource2 == null;
        this.traverseKey = TraverseKey;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void applySemantics(SemanticsConfiguration semanticsConfiguration) {
        Role role = this.role;
        if (role != null) {
            SemanticsPropertiesKt.m647setRolekuIjeqM(semanticsConfiguration, role.value);
        }
        String str = this.onClickLabel;
        AbstractClickableNode$$ExternalSyntheticLambda0 abstractClickableNode$$ExternalSyntheticLambda0 = new AbstractClickableNode$$ExternalSyntheticLambda0(1);
        abstractClickableNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onClick(semanticsConfiguration, str, abstractClickableNode$$ExternalSyntheticLambda0);
        if (this.enabled) {
            this.focusableNode.applySemantics(semanticsConfiguration);
        } else {
            SemanticsPropertiesKt.disabled(semanticsConfiguration);
        }
        applyAdditionalSemantics(semanticsConfiguration);
    }

    public abstract SuspendingPointerInputModifierNodeImpl createPointerInputNodeIfNeeded();

    public final boolean delayPressInteraction() {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ClickableKt$$ExternalSyntheticLambda0 clickableKt$$ExternalSyntheticLambda0 = new ClickableKt$$ExternalSyntheticLambda0();
        clickableKt$$ExternalSyntheticLambda0.f$0 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        TraversableNodeKt.traverseAncestors(this, ScrollableContainerNode.TraverseKey, clickableKt$$ExternalSyntheticLambda0);
        if (ref$BooleanRef.element) {
            return true;
        }
        int i = Clickable_androidKt.$r8$clinit;
        ViewParent parent = DelegatableNode_androidKt.requireView(this).getParent();
        while (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = viewGroup.getParent();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void disposeInteractions() {
        /*
            r17 = this;
            r0 = r17
            androidx.collection.MutableLongObjectMap r1 = r0.currentKeyPressInteractions
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r0.interactionSource
            if (r2 == 0) goto L82
            androidx.compose.foundation.interaction.PressInteraction$Press r3 = r0.pressInteraction
            if (r3 == 0) goto L17
            androidx.compose.foundation.interaction.PressInteraction$Cancel r4 = new androidx.compose.foundation.interaction.PressInteraction$Cancel
            r4.<init>(r3)
            r3 = r2
            androidx.compose.foundation.interaction.MutableInteractionSourceImpl r3 = (androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r3
            r3.tryEmit(r4)
        L17:
            androidx.compose.foundation.interaction.PressInteraction$Press r3 = r0.indirectTouchPressInteraction
            if (r3 == 0) goto L26
            androidx.compose.foundation.interaction.PressInteraction$Cancel r4 = new androidx.compose.foundation.interaction.PressInteraction$Cancel
            r4.<init>(r3)
            r3 = r2
            androidx.compose.foundation.interaction.MutableInteractionSourceImpl r3 = (androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r3
            r3.tryEmit(r4)
        L26:
            androidx.compose.foundation.interaction.HoverInteraction$Enter r3 = r0.hoverInteraction
            if (r3 == 0) goto L35
            androidx.compose.foundation.interaction.HoverInteraction$Exit r4 = new androidx.compose.foundation.interaction.HoverInteraction$Exit
            r4.<init>(r3)
            r3 = r2
            androidx.compose.foundation.interaction.MutableInteractionSourceImpl r3 = (androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r3
            r3.tryEmit(r4)
        L35:
            java.lang.Object[] r3 = r1.values
            long[] r4 = r1.metadata
            int r5 = r4.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L82
            r6 = 0
            r7 = r6
        L40:
            r8 = r4[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L7d
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L5a:
            if (r12 >= r10) goto L7b
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L77
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r3[r13]
            androidx.compose.foundation.interaction.PressInteraction$Press r13 = (androidx.compose.foundation.interaction.PressInteraction$Press) r13
            androidx.compose.foundation.interaction.PressInteraction$Cancel r14 = new androidx.compose.foundation.interaction.PressInteraction$Cancel
            r14.<init>(r13)
            r13 = r2
            androidx.compose.foundation.interaction.MutableInteractionSourceImpl r13 = (androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r13
            r13.tryEmit(r14)
        L77:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L5a
        L7b:
            if (r10 != r11) goto L82
        L7d:
            if (r7 == r5) goto L82
            int r7 = r7 + 1
            goto L40
        L82:
            r2 = 0
            r0.pressInteraction = r2
            r0.indirectTouchPressInteraction = r2
            r0.indirectTouchEventPressPosition = r2
            r0.hoverInteraction = r2
            r1.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AbstractClickableNode.disposeInteractions():void");
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final boolean getShouldMergeDescendantSemantics() {
        return true;
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public final Object getTraverseKey() {
        return this.traverseKey;
    }

    public final void handlePressInteractionCancel(boolean z) {
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        if (mutableInteractionSource != null) {
            StandaloneCoroutine standaloneCoroutine = this.delayJob;
            if (standaloneCoroutine == null || !standaloneCoroutine.isActive()) {
                PressInteraction$Press pressInteraction$Press = z ? this.indirectTouchPressInteraction : this.pressInteraction;
                if (pressInteraction$Press != null) {
                    BuildersKt.launch$default(getCoroutineScope(), null, null, new AbstractClickableNode$handlePressInteractionCancel$1$1$1(mutableInteractionSource, pressInteraction$Press, null), 3);
                }
            } else {
                StandaloneCoroutine standaloneCoroutine2 = this.delayJob;
                if (standaloneCoroutine2 != null) {
                    standaloneCoroutine2.cancel(null);
                }
            }
            if (z) {
                this.indirectTouchPressInteraction = null;
            } else {
                this.pressInteraction = null;
            }
        }
    }

    /* JADX INFO: renamed from: handlePressInteractionRelease-3MmeM6k, reason: not valid java name */
    public final void m16handlePressInteractionRelease3MmeM6k(long j, boolean z) {
        AbstractClickableNode abstractClickableNode;
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        if (mutableInteractionSource != null) {
            StandaloneCoroutine standaloneCoroutine = this.delayJob;
            if (standaloneCoroutine == null || !standaloneCoroutine.isActive()) {
                abstractClickableNode = this;
                PressInteraction$Press pressInteraction$Press = z ? abstractClickableNode.indirectTouchPressInteraction : abstractClickableNode.pressInteraction;
                if (pressInteraction$Press != null) {
                    BuildersKt.launch$default(abstractClickableNode.getCoroutineScope(), null, null, new AbstractClickableNode$handlePressInteractionRelease$1$2$1(mutableInteractionSource, pressInteraction$Press, null), 3);
                }
            } else {
                abstractClickableNode = this;
                BuildersKt.launch$default(getCoroutineScope(), null, null, new AbstractClickableNode$handlePressInteractionRelease$1$1(abstractClickableNode, j, mutableInteractionSource, null), 3);
            }
            if (z) {
                abstractClickableNode.indirectTouchPressInteraction = null;
            } else {
                abstractClickableNode.pressInteraction = null;
            }
        }
    }

    /* JADX INFO: renamed from: handlePressInteractionStart-3MmeM6k, reason: not valid java name */
    public final void m17handlePressInteractionStart3MmeM6k(long j, boolean z) {
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        if (mutableInteractionSource != null) {
            PressInteraction$Press pressInteraction$Press = new PressInteraction$Press(j);
            if (delayPressInteraction()) {
                this.delayJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new AbstractClickableNode$handlePressInteractionStart$1$1(mutableInteractionSource, pressInteraction$Press, z, this, null), 3);
                return;
            }
            if (z) {
                this.indirectTouchPressInteraction = pressInteraction$Press;
            } else {
                this.pressInteraction = pressInteraction$Press;
            }
            BuildersKt.launch$default(getCoroutineScope(), null, null, new AbstractClickableNode$handlePressInteractionStart$1$2(mutableInteractionSource, pressInteraction$Press, null), 3);
        }
    }

    public final void initializeIndicationAndInteractionSourceIfNeeded() {
        if (this.indicationNode != null) {
            return;
        }
        IndicationNodeFactory indicationNodeFactory = this.useLocalIndication ? this.localIndicationNodeFactory : this.indicationNodeFactory;
        if (indicationNodeFactory != null) {
            if (this.interactionSource == null) {
                this.interactionSource = InteractionSourceKt.MutableInteractionSource();
            }
            this.focusableNode.update(this.interactionSource);
            MutableInteractionSource mutableInteractionSource = this.interactionSource;
            mutableInteractionSource.getClass();
            DelegatableNode delegatableNodeCreate = indicationNodeFactory.create(mutableInteractionSource);
            delegate(delegatableNodeCreate);
            this.indicationNode = delegatableNodeCreate;
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        onObservedReadsChanged();
        if (!this.lazilyCreateIndication) {
            initializeIndicationAndInteractionSourceIfNeeded();
        }
        if (this.enabled) {
            delegate(this.focusableNode);
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void onCancelPointerInput() {
        HoverInteraction$Enter hoverInteraction$Enter;
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        if (mutableInteractionSource != null && (hoverInteraction$Enter = this.hoverInteraction) != null) {
            ((MutableInteractionSourceImpl) mutableInteractionSource).tryEmit(new HoverInteraction$Exit(hoverInteraction$Enter));
        }
        this.hoverInteraction = null;
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = this.pointerInputNode;
        if (suspendingPointerInputModifierNodeImpl != null) {
            suspendingPointerInputModifierNodeImpl.onCancelPointerInput();
        }
    }

    /* JADX INFO: renamed from: onClickKeyDownEvent-ZmokQxo, reason: not valid java name */
    public abstract boolean mo18onClickKeyDownEventZmokQxo(KeyEvent keyEvent);

    /* JADX INFO: renamed from: onClickKeyUpEvent-ZmokQxo, reason: not valid java name */
    public abstract void mo19onClickKeyUpEventZmokQxo(KeyEvent keyEvent);

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        disposeInteractions();
        if (this.userProvidedInteractionSource == null) {
            this.interactionSource = null;
        }
        DelegatableNode delegatableNode = this.indicationNode;
        if (delegatableNode != null) {
            undelegate(delegatableNode);
        }
        this.indicationNode = null;
    }

    @Override // androidx.compose.ui.input.indirect.IndirectTouchInputModifierNode
    public final boolean onIndirectTouchEvent(AndroidIndirectTouchEvent androidIndirectTouchEvent) {
        initializeIndicationAndInteractionSourceIfNeeded();
        if (this.enabled) {
            if (this.touchInputEventSmoother == null) {
                this.touchInputEventSmoother = new TouchInputEventSmoother();
            }
            int i = androidIndirectTouchEvent.type;
            int i2 = androidIndirectTouchEvent.primaryAxis;
            TouchInputEventSmoother touchInputEventSmoother = this.touchInputEventSmoother;
            touchInputEventSmoother.getClass();
            long jM90smoothEventPositiondBAh8RU = touchInputEventSmoother.m90smoothEventPositiondBAh8RU(androidIndirectTouchEvent, null);
            if (i == 1) {
                if (this.indirectTouchEventPressPosition == null) {
                    this.indirectTouchEventPressPosition = Offset.m379boximpl(jM90smoothEventPositiondBAh8RU);
                    m17handlePressInteractionStart3MmeM6k(jM90smoothEventPositiondBAh8RU, true);
                    return false;
                }
            } else if (i == 3) {
                Offset offset = this.indirectTouchEventPressPosition;
                if (offset != null) {
                    long jM383minusMKHz9U = Offset.m383minusMKHz9U(jM90smoothEventPositiondBAh8RU, offset.packedValue);
                    if (Math.abs(i2 == 1 ? Float.intBitsToFloat((int) (jM383minusMKHz9U >> 32)) : i2 == 2 ? Float.intBitsToFloat((int) (4294967295L & jM383minusMKHz9U)) : Offset.m382getDistanceimpl(jM383minusMKHz9U)) > ((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.LocalViewConfiguration)).getTouchSlop()) {
                        this.indirectTouchEventPressPosition = null;
                        handlePressInteractionCancel(true);
                        return false;
                    }
                }
            } else {
                if (i != 2) {
                    handlePressInteractionCancel(true);
                    this.indirectTouchEventPressPosition = null;
                    return false;
                }
                Offset offset2 = this.indirectTouchEventPressPosition;
                if (offset2 != null) {
                    m16handlePressInteractionRelease3MmeM6k(offset2.packedValue, true);
                    this.onClick.invoke();
                    this.indirectTouchEventPressPosition = null;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0077 A[RETURN] */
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
    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    /* JADX INFO: renamed from: onKeyEvent-ZmokQxo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo20onKeyEventZmokQxo(android.view.KeyEvent r11) {
        /*
            r10 = this;
            androidx.collection.MutableLongObjectMap r0 = r10.currentKeyPressInteractions
            r10.initializeIndicationAndInteractionSourceIfNeeded()
            long r1 = androidx.compose.ui.input.key.KeyEvent_androidKt.m524getKeyZmokQxo(r11)
            boolean r3 = r10.enabled
            r4 = 3
            r5 = 0
            r6 = 1
            r7 = 0
            if (r3 == 0) goto L4a
            int r3 = androidx.compose.ui.input.key.KeyEvent_androidKt.m525getTypeZmokQxo(r11)
            r8 = 2
            if (r3 != r8) goto L4a
            boolean r3 = androidx.compose.foundation.ClickableKt.m44isEnterZmokQxo(r11)
            if (r3 == 0) goto L4a
            boolean r3 = r0.containsKey(r1)
            if (r3 != 0) goto L40
            androidx.compose.foundation.interaction.PressInteraction$Press r3 = new androidx.compose.foundation.interaction.PressInteraction$Press
            long r8 = r10.centerOffset
            r3.<init>(r8)
            r0.set(r1, r3)
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r10.interactionSource
            if (r0 == 0) goto L3e
            kotlinx.coroutines.CoroutineScope r0 = r10.getCoroutineScope()
            androidx.compose.foundation.AbstractClickableNode$onKeyEvent$1 r1 = new androidx.compose.foundation.AbstractClickableNode$onKeyEvent$1
            r1.<init>(r10, r3, r5)
            kotlinx.coroutines.BuildersKt.launch$default(r0, r5, r5, r1, r4)
        L3e:
            r0 = r6
            goto L41
        L40:
            r0 = r7
        L41:
            boolean r10 = r10.mo18onClickKeyDownEventZmokQxo(r11)
            if (r10 != 0) goto L77
            if (r0 == 0) goto L78
            goto L77
        L4a:
            boolean r3 = r10.enabled
            if (r3 == 0) goto L78
            int r3 = androidx.compose.ui.input.key.KeyEvent_androidKt.m525getTypeZmokQxo(r11)
            if (r3 != r6) goto L78
            boolean r3 = androidx.compose.foundation.ClickableKt.m44isEnterZmokQxo(r11)
            if (r3 == 0) goto L78
            java.lang.Object r0 = r0.remove(r1)
            androidx.compose.foundation.interaction.PressInteraction$Press r0 = (androidx.compose.foundation.interaction.PressInteraction$Press) r0
            if (r0 == 0) goto L75
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r10.interactionSource
            if (r1 == 0) goto L72
            kotlinx.coroutines.CoroutineScope r1 = r10.getCoroutineScope()
            androidx.compose.foundation.AbstractClickableNode$onKeyEvent$2 r2 = new androidx.compose.foundation.AbstractClickableNode$onKeyEvent$2
            r2.<init>(r10, r0, r5)
            kotlinx.coroutines.BuildersKt.launch$default(r1, r5, r5, r2, r4)
        L72:
            r10.mo19onClickKeyUpEventZmokQxo(r11)
        L75:
            if (r0 == 0) goto L78
        L77:
            return r6
        L78:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AbstractClickableNode.mo20onKeyEventZmokQxo(android.view.KeyEvent):boolean");
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        if (this.useLocalIndication) {
            AbstractClickableNode$$ExternalSyntheticLambda0 abstractClickableNode$$ExternalSyntheticLambda0 = new AbstractClickableNode$$ExternalSyntheticLambda0(0);
            abstractClickableNode$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ObserverModifierNodeKt.observeReads(this, abstractClickableNode$$ExternalSyntheticLambda0);
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY, reason: not valid java name */
    public void mo21onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImplCreatePointerInputNodeIfNeeded;
        long j2 = ((j >> 33) << 32) | (((j << 32) >> 33) & 4294967295L);
        this.centerOffset = (((long) Float.floatToRawIntBits((int) (j2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L);
        initializeIndicationAndInteractionSourceIfNeeded();
        if (this.enabled && pointerEventPass == PointerEventPass.Main) {
            int i = pointerEvent.type;
            if (i == 4) {
                BuildersKt.launch$default(getCoroutineScope(), null, null, new AbstractClickableNode$onPointerEvent$1(this, null), 3);
            } else if (i == 5) {
                BuildersKt.launch$default(getCoroutineScope(), null, null, new AbstractClickableNode$onPointerEvent$2(this, null), 3);
            }
        }
        if (this.pointerInputNode == null && (suspendingPointerInputModifierNodeImplCreatePointerInputNodeIfNeeded = createPointerInputNodeIfNeeded()) != null) {
            delegate(suspendingPointerInputModifierNodeImplCreatePointerInputNodeIfNeeded);
            this.pointerInputNode = suspendingPointerInputModifierNodeImplCreatePointerInputNodeIfNeeded;
        }
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = this.pointerInputNode;
        if (suspendingPointerInputModifierNodeImpl != null) {
            suspendingPointerInputModifierNodeImpl.mo21onPointerEventH0pRuoY(pointerEvent, pointerEventPass, j);
        }
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    /* JADX INFO: renamed from: onPreKeyEvent-ZmokQxo, reason: not valid java name */
    public final boolean mo22onPreKeyEventZmokQxo(KeyEvent keyEvent) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0075  */
    /* JADX INFO: renamed from: updateCommon-O2vRcR0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m23updateCommonO2vRcR0(androidx.compose.foundation.interaction.MutableInteractionSource r4, androidx.compose.foundation.IndicationNodeFactory r5, boolean r6, boolean r7, java.lang.String r8, androidx.compose.ui.semantics.Role r9, kotlin.jvm.functions.Function0 r10) {
        /*
            r3 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r3.userProvidedInteractionSource
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L13
            r3.disposeInteractions()
            r3.userProvidedInteractionSource = r4
            r3.interactionSource = r4
            r4 = r1
            goto L14
        L13:
            r4 = r2
        L14:
            androidx.compose.foundation.IndicationNodeFactory r0 = r3.indicationNodeFactory
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 != 0) goto L1f
            r3.indicationNodeFactory = r5
            r4 = r1
        L1f:
            boolean r5 = r3.useLocalIndication
            if (r5 == r6) goto L2b
            r3.useLocalIndication = r6
            if (r6 == 0) goto L2a
            r3.onObservedReadsChanged()
        L2a:
            r4 = r1
        L2b:
            boolean r5 = r3.enabled
            androidx.compose.foundation.FocusableNode r6 = r3.focusableNode
            if (r5 == r7) goto L42
            if (r7 == 0) goto L37
            r3.delegate(r6)
            goto L3d
        L37:
            r3.undelegate(r6)
            r3.disposeInteractions()
        L3d:
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r3)
            r3.enabled = r7
        L42:
            java.lang.String r5 = r3.onClickLabel
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r8)
            if (r5 != 0) goto L4f
            r3.onClickLabel = r8
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r3)
        L4f:
            androidx.compose.ui.semantics.Role r5 = r3.role
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r9)
            if (r5 != 0) goto L5c
            r3.role = r9
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r3)
        L5c:
            r3.onClick = r10
            boolean r5 = r3.lazilyCreateIndication
            androidx.compose.foundation.interaction.MutableInteractionSource r7 = r3.userProvidedInteractionSource
            if (r7 != 0) goto L66
            r8 = r1
            goto L67
        L66:
            r8 = r2
        L67:
            if (r5 == r8) goto L75
            if (r7 != 0) goto L6c
            r2 = r1
        L6c:
            r3.lazilyCreateIndication = r2
            if (r2 != 0) goto L75
            androidx.compose.ui.node.DelegatableNode r5 = r3.indicationNode
            if (r5 != 0) goto L75
            goto L76
        L75:
            r1 = r4
        L76:
            if (r1 == 0) goto L8b
            androidx.compose.ui.node.DelegatableNode r4 = r3.indicationNode
            if (r4 != 0) goto L80
            boolean r5 = r3.lazilyCreateIndication
            if (r5 != 0) goto L8b
        L80:
            if (r4 == 0) goto L85
            r3.undelegate(r4)
        L85:
            r4 = 0
            r3.indicationNode = r4
            r3.initializeIndicationAndInteractionSourceIfNeeded()
        L8b:
            androidx.compose.foundation.interaction.MutableInteractionSource r3 = r3.interactionSource
            r6.update(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AbstractClickableNode.m23updateCommonO2vRcR0(androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.foundation.IndicationNodeFactory, boolean, boolean, java.lang.String, androidx.compose.ui.semantics.Role, kotlin.jvm.functions.Function0):void");
    }

    public void applyAdditionalSemantics(SemanticsConfiguration semanticsConfiguration) {
    }

    public void onCancelKeyInput() {
    }
}
