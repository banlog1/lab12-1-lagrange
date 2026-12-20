package bg.tu_varna.sit.gs.demo.objects;

import bg.tu_varna.sit.gs.demo.Danni;
import bg.tu_varna.sit.gs.demo.assets.RectangleGeometry;
import bg.tu_varna.sit.gs.demo.assets.TriangleGeometry;
import bg.tu_varna.sit.gs.mesh.DrawMode;
import bg.tu_varna.sit.gs.mesh.Mesh;
import bg.tu_varna.sit.gs.model.ModelElement;
import bg.tu_varna.sit.gs.scene.SceneObject;
import org.joml.Vector3f;

public class House extends SceneObject {
    private final float ax = Danni.POINTS[0][0], ay = Danni.POINTS[0][1];
    private final float bx = Danni.POINTS[1][0], by = Danni.POINTS[1][1];
    private final float cx = Danni.POINTS[2][0], cy = Danni.POINTS[2][1];
    private float x = Danni.X_MIN;
    private float step = Danni.STEP;

    public House() {
        if (ax == bx || ax == cx || bx == cx) {
            throw new IllegalArgumentException("Лагранж изисква три различни x.");
        }
        if (!(Danni.X_MIN < Danni.X_MAX) || !(step > 0f)) {
            throw new IllegalArgumentException("Провери границите и положителната стъпка.");
        }
        buildHouse();
        getTransform().setScale(new Vector3f(Danni.SCALE, Danni.SCALE, 1f));
    }

    private float lagrange(float x) {
        // Базисните функции зависят само от x и хиксовете на точките.
        float la = (x-bx)*(x-cx) / ((ax-bx)*(ax-cx));
        float lb = (x-ax)*(x-cx) / ((bx-ax)*(bx-cx));
        float lc = (x-ax)*(x-bx) / ((cx-ax)*(cx-bx));
        return ay*la + by*lb + cy*lc;
    }

    @Override
    public void update() {
        float y = lagrange(x);
        getTransform().setTranslation(new Vector3f(x, y, 0f));
        x += step;
        if (x >= Danni.X_MAX || x <= Danni.X_MIN) {
            x = Math.clamp(x, Danni.X_MIN, Danni.X_MAX);
            step = -step;
        }
    }

    private void buildHouse() {
        Mesh baseMesh = new Mesh(DrawMode.TRIANGLES, new RectangleGeometry());
        ModelElement rectangle = new ModelElement(baseMesh);
        getModel().addElement(rectangle);

        Mesh roofMesh = new Mesh(DrawMode.TRIANGLES, new TriangleGeometry());
        ModelElement triangle = new ModelElement(roofMesh);
        getModel().addElement(triangle);
    }
}
