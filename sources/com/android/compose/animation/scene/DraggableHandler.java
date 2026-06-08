package com.android.compose.animation.scene;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.unit.Velocity;
import com.android.compose.animation.scene.effect.GestureEffect;
import com.android.compose.gesture.NestedDraggable;
import com.android.compose.ui.util.SpaceVectorConverter;
import com.android.compose.ui.util.SpaceVectorConverterKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DraggableHandler implements NestedDraggable {
    public DragControllerImpl dragController;
    public final Function1 gestureEffectProvider;
    public final SceneTransitionLayoutImpl layoutImpl;
    public final Orientation orientation;
    public final DelegatingOverscrollEffect overscrollEffect;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DelegatingOverscrollEffect implements OverscrollEffect, SpaceVectorConverter {
        public /* synthetic */ SpaceVectorConverter $$delegate_0;
        public ContentKey currentContent;
        public GestureEffect currentDelegate;
        public /* synthetic */ DraggableHandler this$0;

        @Override // androidx.compose.foundation.OverscrollEffect
        /* JADX INFO: renamed from: applyToFling-BMRW4eQ */
        public final Object mo24applyToFlingBMRW4eQ(long j, Function2 function2, ContinuationImpl continuationImpl) {
            DragControllerImpl dragControllerImpl;
            float fMo825toFloatTH1AsA0$1 = this.$$delegate_0.mo825toFloatTH1AsA0$1(j);
            if (fMo825toFloatTH1AsA0$1 != 0.0f && (dragControllerImpl = this.this$0.dragController) != null && dragControllerImpl.isDrivingTransition()) {
                ensureDelegateIsNotNull(fMo825toFloatTH1AsA0$1);
            }
            GestureEffect gestureEffect = this.currentDelegate;
            setCurrentDelegate(null);
            this.currentContent = null;
            if (gestureEffect == null || !((Modifier.Node) gestureEffect.delegate.getNode()).node.isAttached) {
                Object objInvoke = function2.invoke(Velocity.m775boximpl(j), continuationImpl);
                if (objInvoke == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return objInvoke;
                }
            } else {
                Object objMo24applyToFlingBMRW4eQ = gestureEffect.mo24applyToFlingBMRW4eQ(j, function2, continuationImpl);
                if (objMo24applyToFlingBMRW4eQ == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return objMo24applyToFlingBMRW4eQ;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.foundation.OverscrollEffect
        /* JADX INFO: renamed from: applyToScroll-Rhakbz0 */
        public final long mo25applyToScrollRhakbz0(long j, int i, Function1 function1) {
            float fMo826toFloatk4lQ0M$1 = this.$$delegate_0.mo826toFloatk4lQ0M$1(j);
            if (fMo826toFloatk4lQ0M$1 == 0.0f) {
                return ((Offset) function1.invoke(Offset.m379boximpl(j))).packedValue;
            }
            ensureDelegateIsNotNull(fMo826toFloatk4lQ0M$1);
            GestureEffect gestureEffect = this.currentDelegate;
            if (gestureEffect != null) {
                return ((Modifier.Node) gestureEffect.delegate.getNode()).node.isAttached ? gestureEffect.mo25applyToScrollRhakbz0(j, i, function1) : ((Offset) function1.invoke(Offset.m379boximpl(j))).packedValue;
            }
            throw new IllegalStateException("Required value was null.");
        }

        public final void ensureDelegateIsNotNull(float f) {
            ContentKey key;
            DraggableHandler draggableHandler = this.this$0;
            if (f == 0.0f) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (isInProgress()) {
                return;
            }
            DragControllerImpl dragControllerImpl = draggableHandler.dragController;
            if (dragControllerImpl == null || !dragControllerImpl.isDrivingTransition()) {
                key = draggableHandler.layoutImpl.contentForUserActions$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getKey();
            } else {
                DragControllerImpl dragControllerImpl2 = draggableHandler.dragController;
                if (dragControllerImpl2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                SwipeAnimation swipeAnimation = dragControllerImpl2.swipeAnimation;
                swipeAnimation.getClass();
                if (f == 0.0f) {
                    throw new IllegalArgumentException(("Cannot find a content in this direction: " + f).toString());
                }
                boolean z = swipeAnimation.isUpOrLeft;
                key = ((!z || f >= 0.0f) && (z || f <= 0.0f)) ? swipeAnimation.fromContent : swipeAnimation.toContent;
            }
            if (Intrinsics.areEqual(key, this.currentContent)) {
                return;
            }
            this.currentContent = key;
            setCurrentDelegate((GestureEffect) draggableHandler.gestureEffectProvider.invoke(key));
        }

        @Override // androidx.compose.foundation.OverscrollEffect
        public final boolean isInProgress() {
            GestureEffect gestureEffect = this.currentDelegate;
            if (gestureEffect != null) {
                return gestureEffect.delegate.isInProgress();
            }
            return false;
        }

        public final void setCurrentDelegate(GestureEffect gestureEffect) {
            GestureEffect gestureEffect2 = this.currentDelegate;
            if (gestureEffect2 != null) {
                DraggableHandler draggableHandler = this.this$0;
                if (gestureEffect2.delegate.isInProgress()) {
                    BuildersKt.launch$default(draggableHandler.layoutImpl.animationScope, null, null, new DraggableHandler$DelegatingOverscrollEffect$currentDelegate$1$1(gestureEffect2, null), 3);
                }
            }
            this.currentDelegate = gestureEffect;
        }

        @Override // com.android.compose.ui.util.SpaceVectorConverter
        /* JADX INFO: renamed from: toFloat-TH1AsA0$1 */
        public final float mo825toFloatTH1AsA0$1(long j) {
            return this.$$delegate_0.mo825toFloatTH1AsA0$1(j);
        }

        @Override // com.android.compose.ui.util.SpaceVectorConverter
        /* JADX INFO: renamed from: toFloat-k-4lQ0M$1 */
        public final float mo826toFloatk4lQ0M$1(long j) {
            return this.$$delegate_0.mo826toFloatk4lQ0M$1(j);
        }

        @Override // com.android.compose.ui.util.SpaceVectorConverter
        /* JADX INFO: renamed from: toIntOffset-Bjo55l4 */
        public final long mo827toIntOffsetBjo55l4(int i) {
            return this.$$delegate_0.mo827toIntOffsetBjo55l4(i);
        }

        @Override // com.android.compose.ui.util.SpaceVectorConverter
        /* JADX INFO: renamed from: toOffset-tuRUvjQ$1 */
        public final long mo828toOffsettuRUvjQ$1(float f) {
            return this.$$delegate_0.mo828toOffsettuRUvjQ$1(f);
        }
    }

    public DraggableHandler(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Orientation orientation, Function1 function1) {
        this.layoutImpl = sceneTransitionLayoutImpl;
        this.orientation = orientation;
        this.gestureEffectProvider = function1;
        DelegatingOverscrollEffect delegatingOverscrollEffect = new DelegatingOverscrollEffect();
        delegatingOverscrollEffect.this$0 = this;
        delegatingOverscrollEffect.$$delegate_0 = SpaceVectorConverterKt.SpaceVectorConverter(orientation);
        VarHandle.storeStoreFence();
        this.overscrollEffect = delegatingOverscrollEffect;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
    @Override // com.android.compose.gesture.NestedDraggable
    /* JADX INFO: renamed from: onDragStarted-w4f02Oo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.compose.gesture.NestedDraggable.Controller mo829onDragStartedw4f02Oo(long r11, float r13, int r14, androidx.compose.ui.input.pointer.PointerType r15) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.DraggableHandler.mo829onDragStartedw4f02Oo(long, float, int, androidx.compose.ui.input.pointer.PointerType):com.android.compose.gesture.NestedDraggable$Controller");
    }

    @Override // com.android.compose.gesture.NestedDraggable
    public final boolean shouldConsumeNestedPostScroll(float f) {
        return SwipeToSceneKt.enabled(this, this.layoutImpl.contentForUserActions$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
    }

    @Override // com.android.compose.gesture.NestedDraggable
    public final boolean shouldStartDrag(PointerInputChange pointerInputChange) {
        return this.layoutImpl.swipeDetector.detectSwipe(pointerInputChange);
    }
}
