public class Cylinder {
    private int cylinder_radius;
    private int height;

    public Cylinder(int cylinder_radius,height){
        this.cylinder_radius=cylinder_radius;
        this.height=height;
    }

    public int getCylinder_radius() {
        return cylinder_radius;
    }

    public void setCylinder_radius(int cylinder_radius) {
        this.cylinder_radius = cylinder_radius;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getArea(){
        return (Math.PI*2 *height*cylinder_radius)+(Math.PI*2*cylinder_radius*cylinder_radius)
    }

    public int getVolumn(){
        return Math.PI * height * cylinder_radius * cylinder_radius
    }
}
