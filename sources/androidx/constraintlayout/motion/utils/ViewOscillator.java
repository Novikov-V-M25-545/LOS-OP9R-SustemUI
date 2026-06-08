package androidx.constraintlayout.motion.utils;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$1;
import androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator;
import androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint;
import androidx.constraintlayout.core.motion.utils.MonotonicCurveFit;
import androidx.constraintlayout.core.motion.utils.Oscillator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ViewOscillator {
    public KeyCycleOscillator$CycleOscillator mCycleOscillator;
    public String mType;
    public int mWaveShape = 0;
    public String mWaveString = null;
    public int mVariesBy = 0;
    public final ArrayList mWavePoints = new ArrayList();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AlphaSet extends ViewOscillator {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AlphaSet(int i) {
            this.$r8$classId = i;
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public final void setProperty(View view, float f) {
            switch (this.$r8$classId) {
                case 0:
                    view.setAlpha(get(f));
                    break;
                case 1:
                    view.setElevation(get(f));
                    break;
                case 2:
                    view.setRotation(get(f));
                    break;
                case 3:
                    view.setRotationX(get(f));
                    break;
                case 4:
                    view.setRotationY(get(f));
                    break;
                case 5:
                    view.setScaleX(get(f));
                    break;
                case 6:
                    view.setScaleY(get(f));
                    break;
                case 7:
                    view.setTranslationX(get(f));
                    break;
                case 8:
                    view.setTranslationY(get(f));
                    break;
                default:
                    view.setTranslationZ(get(f));
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CustomSet extends ViewOscillator {
        public ConstraintAttribute mCustom;
        public float[] mValue;

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public final void setCustom(ConstraintAttribute constraintAttribute) {
            this.mCustom = constraintAttribute;
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public final void setProperty(View view, float f) {
            float[] fArr = this.mValue;
            fArr[0] = get(f);
            CustomSupport.setInterpolatedValue(this.mCustom, view, fArr);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ProgressSet extends ViewOscillator {
        public boolean mNoMethod;

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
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
                    Log.e("ViewOscillator", "unable to setProgress", e);
                } catch (InvocationTargetException e2) {
                    Log.e("ViewOscillator", "unable to setProgress", e2);
                }
            }
        }
    }

    public static ViewOscillator makeSpline(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = 1;
        if (str.startsWith("CUSTOM")) {
            CustomSet customSet = new CustomSet();
            customSet.mValue = new float[1];
            return customSet;
        }
        i = 9;
        i2 = 8;
        i3 = 7;
        i4 = 6;
        i5 = 5;
        i6 = 4;
        i7 = 3;
        i8 = 2;
        i9 = 0;
        switch (str) {
            case "rotationX":
                return new AlphaSet(i7);
            case "rotationY":
                return new AlphaSet(i6);
            case "translationX":
                return new AlphaSet(i3);
            case "translationY":
                return new AlphaSet(i2);
            case "translationZ":
                return new AlphaSet(i);
            case "progress":
                ProgressSet progressSet = new ProgressSet();
                progressSet.mNoMethod = false;
                return progressSet;
            case "scaleX":
                return new AlphaSet(i5);
            case "scaleY":
                return new AlphaSet(i4);
            case "waveVariesBy":
                return new AlphaSet(i9);
            case "rotation":
                return new AlphaSet(i8);
            case "elevation":
                return new AlphaSet(i10);
            case "transitionPathRotate":
                return new PathRotateSet();
            case "alpha":
                return new AlphaSet(i9);
            case "waveOffset":
                return new AlphaSet(i9);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float get(float r22) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.utils.ViewOscillator.get(float):float");
    }

    public abstract void setProperty(View view, float f);

    public final void setup() {
        int i;
        double[][] dArr;
        int i2;
        int i3;
        int i4;
        double d;
        int i5;
        int size = this.mWavePoints.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.mWavePoints, new KeyCycleOscillator$1());
        double[] dArr2 = new double[size];
        int i6 = 2;
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        int i7 = this.mWaveShape;
        String str = this.mWaveString;
        KeyCycleOscillator$CycleOscillator keyCycleOscillator$CycleOscillator = new KeyCycleOscillator$CycleOscillator();
        Oscillator oscillator = new Oscillator();
        oscillator.mPeriod = new float[0];
        oscillator.mPosition = new double[0];
        keyCycleOscillator$CycleOscillator.mOscillator = oscillator;
        oscillator.mType = i7;
        if (str != null) {
            double[] dArr4 = new double[str.length() / 2];
            int iIndexOf = str.indexOf(40) + 1;
            i3 = 3;
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            int i8 = 0;
            i4 = 0;
            while (iIndexOf2 != -1) {
                dArr4[i8] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
                int i9 = iIndexOf2 + 1;
                i8++;
                iIndexOf = i9;
                iIndexOf2 = str.indexOf(44, i9);
            }
            dArr4[i8] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
            double[] dArrCopyOf = Arrays.copyOf(dArr4, i8 + 1);
            int length = (dArrCopyOf.length * 3) - 2;
            int length2 = dArrCopyOf.length - 1;
            double d2 = 1.0d / ((double) length2);
            i2 = 1;
            double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
            double[] dArr6 = new double[length];
            d = 1.0d;
            int i10 = 0;
            while (i10 < dArrCopyOf.length) {
                double d3 = dArrCopyOf[i10];
                int i11 = i10 + length2;
                dArr5[i11][0] = d3;
                int i12 = i6;
                double[][] dArr7 = dArr3;
                double d4 = ((double) i10) * d2;
                dArr6[i11] = d4;
                if (i10 > 0) {
                    int i13 = (length2 * 2) + i10;
                    dArr5[i13][0] = d3 + 1.0d;
                    dArr6[i13] = d4 + 1.0d;
                    int i14 = i10 - 1;
                    dArr5[i14][0] = (d3 - 1.0d) - d2;
                    dArr6[i14] = (d4 - 1.0d) - d2;
                }
                i10++;
                i6 = i12;
                dArr3 = dArr7;
            }
            i = i6;
            dArr = dArr3;
            oscillator.mCustomCurve = new MonotonicCurveFit(dArr6, dArr5);
        } else {
            i = 2;
            dArr = dArr3;
            i2 = 1;
            i3 = 3;
            i4 = 0;
            d = 1.0d;
        }
        keyCycleOscillator$CycleOscillator.mValues = new float[size];
        keyCycleOscillator$CycleOscillator.mPosition = new double[size];
        keyCycleOscillator$CycleOscillator.mPeriod = new float[size];
        keyCycleOscillator$CycleOscillator.mOffsetArr = new float[size];
        keyCycleOscillator$CycleOscillator.mPhaseArr = new float[size];
        float[] fArr = new float[size];
        this.mCycleOscillator = keyCycleOscillator$CycleOscillator;
        ArrayList arrayList = this.mWavePoints;
        int size2 = arrayList.size();
        int i15 = i4;
        int i16 = i15;
        while (i16 < size2) {
            Object obj = arrayList.get(i16);
            i16++;
            KeyCycleOscillator$WavePoint keyCycleOscillator$WavePoint = (KeyCycleOscillator$WavePoint) obj;
            float f = keyCycleOscillator$WavePoint.mPeriod;
            dArr2[i15] = ((double) f) * 0.01d;
            double[] dArr8 = dArr[i15];
            float f2 = keyCycleOscillator$WavePoint.mValue;
            dArr8[i4] = f2;
            float f3 = keyCycleOscillator$WavePoint.mOffset;
            dArr8[i2] = f3;
            float f4 = keyCycleOscillator$WavePoint.mPhase;
            dArr8[i] = f4;
            KeyCycleOscillator$CycleOscillator keyCycleOscillator$CycleOscillator2 = this.mCycleOscillator;
            keyCycleOscillator$CycleOscillator2.mPosition[i15] = ((double) keyCycleOscillator$WavePoint.mPosition) / 100.0d;
            keyCycleOscillator$CycleOscillator2.mPeriod[i15] = f;
            keyCycleOscillator$CycleOscillator2.mOffsetArr[i15] = f3;
            keyCycleOscillator$CycleOscillator2.mPhaseArr[i15] = f4;
            keyCycleOscillator$CycleOscillator2.mValues[i15] = f2;
            i15++;
        }
        KeyCycleOscillator$CycleOscillator keyCycleOscillator$CycleOscillator3 = this.mCycleOscillator;
        float[] fArr2 = keyCycleOscillator$CycleOscillator3.mPeriod;
        Oscillator oscillator2 = keyCycleOscillator$CycleOscillator3.mOscillator;
        double[] dArr9 = keyCycleOscillator$CycleOscillator3.mPosition;
        int length3 = dArr9.length;
        int i17 = i;
        int[] iArr = new int[i17];
        iArr[i2] = i3;
        iArr[i4] = length3;
        double[][] dArr10 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iArr);
        float[] fArr3 = keyCycleOscillator$CycleOscillator3.mValues;
        keyCycleOscillator$CycleOscillator3.mSplineValueCache = new double[fArr3.length + i17];
        double[] dArr11 = new double[fArr3.length + i17];
        double d5 = 0.0d;
        if (dArr9[i4] > 0.0d) {
            oscillator2.addPoint(0.0d, fArr2[i4]);
        }
        int length4 = dArr9.length - 1;
        if (dArr9[length4] < d) {
            oscillator2.addPoint(d, fArr2[length4]);
        }
        for (int i18 = i4; i18 < dArr10.length; i18++) {
            double[] dArr12 = dArr10[i18];
            dArr12[i4] = keyCycleOscillator$CycleOscillator3.mOffsetArr[i18];
            dArr12[i2] = keyCycleOscillator$CycleOscillator3.mPhaseArr[i18];
            dArr12[2] = fArr3[i18];
            oscillator2.addPoint(dArr9[i18], fArr2[i18]);
        }
        double d6 = 0.0d;
        int i19 = i4;
        while (true) {
            float[] fArr4 = oscillator2.mPeriod;
            if (i19 >= fArr4.length) {
                break;
            }
            d6 += (double) fArr4[i19];
            i19++;
        }
        double d7 = 0.0d;
        int i20 = i2;
        while (true) {
            float[] fArr5 = oscillator2.mPeriod;
            if (i20 >= fArr5.length) {
                break;
            }
            int i21 = i20 - 1;
            float f5 = (fArr5[i21] + fArr5[i20]) / 2.0f;
            double[] dArr13 = oscillator2.mPosition;
            d7 = ((dArr13[i20] - dArr13[i21]) * ((double) f5)) + d7;
            i20++;
        }
        int i22 = i4;
        while (true) {
            float[] fArr6 = oscillator2.mPeriod;
            if (i22 >= fArr6.length) {
                break;
            }
            fArr6[i22] = fArr6[i22] * ((float) (d6 / d7));
            i22++;
            d5 = d5;
        }
        oscillator2.mArea[i4] = d5;
        int i23 = i2;
        while (true) {
            float[] fArr7 = oscillator2.mPeriod;
            if (i23 >= fArr7.length) {
                break;
            }
            int i24 = i23 - 1;
            float f6 = (fArr7[i24] + fArr7[i23]) / 2.0f;
            double[] dArr14 = oscillator2.mPosition;
            double d8 = dArr14[i23] - dArr14[i24];
            double[] dArr15 = oscillator2.mArea;
            dArr15[i23] = (d8 * ((double) f6)) + dArr15[i24];
            i23++;
        }
        if (dArr9.length > i2) {
            i5 = i4;
            keyCycleOscillator$CycleOscillator3.mCurveFit = CurveFit.get(i5, dArr9, dArr10);
        } else {
            i5 = i4;
            keyCycleOscillator$CycleOscillator3.mCurveFit = null;
        }
        CurveFit.get(i5, dArr2, dArr);
    }

    public final String toString() {
        String string = this.mType;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        ArrayList arrayList = this.mWavePoints;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            StringBuilder sbM = PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0.m(string, "[");
            sbM.append(((KeyCycleOscillator$WavePoint) obj).mPosition);
            sbM.append(" , ");
            sbM.append(decimalFormat.format(r4.mValue));
            sbM.append("] ");
            string = sbM.toString();
        }
        return string;
    }

    public void setCustom(ConstraintAttribute constraintAttribute) {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PathRotateSet extends ViewOscillator {
        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public final void setProperty(View view, float f) {
        }
    }
}
