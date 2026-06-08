package androidx.compose.runtime;

import androidx.collection.MutableIntList;
import androidx.collection.MutableObjectList;
import androidx.compose.runtime.internal.RememberEventDispatcher;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RecordingApplier implements Applier {
    public Object current;
    public MutableObjectList instances;
    public MutableIntList operations;

    @Override // androidx.compose.runtime.Applier
    public final void apply(Object obj, Function2 function2) {
        this.operations.add(7);
        MutableObjectList mutableObjectList = this.instances;
        mutableObjectList.add(function2);
        mutableObjectList.add(obj);
    }

    @Override // androidx.compose.runtime.Applier
    public final void down(Object obj) {
        this.operations.add(1);
        this.instances.add(obj);
    }

    @Override // androidx.compose.runtime.Applier
    public final Object getCurrent() {
        return this.current;
    }

    @Override // androidx.compose.runtime.Applier
    public final void insertBottomUp(int i, Object obj) {
        MutableIntList mutableIntList = this.operations;
        mutableIntList.add(5);
        mutableIntList.add(i);
        this.instances.add(obj);
    }

    @Override // androidx.compose.runtime.Applier
    public final void insertTopDown(int i, Object obj) {
        MutableIntList mutableIntList = this.operations;
        mutableIntList.add(6);
        mutableIntList.add(i);
        this.instances.add(obj);
    }

    @Override // androidx.compose.runtime.Applier
    public final void move(int i, int i2, int i3) {
        MutableIntList mutableIntList = this.operations;
        mutableIntList.add(3);
        mutableIntList.add(i);
        mutableIntList.add(i2);
        mutableIntList.add(i3);
    }

    public final void playTo(AbstractApplier abstractApplier, RememberEventDispatcher rememberEventDispatcher) {
        Exception exc;
        int i;
        MutableIntList mutableIntList = this.operations;
        int i2 = mutableIntList._size;
        MutableObjectList mutableObjectList = this.instances;
        MutableObjectList mutableObjectList2 = new MutableObjectList();
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i3 + 1;
            try {
                try {
                    switch (mutableIntList.get(i3)) {
                        case 0:
                            abstractApplier.up();
                            i3 = i5;
                            break;
                        case 1:
                            int i6 = i4 + 1;
                            abstractApplier.down(mutableObjectList.get(i4));
                            i4 = i6;
                            i3 = i5;
                            break;
                        case 2:
                            int i7 = i3 + 2;
                            i3 += 3;
                            abstractApplier.remove(mutableIntList.get(i5), mutableIntList.get(i7));
                            break;
                        case 3:
                            int i8 = i3 + 2;
                            try {
                                int i9 = i3 + 3;
                                try {
                                    i3 += 4;
                                    abstractApplier.move(mutableIntList.get(i5), mutableIntList.get(i8), mutableIntList.get(i9));
                                } catch (Exception e) {
                                    exc = e;
                                    i3 = i9;
                                    throw new ComposePausableCompositionException(mutableObjectList, mutableObjectList2, mutableIntList, i3, exc);
                                }
                            } catch (Exception e2) {
                                exc = e2;
                                i3 = i8;
                            }
                            break;
                        case 4:
                            abstractApplier.clear();
                            i3 = i5;
                            break;
                        case 5:
                            i3 += 2;
                            i = i4 + 1;
                            abstractApplier.insertBottomUp(mutableIntList.get(i5), mutableObjectList.get(i4));
                            i4 = i;
                            break;
                        case 6:
                            i3 += 2;
                            try {
                                i = i4 + 1;
                                abstractApplier.insertTopDown(mutableIntList.get(i5), mutableObjectList.get(i4));
                                i4 = i;
                            } catch (Exception e3) {
                                exc = e3;
                                throw new ComposePausableCompositionException(mutableObjectList, mutableObjectList2, mutableIntList, i3, exc);
                            }
                            break;
                        case 7:
                            int i10 = i4 + 1;
                            Object obj = mutableObjectList.get(i4);
                            TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, obj);
                            i4 += 2;
                            abstractApplier.apply(mutableObjectList.get(i10), (Function2) obj);
                            i3 = i5;
                            break;
                        case 8:
                            Object obj2 = abstractApplier.current;
                            if (obj2 instanceof ComposeNodeLifecycleCallback) {
                                ComposeNodeLifecycleCallback composeNodeLifecycleCallback = (ComposeNodeLifecycleCallback) obj2;
                                if (rememberEventDispatcher.leaving.remove(composeNodeLifecycleCallback)) {
                                    composeNodeLifecycleCallback.onDeactivate();
                                }
                            }
                            mutableObjectList2.add(obj2);
                            abstractApplier.reuse();
                            i3 = i5;
                            break;
                        default:
                            i3 = i5;
                            break;
                    }
                } catch (Exception e4) {
                    exc = e4;
                    i3 = i5;
                }
            } catch (Throwable th) {
                abstractApplier.onEndChanges();
                throw th;
            }
        }
        if (i4 != mutableObjectList._size) {
            ComposerKt.composeImmediateRuntimeError("Applier operation size mismatch");
        }
        mutableObjectList.clear();
        mutableIntList._size = 0;
        abstractApplier.onEndChanges();
    }

    @Override // androidx.compose.runtime.Applier
    public final void remove(int i, int i2) {
        MutableIntList mutableIntList = this.operations;
        mutableIntList.add(2);
        mutableIntList.add(i);
        mutableIntList.add(i2);
    }

    @Override // androidx.compose.runtime.Applier
    public final void reuse() {
        this.operations.add(8);
    }

    @Override // androidx.compose.runtime.Applier
    public final void up() {
        this.operations.add(0);
    }
}
