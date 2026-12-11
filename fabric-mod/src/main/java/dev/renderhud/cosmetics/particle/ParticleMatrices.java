package dev.renderhud.cosmetics.particle;

import dev.renderhud.cosmetics.particle.ParticleMath.Matrix;
import dev.renderhud.cosmetics.particle.ParticleMath.Vec3;

/** The original Matrix3f double LU inversion and float multiply order used by angular inheritance.
 * A transpose or a conventional axis-angle conversion changes the recovered result. */
final class ParticleMatrices {
    private ParticleMatrices() { }
    static Vec3 inheritedAxis(Matrix current,Matrix previous) {
        float[] inverse=invert(values(previous));
        if(inverse==null)return null;
        return axis(multiply(values(current),inverse));
    }
    static Vec3 axis(float[] delta) {
        float[] plus=delta.clone();
        for(int i=0;i<9;i++)plus[i]+=i%4==0?1f:0f;
        float[] inverse=invert(plus);
        if(inverse==null)return null;
        for(int i=0;i<9;i++)inverse[i]=(i%4==0?2f:0f)-inverse[i]*4f;
        return new Vec3(inverse[7],-inverse[6],inverse[3]);
    }
    static float[] values(Matrix m) { return new float[]{m.m00(),m.m01(),m.m02(),m.m10(),m.m11(),m.m12(),m.m20(),m.m21(),m.m22()}; }
    static float[] multiply(float[] a,float[] b) {
        float[] out=new float[9];
        for(int row=0;row<3;row++)for(int col=0;col<3;col++)out[row*3+col]=a[row*3]*b[col]+a[row*3+1]*b[3+col]+a[row*3+2]*b[6+col];
        return out;
    }
    static float[] invert(float[] matrix) {
        double[] lu=new double[9],result={1,0,0,0,1,0,0,0,1};int[] permutation=new int[3];
        for(int i=0;i<9;i++)lu[i]=matrix[i];
        if(!decompose(lu,permutation))return null;
        for(int column=0;column<3;column++) {
            int first=-1;
            for(int row=0;row<3;row++) {
                int pivot=permutation[row];double sum=result[column+3*pivot];
                result[column+3*pivot]=result[column+3*row];
                if(first>=0)for(int k=first;k<=row-1;k++)sum-=lu[row*3+k]*result[column+3*k];
                else if(sum!=0)first=row;
                result[column+3*row]=sum;
            }
            result[column+6]=result[column+6]/lu[8];
            result[column+3]=(result[column+3]-lu[5]*result[column+6])/lu[4];
            result[column]=(result[column]-lu[1]*result[column+3]-lu[2]*result[column+6])/lu[0];
        }
        float[] out=new float[9];for(int i=0;i<9;i++)out[i]=(float)result[i];return out;
    }
    private static boolean decompose(double[] lu,int[] permutation) {
        double[] scale=new double[3];int at=0;
        for(int row=0;row<3;row++) {
            double largest=0;
            for(int column=0;column<3;column++) { double value=Math.abs(lu[at++]);if(value>largest)largest=value; }
            if(largest==0)return false;scale[row]=1.0/largest;
        }
        for(int column=0;column<3;column++) {
            for(int row=0;row<column;row++) {
                int index=3*row+column;double sum=lu[index];
                for(int k=0;k<row;k++)sum-=lu[3*row+k]*lu[column+3*k];
                lu[index]=sum;
            }
            double largest=0;int pivot=-1;
            for(int row=column;row<3;row++) {
                int index=3*row+column;double sum=lu[index];
                for(int k=0;k<column;k++)sum-=lu[3*row+k]*lu[column+3*k];
                lu[index]=sum;double candidate=scale[row]*Math.abs(sum);
                if(candidate>=largest) { largest=candidate;pivot=row; }
            }
            if(pivot<0)throw new ArithmeticException("Original Matrix3f LU pivot unavailable");
            if(column!=pivot) {
                int from=3*pivot,to=3*column;
                for(int k=0;k<3;k++) { double value=lu[from];lu[from++]=lu[to];lu[to++]=value; }
                scale[pivot]=scale[column];
            }
            permutation[column]=pivot;if(lu[3*column+column]==0)return false;
            if(column!=2) {
                double reciprocal=1.0/lu[3*column+column];
                for(int row=column+1;row<3;row++)lu[3*row+column]*=reciprocal;
            }
        }
        return true;
    }
}
