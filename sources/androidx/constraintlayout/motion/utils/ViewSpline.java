package androidx.constraintlayout.motion.utils;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import com.android.app.viewcapture.data.ViewNode;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ViewSpline {
    public int mCount;
    public CurveFit mCurveFit;
    public String mType;
    public int[] mTimePoints = new int[10];
    public float[] mValues = new float[10];

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AlphaSet extends ViewSpline {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AlphaSet(int i) {
            this.$r8$classId = i;
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public final void setProperty(View view, float f) {
            switch (this.$r8$classId) {
                case 0:
                    view.setAlpha(get(f));
                    break;
                case 1:
                    view.setElevation(get(f));
                    break;
                case 2:
                    view.setPivotX(get(f));
                    break;
                case 3:
                    view.setPivotY(get(f));
                    break;
                case 4:
                    view.setRotation(get(f));
                    break;
                case 5:
                    view.setRotationX(get(f));
                    break;
                case 6:
                    view.setRotationY(get(f));
                    break;
                case 7:
                    view.setScaleX(get(f));
                    break;
                case 8:
                    view.setScaleY(get(f));
                    break;
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                    view.setTranslationX(get(f));
                    break;
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                    view.setTranslationY(get(f));
                    break;
                default:
                    view.setTranslationZ(get(f));
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CustomSet extends ViewSpline {
        public SparseArray mConstraintAttributeList;
        public float[] mTempValues;

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public final void setPoint(float f, int i) {
            throw new RuntimeException("call of custom attribute setPoint");
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public final void setProperty(View view, float f) {
            this.mCurveFit.getPos(f, this.mTempValues);
            CustomSupport.setInterpolatedValue((ConstraintAttribute) this.mConstraintAttributeList.valueAt(0), view, this.mTempValues);
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public final void setup(int i) {
            int size = this.mConstraintAttributeList.size();
            int iNumberOfInterpolatedValues = ((ConstraintAttribute) this.mConstraintAttributeList.valueAt(0)).numberOfInterpolatedValues();
            double[] dArr = new double[size];
            this.mTempValues = new float[iNumberOfInterpolatedValues];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iNumberOfInterpolatedValues);
            for (int i2 = 0; i2 < size; i2++) {
                int iKeyAt = this.mConstraintAttributeList.keyAt(i2);
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.mConstraintAttributeList.valueAt(i2);
                dArr[i2] = ((double) iKeyAt) * 0.01d;
                constraintAttribute.getValuesToInterpolate(this.mTempValues);
                int i3 = 0;
                while (true) {
                    if (i3 < this.mTempValues.length) {
                        dArr2[i2][i3] = r6[i3];
                        i3++;
                    }
                }
            }
            this.mCurveFit = CurveFit.get(i, dArr, dArr2);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ProgressSet extends ViewSpline {
        public boolean mNoMethod;

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public final void setProperty(View view, float f) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(get(f));
                return;
            }
            if (this.mNoMethod) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.mNoMethod = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(get(f)));
                } catch (IllegalAccessException e) {
                    Log.e("ViewSpline", "unable to setProgress", e);
                } catch (InvocationTargetException e2) {
                    Log.e("ViewSpline", "unable to setProgress", e2);
                }
            }
        }
    }

    public final float get(float f) {
        return (float) this.mCurveFit.getPos(f);
    }

    public void setPoint(float f, int i) {
        int[] iArr = this.mTimePoints;
        if (iArr.length < this.mCount + 1) {
            this.mTimePoints = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.mValues;
            this.mValues = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.mTimePoints;
        int i2 = this.mCount;
        iArr2[i2] = i;
        this.mValues[i2] = f;
        this.mCount = i2 + 1;
    }

    public abstract void setProperty(View view, float f);

    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setup(int r18) {
        /*
            r17 = this;
            r0 = r17
            int r1 = r0.mCount
            if (r1 != 0) goto L7
            return
        L7:
            int[] r2 = r0.mTimePoints
            float[] r3 = r0.mValues
            r4 = 1
            int r1 = r1 - r4
            int r5 = r2.length
            int r5 = r5 + 10
            int[] r5 = new int[r5]
            r6 = 0
            r5[r6] = r1
            r5[r4] = r6
            r1 = 2
            r7 = r1
        L19:
            if (r7 <= 0) goto L65
            int r8 = r7 + (-1)
            r9 = r5[r8]
            int r10 = r7 + (-2)
            r11 = r5[r10]
            if (r9 >= r11) goto L63
            r12 = r2[r11]
            r13 = r9
            r14 = r13
        L29:
            if (r13 >= r11) goto L42
            r15 = r2[r13]
            if (r15 > r12) goto L3f
            r16 = r2[r14]
            r2[r14] = r15
            r2[r13] = r16
            r15 = r3[r14]
            r16 = r3[r13]
            r3[r14] = r16
            r3[r13] = r15
            int r14 = r14 + 1
        L3f:
            int r13 = r13 + 1
            goto L29
        L42:
            r12 = r2[r14]
            r13 = r2[r11]
            r2[r14] = r13
            r2[r11] = r12
            r12 = r3[r14]
            r13 = r3[r11]
            r3[r14] = r13
            r3[r11] = r12
            int r12 = r14 + (-1)
            r5[r10] = r12
            r5[r8] = r9
            int r8 = r7 + 1
            r5[r7] = r11
            int r7 = r7 + 2
            int r14 = r14 + 1
            r5[r8] = r14
            goto L19
        L63:
            r7 = r10
            goto L19
        L65:
            r2 = r4
            r3 = r2
        L67:
            int r5 = r0.mCount
            if (r2 >= r5) goto L7a
            int[] r5 = r0.mTimePoints
            int r7 = r2 + (-1)
            r7 = r5[r7]
            r5 = r5[r2]
            if (r7 == r5) goto L77
            int r3 = r3 + 1
        L77:
            int r2 = r2 + 1
            goto L67
        L7a:
            double[] r2 = new double[r3]
            int[] r1 = new int[r1]
            r1[r4] = r4
            r1[r6] = r3
            java.lang.Class r3 = java.lang.Double.TYPE
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r3, r1)
            double[][] r1 = (double[][]) r1
            r3 = r6
            r4 = r3
        L8c:
            int r5 = r0.mCount
            if (r3 >= r5) goto Lb8
            if (r3 <= 0) goto L9d
            int[] r5 = r0.mTimePoints
            r7 = r5[r3]
            int r8 = r3 + (-1)
            r5 = r5[r8]
            if (r7 != r5) goto L9d
            goto Lb5
        L9d:
            int[] r5 = r0.mTimePoints
            r5 = r5[r3]
            double r7 = (double) r5
            r9 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            double r7 = r7 * r9
            r2[r4] = r7
            r5 = r1[r4]
            float[] r7 = r0.mValues
            r7 = r7[r3]
            double r7 = (double) r7
            r5[r6] = r7
            int r4 = r4 + 1
        Lb5:
            int r3 = r3 + 1
            goto L8c
        Lb8:
            r3 = r18
            androidx.constraintlayout.core.motion.utils.CurveFit r1 = androidx.constraintlayout.core.motion.utils.CurveFit.get(r3, r2, r1)
            r0.mCurveFit = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.utils.ViewSpline.setup(int):void");
    }

    public final String toString() {
        String string = this.mType;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.mCount; i++) {
            StringBuilder sbM = PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0.m(string, "[");
            sbM.append(this.mTimePoints[i]);
            sbM.append(" , ");
            sbM.append(decimalFormat.format(this.mValues[i]));
            sbM.append("] ");
            string = sbM.toString();
        }
        return string;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PathRotate extends ViewSpline {
        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public final void setProperty(View view, float f) {
        }
    }
}
