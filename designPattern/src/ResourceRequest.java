/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author SAMSUNG
 */


 class ResourceRequest {

    private String studentName;
    private String resource;
    private int duration;

    private ResourceRequest(Builder builder) {
        this.studentName = builder.studentName;
        this.resource = builder.resource;
        this.duration = builder.duration;
    }

    public void show() {
        System.out.println(studentName + " requested " + resource + " for " + duration + " hours");
    }

    public static class Builder {

        private String studentName;
        private String resource;
        private int duration;

        public Builder setStudentName(String name) {
            this.studentName = name;
            return this;
        }

        public Builder setResource(String resource) {
            this.resource = resource;
            return this;
        }

        public Builder setDuration(int duration) {
            this.duration = duration;
            return this;
        }

        public ResourceRequest build() {
            return new ResourceRequest(this);
        }
    }
}
