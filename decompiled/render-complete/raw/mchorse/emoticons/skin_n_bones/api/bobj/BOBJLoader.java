/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.ArrayUtils
 */
package mchorse.emoticons.skin_n_bones.api.bobj;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.vecmath.Matrix4f;
import javax.vecmath.Vector2f;
import javax.vecmath.Vector3f;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJAction;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJArmature;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJBone;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJBoneModifier;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJChannel;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJGroup;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJKeyframe;
import org.apache.commons.lang3.ArrayUtils;

public class BOBJLoader {
    public BOBJLoader() {
        super();
    }

    public static void merge(BOBJData bOBJData, BOBJData bOBJData2) {
        int n = bOBJData.vertices.size();
        int n2 = bOBJData.normals.size();
        int n3 = bOBJData.textures.size();
        bOBJData.vertices.addAll(bOBJData2.vertices);
        bOBJData.normals.addAll(bOBJData2.normals);
        bOBJData.textures.addAll(bOBJData2.textures);
        bOBJData.armatures.putAll(bOBJData2.armatures);
        for (BOBJMesh bOBJMesh : bOBJData2.meshes) {
            BOBJMesh bOBJMesh2 = bOBJMesh.add(n, n2, n3);
            bOBJMesh2.armature = bOBJData.armatures.get(bOBJMesh2.armatureName);
            bOBJData.meshes.add(bOBJMesh2);
        }
    }

    public static List<String> readAllLines(InputStream inputStream) {
        ArrayList<String> arrayList = new ArrayList<String>();
        try {
            String string;
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while ((string = bufferedReader.readLine()) != null) {
                arrayList.add(string);
            }
            bufferedReader.close();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return arrayList;
    }

    public static BOBJData readData(InputStream inputStream) {
        List<String> list = BOBJLoader.readAllLines(inputStream);
        ArrayList<Vertex> arrayList = new ArrayList<Vertex>();
        ArrayList<Vector2f> arrayList2 = new ArrayList<Vector2f>();
        ArrayList<Vector3f> arrayList3 = new ArrayList<Vector3f>();
        ArrayList<BOBJMesh> arrayList4 = new ArrayList<BOBJMesh>();
        HashMap<String, BOBJAction> hashMap = new HashMap<String, BOBJAction>();
        HashMap<String, BOBJArmature> hashMap2 = new HashMap<String, BOBJArmature>();
        BOBJMesh bOBJMesh = null;
        BOBJAction bOBJAction = null;
        BOBJGroup bOBJGroup = null;
        BOBJChannel bOBJChannel = null;
        BOBJArmature bOBJArmature = null;
        BOBJBone bOBJBone = null;
        Vertex vertex = null;
        int n = 0;
        for (String string : list) {
            String[] stringArray = string.split("\\s");
            String string2 = stringArray[0];
            if (string2.equals("o")) {
                bOBJMesh = new BOBJMesh(stringArray[1]);
                arrayList4.add(bOBJMesh);
                bOBJArmature = null;
                vertex = null;
                continue;
            }
            if (string2.equals("o_arm")) {
                bOBJMesh.armatureName = stringArray[1];
                continue;
            }
            if (string2.equals("v")) {
                if (vertex != null) {
                    vertex.eliminateTinyWeights();
                }
                vertex = new Vertex(Float.parseFloat(stringArray[1]), Float.parseFloat(stringArray[2]), Float.parseFloat(stringArray[3]));
                arrayList.add(vertex);
                continue;
            }
            if (string2.equals("vw")) {
                float f = Float.parseFloat(stringArray[2]);
                if (f == 0.0f) continue;
                vertex.weights.add(new Weight(stringArray[1], f));
                continue;
            }
            if (string2.equals("vt")) {
                arrayList2.add(new Vector2f(Float.parseFloat(stringArray[1]), Float.parseFloat(stringArray[2])));
                continue;
            }
            if (string2.equals("vn")) {
                arrayList3.add(new Vector3f(Float.parseFloat(stringArray[1]), Float.parseFloat(stringArray[2]), Float.parseFloat(stringArray[3])));
                continue;
            }
            if (string2.equals("f")) {
                bOBJMesh.faces.add(new Face(stringArray[1], stringArray[2], stringArray[3]));
                continue;
            }
            if (string2.equals("arm_name")) {
                n = 0;
                bOBJBone = null;
                bOBJArmature = new BOBJArmature(stringArray[1]);
                hashMap2.put(bOBJArmature.name, bOBJArmature);
                continue;
            }
            if (string2.equals("arm_action")) {
                bOBJArmature.action = stringArray[1];
                continue;
            }
            if (string2.equals("arm_bone")) {
                Vector3f vector3f = new Vector3f(Float.parseFloat(stringArray[3]), Float.parseFloat(stringArray[4]), Float.parseFloat(stringArray[5]));
                Matrix4f matrix4f = new Matrix4f();
                float[] fArray = new float[16];
                for (int i = 6; i < 22; ++i) {
                    fArray[i - 6] = Float.parseFloat(stringArray[i]);
                }
                matrix4f.set(fArray);
                bOBJBone = new BOBJBone(n++, stringArray[1], stringArray[2], vector3f, matrix4f);
                bOBJArmature.addBone(bOBJBone);
                continue;
            }
            if (string2.equals("arm_ik") && stringArray.length >= 2) {
                BOBJBone bOBJBone2 = bOBJArmature.bones.get(stringArray[1]);
                if (bOBJBone == null) {
                    System.out.println("Found IK modifier in BOBJ, but bone " + stringArray[1] + " doesn't exist...");
                    continue;
                }
                int n2 = stringArray.length >= 3 ? Integer.parseInt(stringArray[2]) : 1;
                boolean bl = stringArray.length >= 4 && stringArray[3].equals("true");
                bOBJBone.addModifier(new BOBJBoneModifier(bOBJBone2, n2, bl));
                continue;
            }
            if (string2.equals("an")) {
                bOBJAction = new BOBJAction(stringArray[1]);
                hashMap.put(stringArray[1], bOBJAction);
                continue;
            }
            if (string2.equals("ao")) {
                bOBJGroup = new BOBJGroup(stringArray[1]);
                bOBJAction.groups.put(stringArray[1], bOBJGroup);
                continue;
            }
            if (string2.equals("ag")) {
                bOBJChannel = new BOBJChannel(stringArray[1], Integer.parseInt(stringArray[2]));
                bOBJGroup.channels.add(bOBJChannel);
                continue;
            }
            if (!string2.equals("kf")) continue;
            bOBJChannel.keyframes.add(BOBJKeyframe.parse(stringArray));
        }
        if (vertex != null) {
            vertex.eliminateTinyWeights();
        }
        return new BOBJData(arrayList, arrayList2, arrayList3, arrayList4, hashMap, hashMap2);
    }

    public static Map<String, CompiledData> loadMeshes(BOBJData bOBJData) {
        HashMap<String, CompiledData> hashMap = new HashMap<String, CompiledData>();
        for (BOBJMesh bOBJMesh : bOBJData.meshes) {
            ArrayList<Integer> arrayList = new ArrayList<Integer>();
            List<Face> list = bOBJMesh.faces;
            int[] nArray = new int[list.size() * 3 * 4];
            float[] fArray = new float[list.size() * 3 * 4];
            float[] fArray2 = new float[list.size() * 3 * 4];
            float[] fArray3 = new float[list.size() * 3 * 2];
            float[] fArray4 = new float[list.size() * 3 * 3];
            Arrays.fill(nArray, -1);
            Arrays.fill(fArray, -1.0f);
            int n = 0;
            for (Face face : list) {
                for (IndexGroup indexGroup : face.idxGroups) {
                    BOBJLoader.processFaceVertex(n, indexGroup, bOBJMesh, bOBJData, arrayList, fArray2, fArray3, fArray4, fArray, nArray);
                    ++n;
                }
            }
            Integer[] integerArray = arrayList.toArray(new Integer[0]);
            int[] object2 = ArrayUtils.toPrimitive((Integer[])integerArray);
            hashMap.put(bOBJMesh.name, new CompiledData(fArray2, fArray3, fArray4, fArray, nArray, object2, bOBJMesh));
        }
        return hashMap;
    }

    public static CompiledData loadMesh(BOBJData bOBJData) {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        ArrayList<Face> arrayList2 = new ArrayList<Face>();
        for (BOBJMesh object22 : bOBJData.meshes) {
            arrayList2.addAll(object22.faces);
        }
        Object object3 = new float[arrayList2.size() * 3 * 4];
        float[] fArray = new float[arrayList2.size() * 3 * 2];
        float[] fArray2 = new float[arrayList2.size() * 3 * 3];
        int n = 0;
        for (Face face : arrayList2) {
            for (IndexGroup indexGroup : face.idxGroups) {
                BOBJLoader.processFaceVertex(n, indexGroup, null, bOBJData, arrayList, (float[])object3, fArray, fArray2, null, null);
                ++n;
            }
        }
        Integer[] integerArray = arrayList.toArray(new Integer[0]);
        int[] nArray = ArrayUtils.toPrimitive((Integer[])integerArray);
        return new CompiledData((float[])object3, fArray, fArray2, null, null, nArray, null);
    }

    private static void processFaceVertex(int n, IndexGroup indexGroup, BOBJMesh bOBJMesh, BOBJData bOBJData, List<Integer> list, float[] fArray, float[] fArray2, float[] fArray3, float[] fArray4, int[] nArray) {
        Object object;
        list.add(n);
        if (indexGroup.idxPos >= 0) {
            object = bOBJData.vertices.get(indexGroup.idxPos);
            fArray[n * 4] = ((Vertex)object).x;
            fArray[n * 4 + 1] = ((Vertex)object).y;
            fArray[n * 4 + 2] = ((Vertex)object).z;
            fArray[n * 4 + 3] = 1.0f;
            if (bOBJMesh != null) {
                int n2 = Math.min(((Vertex)object).weights.size(), 4);
                for (int i = 0; i < n2; ++i) {
                    Weight weight = ((Vertex)object).weights.get(i);
                    BOBJBone bOBJBone = bOBJMesh.armature.bones.get(weight.name);
                    fArray4[n * 4 + i] = bOBJBone == null ? 0.0f : weight.factor;
                    nArray[n * 4 + i] = bOBJBone == null ? -1 : bOBJBone.index;
                }
            }
        }
        if (indexGroup.idxTextCoord >= 0) {
            object = bOBJData.textures.get(indexGroup.idxTextCoord);
            fArray2[n * 2] = ((Vector2f)object).x;
            fArray2[n * 2 + 1] = 1.0f - ((Vector2f)object).y;
        }
        if (indexGroup.idxVecNormal >= 0) {
            object = bOBJData.normals.get(indexGroup.idxVecNormal);
            fArray3[n * 3] = ((Vector3f)object).x;
            fArray3[n * 3 + 1] = ((Vector3f)object).y;
            fArray3[n * 3 + 2] = ((Vector3f)object).z;
        }
    }

    public static class BOBJData {
        public List<Vertex> vertices;
        public List<Vector2f> textures;
        public List<Vector3f> normals;
        public List<BOBJMesh> meshes;
        public Map<String, BOBJAction> actions;
        public Map<String, BOBJArmature> armatures;

        public BOBJData(List<Vertex> list, List<Vector2f> list2, List<Vector3f> list3, List<BOBJMesh> list4, Map<String, BOBJAction> map, Map<String, BOBJArmature> map2) {
            super();
            this.vertices = list;
            this.textures = list2;
            this.normals = list3;
            this.meshes = list4;
            this.actions = map;
            this.armatures = map2;
            for (BOBJMesh bOBJMesh : list4) {
                bOBJMesh.armature = map2.get(bOBJMesh.armatureName);
            }
        }

        public boolean hasGeometry() {
            return !this.meshes.isEmpty();
        }

        public void dispose() {
            this.vertices.clear();
            this.textures.clear();
            this.normals.clear();
            this.meshes.clear();
        }
    }

    public static class BOBJMesh {
        public String name;
        public List<Face> faces = new ArrayList<Face>();
        public String armatureName;
        public BOBJArmature armature;

        public BOBJMesh(String string) {
            super();
            this.name = string;
        }

        public BOBJMesh add(int n, int n2, int n3) {
            BOBJMesh bOBJMesh = new BOBJMesh(this.name);
            bOBJMesh.armatureName = this.armatureName;
            bOBJMesh.armature = this.armature;
            for (Face face : this.faces) {
                bOBJMesh.faces.add(face.add(n, n2, n3));
            }
            return bOBJMesh;
        }
    }

    public static class Vertex {
        public float x;
        public float y;
        public float z;
        public List<Weight> weights = new ArrayList<Weight>();

        public Vertex(float f, float f2, float f3) {
            super();
            this.x = f;
            this.y = f2;
            this.z = f3;
        }

        public void eliminateTinyWeights() {
            this.weights.removeIf(weight -> (double)weight.factor < 0.05);
            if (!this.weights.isEmpty()) {
                float f = 0.0f;
                for (Weight weight2 : this.weights) {
                    f += weight2.factor;
                }
                if (f < 1.0f) {
                    this.weights.get((int)(this.weights.size() - 1)).factor += 1.0f - f;
                }
            }
        }
    }

    public static class Weight {
        public String name;
        public float factor;

        public Weight(String string, float f) {
            super();
            this.name = string;
            this.factor = f;
        }
    }

    public static class Face {
        public IndexGroup[] idxGroups = new IndexGroup[3];

        public Face(String string, String string2, String string3) {
            super();
            this.idxGroups[0] = this.parseLine(string);
            this.idxGroups[1] = this.parseLine(string2);
            this.idxGroups[2] = this.parseLine(string3);
        }

        public Face() {
            super();
        }

        private IndexGroup parseLine(String string) {
            IndexGroup indexGroup = new IndexGroup();
            String[] stringArray = string.split("/");
            int n = stringArray.length;
            indexGroup.idxPos = Integer.parseInt(stringArray[0]) - 1;
            if (n > 1) {
                String string2 = stringArray[1];
                if (!string2.isEmpty()) {
                    indexGroup.idxTextCoord = Integer.parseInt(string2) - 1;
                }
                if (n > 2) {
                    indexGroup.idxVecNormal = Integer.parseInt(stringArray[2]) - 1;
                }
            }
            return indexGroup;
        }

        public Face add(int n, int n2, int n3) {
            Face face = new Face();
            for (int i = 0; i < face.idxGroups.length; ++i) {
                IndexGroup indexGroup = this.idxGroups[i];
                face.idxGroups[i] = new IndexGroup(indexGroup.idxPos + n, indexGroup.idxTextCoord + n3, indexGroup.idxVecNormal + n2);
            }
            return face;
        }
    }

    public static class IndexGroup {
        public static final int NO_VALUE = -1;
        public int idxPos = -1;
        public int idxTextCoord = -1;
        public int idxVecNormal = -1;

        public IndexGroup(int n, int n2, int n3) {
            super();
            this.idxPos = n;
            this.idxTextCoord = n2;
            this.idxVecNormal = n3;
        }

        public IndexGroup() {
            super();
        }
    }

    public static class CompiledData {
        public float[] posData;
        public float[] texData;
        public float[] normData;
        public float[] weightData;
        public int[] boneIndexData;
        public int[] indexData;
        public BOBJMesh mesh;

        public CompiledData(float[] fArray, float[] fArray2, float[] fArray3, float[] fArray4, int[] nArray, int[] nArray2, BOBJMesh bOBJMesh) {
            super();
            this.posData = fArray;
            this.texData = fArray2;
            this.normData = fArray3;
            this.weightData = fArray4;
            this.boneIndexData = nArray;
            this.indexData = nArray2;
            this.mesh = bOBJMesh;
        }
    }
}

