package dev.renderhud.cosmetics.bobj;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

import static dev.renderhud.cosmetics.bobj.BobjModel.*;

/** Original BOBJLoader.loadMeshes layout: expanded triangles, four ordered skin influences and flipped V. */
public final class BobjMeshes {
    private BobjMeshes() {}

    /** Arrays are immutable snapshots. Attribute dimensions are 4/2/3/4/4, respectively. */
    public static final class CompiledMesh {
        private final String name, armature;
        private final float[] positions, textures, normals, weights;
        private final int[] boneIndices, indices;
        private final List<String> missingBones;

        private CompiledMesh(String name, String armature, float[] positions, float[] textures, float[] normals,
                             float[] weights, int[] boneIndices, int[] indices, List<String> missingBones) {
            this.name = name; this.armature = armature; this.positions = positions; this.textures = textures;
            this.normals = normals; this.weights = weights; this.boneIndices = boneIndices; this.indices = indices;
            this.missingBones = List.copyOf(missingBones);
        }
        public String name() { return name; }
        public String armature() { return armature; }
        public int vertexCount() { return indices.length; }
        public float[] positions() { return positions.clone(); }
        public float[] textures() { return textures.clone(); }
        public float[] normals() { return normals.clone(); }
        public float[] weights() { return weights.clone(); }
        public int[] boneIndices() { return boneIndices.clone(); }
        public int[] indices() { return indices.clone(); }
        /** Names missing from the supplied skeleton; original output uses weight 0 / bone -1 for these. */
        public List<String> missingBones() { return missingBones; }
    }

    public static List<CompiledMesh> compile(BobjModel model, Map<String, Armature> armatures) {
        List<CompiledMesh> result = new ArrayList<>();
        for (Mesh mesh : model.meshes()) result.add(compile(model, mesh, armatures.get(mesh.armature())));
        return List.copyOf(result);
    }
    public static List<CompiledMesh> compile(BobjModel model) { return compile(model, model.armatures()); }

    /** Supply an external player armature for prop-only resources that bind to "Armature". */
    public static CompiledMesh compile(BobjModel model, Mesh mesh, Armature armature) {
        if (armature != null && !mesh.armature().equals(armature.name())) throw new IllegalArgumentException("Mismatched BOBJ armature");
        int count = Math.multiplyExact(mesh.triangles().size(), 3);
        float[] positions = new float[Math.multiplyExact(count, 4)], textures = new float[Math.multiplyExact(count, 2)],
                normals = new float[Math.multiplyExact(count, 3)], weights = new float[Math.multiplyExact(count, 4)];
        int[] bones = new int[Math.multiplyExact(count, 4)], indices = new int[count];
        Arrays.fill(weights, -1); Arrays.fill(bones, -1);
        LinkedHashSet<String> missingBones = new LinkedHashSet<>();
        int index = 0;
        for (Triangle triangle : mesh.triangles()) for (Corner corner : triangle.corners()) {
            indices[index] = index;
            Vertex vertex = model.vertices().get(corner.position()); Vec3 position = vertex.position();
            positions[index * 4] = position.x(); positions[index * 4 + 1] = position.y();
            positions[index * 4 + 2] = position.z(); positions[index * 4 + 3] = 1;
            if (armature == null && !vertex.weights().isEmpty()) throw new IllegalArgumentException("Missing BOBJ armature " + mesh.armature() + " for weighted mesh " + mesh.name());
            for (int i = 0; i < Math.min(vertex.weights().size(), 4); i++) {
                Weight weight = vertex.weights().get(i); Bone bone = armature.bone(weight.bone());
                weights[index * 4 + i] = bone == null ? 0 : weight.factor();
                bones[index * 4 + i] = bone == null ? -1 : bone.index();
                if (bone == null) missingBones.add(weight.bone());
            }
            if (corner.texture() != -1) {
                Vec2 texture = model.textures().get(corner.texture());
                textures[index * 2] = texture.x(); textures[index * 2 + 1] = 1 - texture.y();
            }
            if (corner.normal() != -1) {
                Vec3 normal = model.normals().get(corner.normal());
                normals[index * 3] = normal.x(); normals[index * 3 + 1] = normal.y(); normals[index * 3 + 2] = normal.z();
            }
            index++;
        }
        return new CompiledMesh(mesh.name(), mesh.armature(), positions, textures, normals, weights, bones, indices, List.copyOf(missingBones));
    }
}
