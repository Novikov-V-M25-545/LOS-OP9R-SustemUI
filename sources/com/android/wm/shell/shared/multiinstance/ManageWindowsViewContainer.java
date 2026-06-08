package com.android.wm.shell.shared.multiinstance;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.Property;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.window.TaskSnapshot;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ManageWindowsViewContainer {
    public final Context context;
    public final int menuBackgroundColor;
    public ManageWindowsView menuView;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ManageWindowsView {
        public List animators;
        public Context context;
        public List iconViews;
        public LinearLayout menuBaseView;
        public int menuWidth;
        public Function1 onIconClickListener;
        public Function0 onOutsideClickListener;
        public int scrollableMenuHeight;
        public ScrollView scrollableMenuView;

        /* JADX INFO: renamed from: com.android.wm.shell.shared.multiinstance.ManageWindowsViewContainer$ManageWindowsView$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass2 implements View.OnTouchListener {
            public /* synthetic */ ManageWindowsView this$0;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                Function0 function0;
                if (motionEvent.getActionMasked() != 4 || (function0 = this.this$0.onOutsideClickListener) == null) {
                    return false;
                }
                function0.invoke();
                return false;
            }
        }

        public final void animateView(View view, float f, float f2, float f3, float f4, long j) {
            List list = this.animators;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, f, f2);
            objectAnimatorOfFloat.setDuration(200L);
            list.add(objectAnimatorOfFloat);
            List list2 = this.animators;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, f, f2);
            objectAnimatorOfFloat2.setDuration(200L);
            list2.add(objectAnimatorOfFloat2);
            List list3 = this.animators;
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, f3, f4);
            objectAnimatorOfFloat3.setDuration(100L);
            objectAnimatorOfFloat3.setStartDelay(j);
            list3.add(objectAnimatorOfFloat3);
        }

        public final float getDimensionPixelSize(float f) {
            return TypedValue.applyDimension(1, f, this.context.getResources().getDisplayMetrics());
        }
    }

    public ManageWindowsViewContainer(int i, Context context) {
        this.context = context;
        this.menuBackgroundColor = i;
    }

    public abstract void addToContainer(ManageWindowsView manageWindowsView);

    public final void animateClose() {
        ManageWindowsView manageWindowsView = this.menuView;
        if (manageWindowsView == null) {
            manageWindowsView = null;
        }
        ManageWindowsView manageWindowsView2 = manageWindowsView;
        final ManageWindowsViewContainer$$ExternalSyntheticLambda0 manageWindowsViewContainer$$ExternalSyntheticLambda0 = new ManageWindowsViewContainer$$ExternalSyntheticLambda0();
        manageWindowsViewContainer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        manageWindowsView2.animateView(manageWindowsView2.scrollableMenuView, 1.0f, 0.8f, 1.0f, 0.0f, 0L);
        Iterator it = manageWindowsView2.iconViews.iterator();
        while (it.hasNext()) {
            manageWindowsView2.animateView((SurfaceView) it.next(), 1.0f, 0.8f, 1.0f, 0.0f, 50L);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(manageWindowsView2.animators);
        manageWindowsView2.animators.clear();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.shared.multiinstance.ManageWindowsViewContainer$ManageWindowsView$animateClose$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                manageWindowsViewContainer$$ExternalSyntheticLambda0.invoke();
            }
        });
        animatorSet.start();
    }

    public final void animateOpen() {
        ManageWindowsView manageWindowsView = this.menuView;
        if (manageWindowsView == null) {
            manageWindowsView = null;
        }
        ManageWindowsView manageWindowsView2 = manageWindowsView;
        manageWindowsView2.animateView(manageWindowsView2.scrollableMenuView, 0.8f, 1.0f, 0.0f, 1.0f, 0L);
        Iterator it = manageWindowsView2.iconViews.iterator();
        while (it.hasNext()) {
            manageWindowsView2.animateView((SurfaceView) it.next(), 0.8f, 1.0f, 0.0f, 1.0f, 50L);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(manageWindowsView2.animators);
        manageWindowsView2.animators.clear();
        animatorSet.start();
    }

    public final void createMenu(List list, Function1 function1, Function0 function0) {
        Iterator it;
        Bitmap bitmapCreateBitmap;
        boolean z;
        Bitmap bitmapCreateScaledBitmap;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Pair) obj).getSecond() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            Pair pair = (Pair) obj2;
            int iIntValue = ((Number) pair.component1()).intValue();
            TaskSnapshot taskSnapshot = (TaskSnapshot) pair.component2();
            Integer numValueOf = Integer.valueOf(iIntValue);
            taskSnapshot.getClass();
            arrayList2.add(new Pair(numValueOf, Bitmap.wrapHardwareBuffer(taskSnapshot.getHardwareBuffer(), taskSnapshot.getColorSpace())));
        }
        Context context = this.context;
        ManageWindowsView manageWindowsView = new ManageWindowsView();
        manageWindowsView.context = context;
        manageWindowsView.animators = new ArrayList();
        manageWindowsView.iconViews = new ArrayList();
        ScrollView scrollView = new ScrollView(context);
        scrollView.setVerticalScrollBarEnabled(false);
        manageWindowsView.scrollableMenuView = scrollView;
        LinearLayout linearLayout = new LinearLayout(context);
        manageWindowsView.menuBaseView = linearLayout;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2);
        layoutParams.flags = 262152;
        scrollView.addView(linearLayout, layoutParams);
        linearLayout.setOrientation(1);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        float dimensionPixelSize = manageWindowsView.getDimensionPixelSize(26.0f);
        float[] fArr = new float[8];
        for (int i3 = 0; i3 < 8; i3++) {
            fArr[i3] = dimensionPixelSize;
        }
        shapeDrawable.setShape(new RoundRectShape(fArr, null, null));
        shapeDrawable.getPaint().setColor(this.menuBackgroundColor);
        manageWindowsView.scrollableMenuView.setAlpha(0.0f);
        manageWindowsView.scrollableMenuView.setBackground(shapeDrawable);
        manageWindowsView.scrollableMenuView.setElevation(manageWindowsView.getDimensionPixelSize(1.0f));
        ScrollView scrollView2 = manageWindowsView.scrollableMenuView;
        ManageWindowsView.AnonymousClass2 anonymousClass2 = new ManageWindowsView.AnonymousClass2();
        anonymousClass2.this$0 = manageWindowsView;
        VarHandle.storeStoreFence();
        scrollView2.setOnTouchListener(anonymousClass2);
        VarHandle.storeStoreFence();
        manageWindowsView.onOutsideClickListener = function0;
        manageWindowsView.onIconClickListener = function1;
        manageWindowsView.menuWidth = 0;
        manageWindowsView.menuBaseView.removeAllViews();
        float dimensionPixelSize2 = manageWindowsView.getDimensionPixelSize(127.5f);
        float dimensionPixelSize3 = manageWindowsView.getDimensionPixelSize(204.0f);
        float dimensionPixelSize4 = manageWindowsView.getDimensionPixelSize(16.0f);
        float dimensionPixelSize5 = manageWindowsView.getDimensionPixelSize(16.0f);
        Iterator it2 = arrayList2.iterator();
        int i4 = 0;
        LinearLayout linearLayout2 = null;
        while (it2.hasNext()) {
            int i5 = i4 + 1;
            Pair pair2 = (Pair) it2.next();
            int iIntValue2 = ((Number) pair2.getFirst()).intValue();
            Bitmap bitmap = (Bitmap) pair2.getSecond();
            if (i4 % 3 == 0) {
                linearLayout2 = new LinearLayout(manageWindowsView.context);
                linearLayout2.setOrientation(i);
                manageWindowsView.menuBaseView.addView(linearLayout2);
                int i6 = (int) (dimensionPixelSize2 + dimensionPixelSize5);
                if (i4 < 6) {
                    manageWindowsView.scrollableMenuHeight += i6;
                }
            }
            if (bitmap != null) {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                float f = width;
                float f2 = height;
                it = it2;
                float f3 = f2 * 1.6f;
                if (f > f3) {
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (int) ((f - f3) / 2), 0, (int) f3, height);
                } else {
                    float f4 = f / 1.6f;
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, (int) ((f2 - f4) / 2), width, (int) f4);
                }
            } else {
                it = it2;
                bitmapCreateBitmap = null;
            }
            if (bitmapCreateBitmap != null) {
                z = true;
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, (int) dimensionPixelSize3, (int) dimensionPixelSize2, true);
            } else {
                z = true;
                bitmapCreateScaledBitmap = null;
            }
            SurfaceView surfaceView = new SurfaceView(manageWindowsView.context);
            surfaceView.setCornerRadius(dimensionPixelSize4);
            surfaceView.setZOrderOnTop(z);
            surfaceView.setContentDescription(manageWindowsView.context.getResources().getString(R.string.manage_windows_icon_text, Integer.valueOf(i5)));
            ManageWindowsViewContainer$ManageWindowsView$generateIconViews$1 manageWindowsViewContainer$ManageWindowsView$generateIconViews$1 = new ManageWindowsViewContainer$ManageWindowsView$generateIconViews$1();
            manageWindowsViewContainer$ManageWindowsView$generateIconViews$1.this$0 = manageWindowsView;
            manageWindowsViewContainer$ManageWindowsView$generateIconViews$1.$taskId = iIntValue2;
            VarHandle.storeStoreFence();
            surfaceView.setOnClickListener(manageWindowsViewContainer$ManageWindowsView$generateIconViews$1);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) dimensionPixelSize3, (int) dimensionPixelSize2);
            int i7 = (int) dimensionPixelSize5;
            marginLayoutParams.setMarginStart(i7);
            marginLayoutParams.topMargin = i7;
            surfaceView.setLayoutParams(marginLayoutParams);
            if (i4 < 3) {
                manageWindowsView.menuWidth += (int) (dimensionPixelSize3 + dimensionPixelSize5);
            }
            if (linearLayout2 != null) {
                linearLayout2.addView(surfaceView);
            }
            surfaceView.setAlpha(0.0f);
            manageWindowsView.iconViews.add(surfaceView);
            surfaceView.requestLayout();
            if (linearLayout2 != null) {
                ManageWindowsViewContainer$ManageWindowsView$generateIconViews$3 manageWindowsViewContainer$ManageWindowsView$generateIconViews$3 = new ManageWindowsViewContainer$ManageWindowsView$generateIconViews$3();
                manageWindowsViewContainer$ManageWindowsView$generateIconViews$3.$appSnapshotButton = surfaceView;
                manageWindowsViewContainer$ManageWindowsView$generateIconViews$3.$scaledSnapshotBitmap = bitmapCreateScaledBitmap;
                VarHandle.storeStoreFence();
                linearLayout2.post(manageWindowsViewContainer$ManageWindowsView$generateIconViews$3);
            }
            i4 = i5;
            i = 0;
            it2 = it;
        }
        int i8 = (int) dimensionPixelSize5;
        manageWindowsView.menuWidth += i8;
        manageWindowsView.scrollableMenuHeight += i8;
        this.menuView = manageWindowsView;
        addToContainer(manageWindowsView);
    }

    public abstract void removeFromContainer();
}
