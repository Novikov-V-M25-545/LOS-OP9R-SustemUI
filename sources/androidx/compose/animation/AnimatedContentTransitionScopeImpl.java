package androidx.compose.animation;

import androidx.collection.MutableScatterMap;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.ParentDataModifier;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatedContentTransitionScopeImpl implements Transition.Segment {
    public Alignment contentAlignment;
    public ParcelableSnapshotMutableState measuredSize$delegate;
    public MutableScatterMap targetSizeMap;
    public Transition transition;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class SizeModifierElement extends ModifierNodeElement {
        public AnimatedContentTransitionScopeImpl scope;
        public Transition.DeferredAnimation sizeAnimation;
        public MutableState sizeTransform;

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final Modifier.Node create() {
            Transition.DeferredAnimation deferredAnimation = this.sizeAnimation;
            MutableState mutableState = this.sizeTransform;
            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl = this.scope;
            SizeModifierNode sizeModifierNode = new SizeModifierNode();
            sizeModifierNode.sizeAnimation = deferredAnimation;
            sizeModifierNode.sizeTransform = mutableState;
            sizeModifierNode.scope = animatedContentTransitionScopeImpl;
            sizeModifierNode.lastSize = AnimatedContentKt.UnspecifiedSize;
            return sizeModifierNode;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof SizeModifierElement)) {
                return false;
            }
            SizeModifierElement sizeModifierElement = (SizeModifierElement) obj;
            return Intrinsics.areEqual(sizeModifierElement.sizeAnimation, this.sizeAnimation) && Intrinsics.areEqual(sizeModifierElement.sizeTransform, this.sizeTransform);
        }

        public final int hashCode() {
            int iHashCode = this.scope.hashCode() * 31;
            Transition.DeferredAnimation deferredAnimation = this.sizeAnimation;
            return this.sizeTransform.hashCode() + ((iHashCode + (deferredAnimation != null ? deferredAnimation.hashCode() : 0)) * 31);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final void update(Modifier.Node node) {
            SizeModifierNode sizeModifierNode = (SizeModifierNode) node;
            sizeModifierNode.sizeAnimation = this.sizeAnimation;
            sizeModifierNode.sizeTransform = this.sizeTransform;
            sizeModifierNode.scope = this.scope;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SizeModifierNode extends LayoutModifierNodeWithPassThroughIntrinsics {
        public long lastSize;
        public AnimatedContentTransitionScopeImpl scope;
        public Transition.DeferredAnimation sizeAnimation;
        public MutableState sizeTransform;

        @Override // androidx.compose.ui.node.LayoutModifierNode
        /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
        public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
            final long j2;
            final Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
            if (measureScope.isLookingAhead()) {
                j2 = (((long) placeableMo549measureBRTryo0.width) << 32) | (((long) placeableMo549measureBRTryo0.height) & 4294967295L);
            } else {
                Transition.DeferredAnimation deferredAnimation = this.sizeAnimation;
                if (deferredAnimation == null) {
                    j2 = (((long) placeableMo549measureBRTryo0.width) << 32) | (((long) placeableMo549measureBRTryo0.height) & 4294967295L);
                    this.lastSize = j2;
                } else {
                    final long j3 = (((long) placeableMo549measureBRTryo0.height) & 4294967295L) | (((long) placeableMo549measureBRTryo0.width) << 32);
                    Transition.DeferredAnimation.DeferredAnimationData deferredAnimationDataAnimate = deferredAnimation.animate(new Function1() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$size$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            long j4;
                            FiniteAnimationSpec finiteAnimationSpec;
                            Transition.Segment segment = (Transition.Segment) obj;
                            if (Intrinsics.areEqual(segment.getInitialState(), this.this$0.scope.getInitialState())) {
                                AnimatedContentTransitionScopeImpl.SizeModifierNode sizeModifierNode = this.this$0;
                                j4 = j3;
                                if (!IntSize.m762equalsimpl0(sizeModifierNode.lastSize, AnimatedContentKt.UnspecifiedSize)) {
                                    j4 = sizeModifierNode.lastSize;
                                }
                            } else {
                                State state = (State) this.this$0.scope.targetSizeMap.get(segment.getInitialState());
                                j4 = state != null ? ((IntSize) state.getValue()).packedValue : 0L;
                            }
                            State state2 = (State) this.this$0.scope.targetSizeMap.get(segment.getTargetState());
                            long j5 = state2 != null ? ((IntSize) state2.getValue()).packedValue : 0L;
                            SizeTransformImpl sizeTransformImpl = (SizeTransformImpl) this.this$0.sizeTransform.getValue();
                            return (sizeTransformImpl == null || (finiteAnimationSpec = (FiniteAnimationSpec) sizeTransformImpl.sizeAnimationSpec.invoke(IntSize.m760boximpl(j4), IntSize.m760boximpl(j5))) == null) ? AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5) : finiteAnimationSpec;
                        }
                    }, new Function1() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$size$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            long j4;
                            if (Intrinsics.areEqual(obj, this.this$0.scope.getInitialState())) {
                                AnimatedContentTransitionScopeImpl.SizeModifierNode sizeModifierNode = this.this$0;
                                j4 = j3;
                                if (!IntSize.m762equalsimpl0(sizeModifierNode.lastSize, AnimatedContentKt.UnspecifiedSize)) {
                                    j4 = sizeModifierNode.lastSize;
                                }
                            } else {
                                State state = (State) this.this$0.scope.targetSizeMap.get(obj);
                                j4 = state != null ? ((IntSize) state.getValue()).packedValue : 0L;
                            }
                            return IntSize.m760boximpl(j4);
                        }
                    });
                    this.scope.getClass();
                    j2 = ((IntSize) deferredAnimationDataAnimate.getValue()).packedValue;
                    this.lastSize = ((IntSize) deferredAnimationDataAnimate.getValue()).packedValue;
                }
            }
            return MeasureScope.layout$default(measureScope, (int) (j2 >> 32), (int) (j2 & 4294967295L), null, new Function1() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Alignment alignment = this.this$0.scope.contentAlignment;
                    Placeable placeable = placeableMo549measureBRTryo0;
                    Placeable.PlacementScope.m567place70tqf50$default((Placeable.PlacementScope) obj, placeableMo549measureBRTryo0, alignment.mo342alignKFBX0sM((((long) placeable.width) << 32) | (((long) placeable.height) & 4294967295L), j2, LayoutDirection.Ltr));
                    return Unit.INSTANCE;
                }
            }, 4, null);
        }

        @Override // androidx.compose.ui.Modifier.Node
        public final void onReset() {
            this.lastSize = AnimatedContentKt.UnspecifiedSize;
        }
    }

    @Override // androidx.compose.animation.core.Transition.Segment
    public final Object getInitialState() {
        return this.transition.getSegment().getInitialState();
    }

    @Override // androidx.compose.animation.core.Transition.Segment
    public final Object getTargetState() {
        return this.transition.getSegment().getTargetState();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ChildData implements ParentDataModifier {
        public ParcelableSnapshotMutableState isTarget$delegate;

        @Override // androidx.compose.ui.layout.ParentDataModifier
        public final Object modifyParentData(Density density, Object obj) {
            return this;
        }
    }
}
